package com.studioquack.nodelibrary.nodes.protocol;

import com.studioquack.nodelibrary.core.DataSupport;
import com.studioquack.nodelibrary.core.NodeHandler;
import com.studioquack.nodelibrary.nodes.testemulator.EmulatorUtil;
import studioquack.Json;
import studioquack.StudioQuackError;
import studioquack.StudioQuackHelper;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import java.util.concurrent.TimeUnit;

/**
 * Allowlisted argv execution inside the node-library container (Podman sandbox).
 *
 * <p>Default off: {@code enabled} must be {@code true} on the instance. An empty
 * allowlist is a refusal. Arguments are an argv list — never a shell string.
 * The executable is resolved to an absolute path and refused unless its basename
 * is on the allowlist. The working directory is confined to a dedicated workspace.
 * The child environment is cleared except {@code PATH} and a few safe vars.
 * Wall-clock timeout and stdout/stderr caps are constants. A non-zero exit code
 * is a normal result ({@code status=ok}); refusals are {@code INVALID_INPUT};
 * launch failures are {@code REQUEST_FAILED}.
 */
public final class ExecuteCommandNode implements NodeHandler {

    public static final String DEFAULT_ID = "d3e8777b-a46d-4611-b034-94a8c67910e9";

    /** Default command budget when {@code timeout_ms} / {@code timeout_seconds} are blank. */
    static final int DEFAULT_TIMEOUT_MS = 15_000;

    /** Upper bound on the operator-supplied command budget. */
    static final int MAX_TIMEOUT_MS = 60_000;

    /** Per-stream stdout/stderr cap (bytes). Excess is discarded after the cap. */
    static final int MAX_OUTPUT_BYTES = 64 * 1024;

    static final String DEFAULT_WORKSPACE = "/sandbox/exec";

    static final String SAFE_PATH = "/usr/bin:/bin:/usr/sbin:/sbin:/usr/local/bin";

    /** The workspace walk inspects at most this many entries. */
    static final int MAX_WORKSPACE_ENTRIES = 4096;

    /** Interpreters and network clients are never resolved, even if allowlisted. */
    private static final Set<String> DENIED_BASENAMES = Set.of(
            "sh", "bash", "dash", "zsh", "python", "python3", "node", "tsx", "java",
            "curl", "wget", "perl", "ruby", "nc", "ncat", "socat");

    private final String templateId;
    private final Path workspace;

    public ExecuteCommandNode() {
        this(DEFAULT_ID);
    }

    public ExecuteCommandNode(String templateId) {
        this(templateId, defaultWorkspace());
    }

    /** Test seam: explicit workspace root. */
    public ExecuteCommandNode(String templateId, Path workspace) {
        this.templateId = (templateId == null || templateId.isBlank()) ? DEFAULT_ID : templateId;
        this.workspace = workspace.toAbsolutePath().normalize();
    }

    private static Path defaultWorkspace() {
        String env = System.getenv("SQ_EXEC_WORKSPACE");
        return Path.of(env == null || env.isBlank() ? DEFAULT_WORKSPACE : env.trim());
    }

    @Override
    public String templateId() {
        return templateId;
    }

    @Override
    public Map<String, Object> handle(Map<String, Object> request, StudioQuackHelper helper) {
        if (request == null) {
            return DataSupport.invalidInput("request body must be a JSON object");
        }
        Map<String, Object> cfg = DataSupport.readConfig(request);
        Map<String, Object> in = DataSupport.overlayConfig(
                DataSupport.readInput(request, helper), cfg, "argv", "stdin", "working_dir");
        String enabled = DataSupport.cfgStr(cfg, "enabled", "false");
        if (!EmulatorUtil.isTruthy(enabled)) {
            return DataSupport.invalidInput(
                    "execute-command is disabled; set configuration enabled=true");
        }
        String op = DataSupport.inStrAny(in, DataSupport.cfgStr(cfg, "operation", "exec"),
                "operation").trim().toLowerCase(Locale.ROOT);
        if (!"exec".equals(op)) {
            return DataSupport.invalidInput("unknown operation: "
                    + (op.isEmpty() ? "<missing>" : op) + ". Accepted: exec");
        }
        Set<String> allowlist = parseAllowlist(cfg.get("allowlist"));
        if (allowlist.isEmpty()) {
            return DataSupport.invalidInput("allowlist is required and must name at least one executable");
        }
        List<String> argv = parseArgv(in.get("argv"));
        if (argv.isEmpty()) {
            return DataSupport.invalidInput("argv is required and must be a non-empty list");
        }
        for (String arg : argv) {
            if (arg.indexOf('\0') >= 0) {
                return DataSupport.invalidInput("argv must not contain NUL");
            }
        }
        Path executable = resolveExecutable(argv.get(0), allowlist);
        Path cwd = resolveWorkingDir(
                DataSupport.inStr(in, "working_dir", DataSupport.cfgStr(cfg, "working_dir", null)));
        String stdin = DataSupport.inStr(in, "stdin", null);
        int timeoutMs = resolveTimeoutMs(cfg);
        List<String> command = new ArrayList<>(argv.size());
        command.add(executable.toString());
        command.addAll(argv.subList(1, argv.size()));
        try {
            return run(command, cwd, stdin, timeoutMs);
        } catch (StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return DataSupport.fail("failed to launch command: " + e.getClass().getSimpleName());
        }
    }

    static Set<String> parseAllowlist(Object raw) {
        Set<String> out = new LinkedHashSet<>();
        Object value = raw;
        if (value instanceof String s) {
            String t = s.trim();
            if (t.isEmpty()) {
                return out;
            }
            if (t.startsWith("[")) {
                value = DataSupport.parseJson(t);
            } else {
                for (String part : t.split(",")) {
                    String name = basename(part.trim());
                    if (!name.isEmpty()) {
                        out.add(name);
                    }
                }
                return out;
            }
        }
        if (value instanceof List<?> list) {
            for (Object item : list) {
                String name = basename(EmulatorUtil.str(item).trim());
                if (!name.isEmpty()) {
                    out.add(name);
                }
            }
        }
        return out;
    }

    static List<String> parseArgv(Object raw) {
        List<String> out = new ArrayList<>();
        Object value = raw;
        if (value instanceof String s) {
            String t = s.trim();
            if (t.startsWith("[")) {
                try {
                    value = Json.parse(t);
                } catch (Exception ignored) {
                    return out;
                }
            } else if (!t.isEmpty()) {
                return out;
            }
        }
        if (value instanceof List<?> list) {
            for (Object item : list) {
                if (item != null) {
                    out.add(String.valueOf(item));
                }
            }
        }
        return out;
    }

    /**
     * Resolve {@code token} to an absolute regular file on {@link #SAFE_PATH}
     * whose basename is on the allowlist. Tokens that contain a path separator
     * are refused, as are interpreter and network-client basenames.
     */
    static Path resolveExecutable(String token, Set<String> allowlist) {
        if (token == null || token.isBlank()) {
            DataSupport.invalidInput("argv[0] is required");
        }
        if (token.indexOf('\0') >= 0) {
            DataSupport.invalidInput("argv must not contain NUL");
        }
        if (token.indexOf('/') >= 0 || token.indexOf('\\') >= 0) {
            DataSupport.invalidInput("executable path is not allowed");
        }
        String base = basename(token);
        if (base.isEmpty() || DENIED_BASENAMES.contains(base.toLowerCase(Locale.ROOT))
                || base.toLowerCase(Locale.ROOT).startsWith("python")) {
            DataSupport.invalidInput("executable is not allowed: " + (base.isEmpty() ? "<missing>" : base));
        }
        if (!allowlist.contains(base)) {
            DataSupport.invalidInput("executable is not on the allowlist: " + base);
        }
        for (String dir : SAFE_PATH.split(":")) {
            Path cand = Path.of(dir).resolve(base).normalize();
            if (Files.isRegularFile(cand) && Files.isExecutable(cand)) {
                return cand.toAbsolutePath();
            }
        }
        DataSupport.fail("executable not found: " + base);
        return Path.of(token);
    }

    Path resolveWorkingDir(String requested) {
        Path root = workspaceRoot();
        if (requested == null || requested.isBlank() || ".".equals(requested.trim())) {
            return root;
        }
        String rel = requested.trim();
        if (rel.indexOf('\0') >= 0) {
            DataSupport.invalidInput("working_dir must not contain NUL");
        }
        Path raw = Path.of(rel);
        Path resolved = raw.isAbsolute()
                ? raw.toAbsolutePath().normalize()
                : root.resolve(raw).toAbsolutePath().normalize();
        if (!Files.isDirectory(resolved)) {
            DataSupport.invalidInput("working_dir is not a directory inside the workspace");
        }
        Path real;
        try {
            real = resolved.toRealPath();
        } catch (IOException e) {
            DataSupport.invalidInput("working_dir is not a directory inside the workspace");
            return root;
        }
        // Refuse a path whose real location is outside the workspace.
        if (!real.startsWith(root)) {
            DataSupport.invalidInput("working_dir escapes the workspace");
        }
        return real;
    }

    private Path workspaceRoot() {
        Path logical = workspace.toAbsolutePath().normalize();
        try {
            Files.createDirectories(logical);
            if (Files.isSymbolicLink(logical)) {
                DataSupport.fail("workspace is not usable");
            }
            return logical.toRealPath();
        } catch (IOException e) {
            DataSupport.fail("workspace is not usable");
            return logical;
        }
    }

    static int resolveTimeoutMs(Map<String, Object> cfg) {
        int ms = DataSupport.cfgInt(cfg, "timeout_ms", 0);
        if (ms <= 0) {
            int sec = DataSupport.cfgInt(cfg, "timeout_seconds", 0);
            ms = sec > 0 ? sec * 1000 : DEFAULT_TIMEOUT_MS;
        }
        return Math.min(ms, MAX_TIMEOUT_MS);
    }

    private Map<String, Object> run(List<String> command, Path cwd, String stdin, int timeoutMs)
            throws Exception {
        Path wsRoot = workspaceRoot();
        // A symlink inside the workspace that points outside refuses the command.
        refuseEscapingSymlinks(wsRoot);
        // An argument path outside the workspace refuses the command.
        confineArguments(command.subList(1, command.size()), cwd, wsRoot);
        // Each command uses a private temp directory that is removed when the command finishes.
        Path scratch = Files.createTempDirectory(wsRoot, ".sq-cmd-tmp-");
        try {
            ownerOnly(scratch);
            return runIn(command, cwd, stdin, timeoutMs, scratch);
        } finally {
            deleteTree(scratch);
        }
    }

    private Map<String, Object> runIn(List<String> command, Path cwd, String stdin, int timeoutMs,
                                      Path scratch) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.directory(cwd.toFile());
        pb.redirectErrorStream(false);
        Map<String, String> env = pb.environment();
        env.clear();
        env.put("PATH", SAFE_PATH);
        String home = scratch.toString();
        env.put("HOME", home);
        env.put("LANG", "C");
        env.put("LC_ALL", "C");
        env.put("TMPDIR", home);
        env.put("TMP", home);
        env.put("TEMP", home);
        Process proc;
        try {
            proc = pb.start();
        } catch (IOException e) {
            return DataSupport.fail("failed to launch command: " + e.getClass().getSimpleName());
        }
        ByteArrayOutputStream stdout = new ByteArrayOutputStream();
        ByteArrayOutputStream stderr = new ByteArrayOutputStream();
        Thread tOut = Thread.startVirtualThread(() -> copyCapped(proc.getInputStream(), stdout));
        Thread tErr = Thread.startVirtualThread(() -> copyCapped(proc.getErrorStream(), stderr));
        try (OutputStream os = proc.getOutputStream()) {
            if (stdin != null) {
                os.write(stdin.getBytes(StandardCharsets.UTF_8));
            }
        } catch (IOException ignored) {
            // child closed stdin
        }
        boolean finished = proc.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
        boolean timedOut = !finished;
        if (timedOut) {
            proc.destroyForcibly();
            proc.waitFor(2, TimeUnit.SECONDS);
        }
        tOut.join(1_000);
        tErr.join(1_000);
        int exit = proc.isAlive() ? -1 : proc.exitValue();
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", "ok");
        body.put("exit_code", exit);
        body.put("stdout", stdout.toString(StandardCharsets.UTF_8));
        body.put("stderr", stderr.toString(StandardCharsets.UTF_8));
        body.put("timed_out", timedOut);
        return DataSupport.ports(body);
    }

    static void refuseEscapingSymlinks(Path wsRoot) {
        int[] seen = {0};
        try {
            Files.walkFileTree(wsRoot, Set.of(), Integer.MAX_VALUE, new SimpleFileVisitor<>() {
                private FileVisitResult inspect(Path entry) {
                    if (++seen[0] > MAX_WORKSPACE_ENTRIES) {
                        DataSupport.invalidInput("workspace is too large to inspect");
                    }
                    if (Files.isSymbolicLink(entry)) {
                        try {
                            Path real = entry.toRealPath();
                            if (!real.startsWith(wsRoot)) {
                                DataSupport.invalidInput(
                                        "workspace contains a symlink outside the workspace");
                            }
                        } catch (IOException e) {
                            DataSupport.invalidInput(
                                    "workspace contains a symlink outside the workspace");
                        }
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    return inspect(dir);
                }

                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    return inspect(file);
                }

                @Override
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    DataSupport.invalidInput("workspace contains a symlink outside the workspace");
                    return FileVisitResult.TERMINATE;
                }
            });
        } catch (StudioQuackError e) {
            throw e;
        } catch (IOException e) {
            DataSupport.invalidInput("workspace contains a symlink outside the workspace");
        }
    }

    static void confineArguments(List<String> args, Path workDir, Path wsRoot) {
        if (args == null) {
            return;
        }
        for (String arg : args) {
            if (arg == null || arg.isBlank()) {
                continue;
            }
            String value = flagValue(arg);
            if (referencesHidden(arg) || referencesHidden(value)) {
                DataSupport.invalidInput("argument path is outside the workspace");
            }
            confineOne(value, workDir, wsRoot);
        }
    }

    private static String flagValue(String arg) {
        if (arg.startsWith("--")) {
            int eq = arg.indexOf('=');
            if (eq >= 2) {
                return arg.substring(eq + 1).trim();
            }
        }
        return arg;
    }

    private static void confineOne(String value, Path workDir, Path wsRoot) {
        if (value.isEmpty() || isDevNullText(value)) {
            return;
        }
        boolean pathLike = looksLikePath(value);
        boolean exists = existsOnDisk(workDir, value);
        if (!pathLike && !exists) {
            return;
        }
        Path real = resolveReal(workDir, value);
        if (isDevNull(real) || real.toAbsolutePath().normalize().startsWith(wsRoot)) {
            return;
        }
        DataSupport.invalidInput("argument path is outside the workspace");
    }

    private static boolean looksLikePath(String value) {
        return value.startsWith("/") || value.startsWith("./") || value.startsWith("../")
                || value.startsWith("~") || ".".equals(value) || "..".equals(value)
                || value.indexOf('/') >= 0 || value.indexOf('\\') >= 0;
    }

    private static boolean existsOnDisk(Path workDir, String value) {
        try {
            Path resolved = workDir.resolve(Path.of(value));
            return Files.exists(resolved) || Files.isSymbolicLink(resolved);
        } catch (Exception e) {
            return false;
        }
    }

    private static Path resolveReal(Path workDir, String value) {
        Path raw;
        try {
            raw = Path.of(value);
        } catch (Exception e) {
            DataSupport.invalidInput("argument path is outside the workspace");
            return workDir;
        }
        Path resolved = raw.isAbsolute()
                ? raw.toAbsolutePath().normalize()
                : workDir.resolve(raw).toAbsolutePath().normalize();
        try {
            if (Files.exists(resolved) || Files.isSymbolicLink(resolved)) {
                return resolved.toRealPath();
            }
            Path parent = resolved.getParent();
            if (parent != null && (Files.exists(parent) || Files.isSymbolicLink(parent))) {
                Path parentReal = parent.toRealPath();
                Path name = resolved.getFileName();
                return name == null ? parentReal : parentReal.resolve(name).normalize();
            }
        } catch (IOException e) {
            DataSupport.invalidInput("argument path is outside the workspace");
        }
        return resolved;
    }

    private static boolean referencesHidden(String raw) {
        if (raw == null || raw.isBlank()) {
            return false;
        }
        String flat = raw.trim().replace('\\', '/').toLowerCase(Locale.ROOT);
        while (flat.contains("//")) {
            flat = flat.replace("//", "/");
        }
        return hiddenProbe(flat) || hiddenProbe(lexicalProbe(flat));
    }

    private static boolean hiddenProbe(String probe) {
        if (probe.isEmpty() || "/dev/null".equals(probe)) {
            return false;
        }
        if (isPrefix(probe, "/proc") || isPrefix(probe, "/sys") || isPrefix(probe, "/dev")
                || isPrefix(probe, "/etc/shadow") || isPrefix(probe, "/etc/passwd")
                || isPrefix(probe, "/var/run")) {
            return true;
        }
        return probe.contains("proc/") || probe.contains("/environ") || probe.contains("/cmdline")
                || probe.contains("/maps") || probe.contains("/fd/");
    }

    private static boolean isPrefix(String path, String prefix) {
        return path.equals(prefix) || path.startsWith(prefix + "/");
    }

    private static String lexicalProbe(String flat) {
        boolean absolute = flat.startsWith("/");
        List<String> stack = new ArrayList<>();
        for (String part : flat.split("/")) {
            if (part.isEmpty() || ".".equals(part)) {
                continue;
            }
            if ("..".equals(part)) {
                if (!stack.isEmpty() && !"..".equals(stack.get(stack.size() - 1))) {
                    stack.remove(stack.size() - 1);
                } else if (!absolute) {
                    stack.add("..");
                }
                continue;
            }
            stack.add(part);
        }
        String joined = String.join("/", stack);
        return absolute ? "/" + joined : joined;
    }

    private static boolean isDevNullText(String value) {
        return "/dev/null".equals(value) || "\\dev\\null".equalsIgnoreCase(value);
    }

    private static boolean isDevNull(Path path) {
        if (path == null) {
            return false;
        }
        Path normalized = path.toAbsolutePath().normalize();
        if ("/dev/null".equals(normalized.toString())) {
            return true;
        }
        try {
            if (Files.exists(normalized)) {
                return "/dev/null".equals(normalized.toRealPath().toString());
            }
        } catch (IOException ignored) {
            return false;
        }
        return false;
    }

    private static void ownerOnly(Path dir) throws IOException {
        try {
            Files.setPosixFilePermissions(dir, EnumSet.of(
                    PosixFilePermission.OWNER_READ,
                    PosixFilePermission.OWNER_WRITE,
                    PosixFilePermission.OWNER_EXECUTE));
        } catch (UnsupportedOperationException ignored) {
            // This file system has no POSIX permissions.
        }
    }

    private static void deleteTree(Path root) {
        if (root == null) {
            return;
        }
        try (Stream<Path> walk = Files.walk(root)) {
            walk.sorted(Comparator.reverseOrder()).forEach(path -> {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ignored) {
                    // A delete failure leaves the temp directory in place.
                }
            });
        } catch (IOException ignored) {
            // A delete failure leaves the temp directory in place.
        }
    }

    static void copyCapped(InputStream in, ByteArrayOutputStream out) {
        byte[] buf = new byte[4096];
        try {
            int n;
            while ((n = in.read(buf)) >= 0) {
                int room = MAX_OUTPUT_BYTES - out.size();
                if (room <= 0) {
                    while (in.read(buf) >= 0) {
                        // discard past the cap so the child is not blocked on a full pipe
                    }
                    return;
                }
                out.write(buf, 0, Math.min(n, room));
            }
        } catch (IOException ignored) {
            // process ended
        }
    }

    static String basename(String token) {
        if (token == null || token.isBlank()) {
            return "";
        }
        String s = token.trim();
        int slash = Math.max(s.lastIndexOf('/'), s.lastIndexOf('\\'));
        return slash >= 0 ? s.substring(slash + 1) : s;
    }
}
