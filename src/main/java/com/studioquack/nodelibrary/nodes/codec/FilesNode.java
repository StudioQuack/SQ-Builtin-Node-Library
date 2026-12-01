package com.studioquack.nodelibrary.nodes.codec;

import com.studioquack.nodelibrary.core.NodeHandler;
import com.studioquack.nodelibrary.core.DataSupport;
import com.studioquack.nodelibrary.nodes.files.FilesSupport;
import studioquack.StudioQuackHelper;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.nio.file.PathMatcher;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Sandbox filesystem node: {@code read | write | list | delete | watch}.
 *
 * <p>Confinement is the security invariant: every path resolves against the
 * sandbox root ({@code SQ_FILES_ROOT} env, default {@link FilesSupport#SANDBOX_FILES})
 * and then the configured {@code base_dir}; normalized results must stay inside
 * {@code base_dir} — absolute host paths and {@code ..} escapes are refused.
 * {@code watch} is a trigger, not request/response: it returns the BPMN
 * message-event guidance (same convention as webhook ingress).
 */
public final class FilesNode implements NodeHandler {

    public static final String DEFAULT_ID = "dd4217bc-4e64-4eff-9e48-677595c28e6a";

    /** Hard cap on list entries so a huge directory cannot bloat the payload. */
    private static final int MAX_LIST_ENTRIES = 1000;

    private final String templateId;
    private final Path root;
    private final boolean scopeDefaultRoot;
    private static final ThreadLocal<Path> ACTIVE_ROOT = new ThreadLocal<>();

    public FilesNode() {
        this(DEFAULT_ID);
    }

    public FilesNode(String templateId) {
        this(templateId, defaultRoot(), builtInRoot());
    }

    /** Test seam: explicit sandbox root. Not scoped by workflow id. */
    public FilesNode(String templateId, Path root) {
        this(templateId, root, false);
    }

    FilesNode(String templateId, Path root, boolean scopeDefaultRoot) {
        this.templateId = (templateId == null || templateId.isBlank()) ? DEFAULT_ID : templateId;
        this.root = root.toAbsolutePath().normalize();
        this.scopeDefaultRoot = scopeDefaultRoot;
    }

    private static boolean builtInRoot() {
        String env = System.getenv("SQ_FILES_ROOT");
        return env == null || env.isBlank();
    }

    private Path root() {
        Path active = ACTIVE_ROOT.get();
        return active == null ? root : active;
    }

    private Path activeRoot(Map<String, Object> request, StudioQuackHelper helper) {
        if (!scopeDefaultRoot) {
            return root;
        }
        String wf = workflowId(request, helper);
        if (wf.isBlank()) {
            return root;
        }
        return root.resolve(digest(wf));
    }

    static String workflowId(Map<String, Object> request, StudioQuackHelper helper) {
        if (helper != null) {
            try {
                String id = helper.getWorkflowId();
                if (id != null && !id.isBlank()) {
                    return id.trim();
                }
            } catch (RuntimeException ignored) {
                // fall through to the request map
            }
        }
        if (request == null) {
            return "";
        }
        Object ctx = request.get("executionContext");
        if (ctx instanceof Map<?, ?> m) {
            Object id = m.get("workflowId");
            if (id != null && !String.valueOf(id).isBlank()) {
                return String.valueOf(id).trim();
            }
        }
        return "";
    }

    private static String digest(String value) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(hash.length * 2);
            for (byte b : hash) {
                hex.append(Character.forDigit((b >> 4) & 0xf, 16));
                hex.append(Character.forDigit(b & 0xf, 16));
            }
            return hex.toString();
        } catch (Exception e) {
            return "unscoped";
        }
    }

    private static String linkRefusal(Path base, Path target) {
        if (base == null || target == null) {
            return null;
        }
        try {
            if (Files.isSymbolicLink(base)) {
                return "refusing to follow a symbolic link";
            }
            if (!target.startsWith(base)) {
                return null;
            }
            Path cur = base;
            for (Path part : base.relativize(target)) {
                if (part.toString().isEmpty() || ".".equals(part.toString())) {
                    continue;
                }
                cur = cur.resolve(part);
                if (Files.isSymbolicLink(cur)) {
                    return "refusing to follow a symbolic link";
                }
            }
        } catch (Exception e) {
            return "refusing to follow a symbolic link";
        }
        return null;
    }

    private static Path defaultRoot() {
        String env = System.getenv("SQ_FILES_ROOT");
        return Path.of(env == null || env.isBlank() ? FilesSupport.SANDBOX_FILES : env.trim());
    }

    @Override
    public String templateId() {
        return templateId;
    }

    @Override
    public Map<String, Object> handle(Map<String, Object> request, StudioQuackHelper helper) {
        if (request == null) {
            return CodecSupport.error("request body must be a JSON object");
        }
        Map<String, Object> cfg = DataSupport.readConfig(request);
        Map<String, Object> in = DataSupport.readInput(request, helper);
        ACTIVE_ROOT.set(activeRoot(request, helper));
        try {
            String op = effectiveOperation(cfg, in);
            if (op == null || op.isBlank()) {
                return CodecSupport.error("operation is required. Accepted: [read, write, list, delete, watch]");
            }
            switch (op) {
                case "read" -> {
                    return read(cfg, in);
                }
                case "write" -> {
                    return write(cfg, in);
                }
                case "list" -> {
                    return list(cfg, in);
                }
                case "delete" -> {
                    return delete(cfg, in);
                }
                case "watch" -> {
                    return CodecSupport.error(
                            "Inbound file watching is a trigger, not a request/response operation. "
                                    + "Use a BPMN message start / intermediate catch / boundary message event; "
                                    + "the daemon's file-watch ingress correlates onto those events. For a "
                                    + "timer-driven poll, use the 'list' operation (watch_glob applies).");
                }
                default -> {
                    return CodecSupport.error("Unknown operation: " + op
                            + ". Accepted: [read, write, list, delete, watch]");
                }
            }
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("Error: " + e.getClass().getSimpleName());
        } finally {
            ACTIVE_ROOT.remove();
        }
    }

    // --- operations ---------------------------------------------------------------

    private Map<String, Object> read(Map<String, Object> cfg, Map<String, Object> in) {
        ResolveResult resolved = resolveFileTarget(cfg, DataSupport.inStr(in, "path", null));
        if (resolved.error != null) {
            return CodecSupport.error(resolved.error);
        }
        Path target = resolved.path;
        String link = linkRefusal(baseDir(cfg), target);
        if (link != null) {
            return CodecSupport.error(link);
        }
        try {
            if (!Files.isRegularFile(target, LinkOption.NOFOLLOW_LINKS)) {
                return CodecSupport.error("file not found: " + relative(target));
            }
            long size = Files.size(target);
            if (size > FilesSupport.MAX_FILE_BYTES) {
                return CodecSupport.error("file is " + size + " bytes, above the "
                        + FilesSupport.MAX_FILE_BYTES + " byte node limit");
            }
            byte[] bytes = Files.readAllBytes(target);
            String name = target.getFileName().toString();
            Map<String, Object> data = CodecSupport.data();
            data.put("path", relative(target));
            data.put("name", name);
            data.put("size", bytes.length);
            data.put("mime_type", mime(name));
            return CodecSupport.okWithFile(data, name, mime(name), bytes);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("read failed: " + e.getClass().getSimpleName());
        }
    }

    private Map<String, Object> write(Map<String, Object> cfg, Map<String, Object> in) {
        ResolveResult resolved = resolveFileTarget(cfg, DataSupport.inStr(in, "path", null));
        if (resolved.error != null) {
            return CodecSupport.error(resolved.error);
        }
        Path target = resolved.path;
        Path base = baseDir(cfg);
        String link = linkRefusal(base, target);
        if (link != null) {
            return CodecSupport.error(link);
        }
        if (base != null && target.equals(base)) {
            return CodecSupport.error("path must name a file, not the base_dir itself");
        }
        try {
            byte[] bytes;
            Object fileRaw = in.get("file");
            boolean textRequested = in.containsKey("text") && in.get("text") != null;
            if (fileRaw != null && !String.valueOf(fileRaw).isBlank()) {
                bytes = FilesSupport.readFileValue(fileRaw, "file").bytes();
            } else if (textRequested) {
                Charset cs = charset(DataSupport.cfgStr(cfg, "encoding", "UTF-8"));
                if (cs == null) {
                    return CodecSupport.error("Unknown encoding: " + DataSupport.cfgStr(cfg, "encoding", ""));
                }
                String text = com.studioquack.nodelibrary.nodes.testemulator.EmulatorUtil.str(in.get("text"));
                bytes = text.getBytes(cs);
            } else {
                return CodecSupport.error("write requires a file ref or text");
            }
            if (bytes.length > FilesSupport.MAX_FILE_BYTES) {
                return CodecSupport.error("payload exceeds the " + FilesSupport.MAX_FILE_BYTES + " byte node limit");
            }
            if (target.getParent() != null) {
                Files.createDirectories(target.getParent());
            }
            Files.write(target, bytes);
            Map<String, Object> data = CodecSupport.data();
            data.put("path", relative(target));
            data.put("size", bytes.length);
            data.put("written", true);
            return CodecSupport.ok(data);
        } catch (FilesSupport.Fail e) {
            return CodecSupport.error(e.getMessage());
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("write failed: " + e.getClass().getSimpleName());
        }
    }

    private Map<String, Object> list(Map<String, Object> cfg, Map<String, Object> in) {
        String relPath = DataSupport.inStr(in, "path", null);
        ResolveResult resolved = resolveDirTarget(cfg, relPath);
        if (resolved.error != null) {
            return CodecSupport.error(resolved.error);
        }
        Path target = resolved.path;
        String link = linkRefusal(baseDir(cfg), target);
        if (link != null) {
            return CodecSupport.error(link);
        }
        String glob = DataSupport.cfgStr(cfg, "watch_glob", null);
        PathMatcher matcher = null;
        if (glob != null) {
            try {
                matcher = FileSystems.getDefault().getPathMatcher("glob:" + glob);
            } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
                return CodecSupport.error("watch_glob is not a valid glob: " + glob);
            }
        }
        try (Stream<Path> stream = Files.list(target)) {
            List<Map<String, Object>> entries = new ArrayList<>();
            for (Path p : stream.sorted(Comparator.comparing(Path::toString)).toList()) {
                String name = p.getFileName() == null ? "" : p.getFileName().toString();
                if (matcher != null && !matcher.matches(p.getFileName())) {
                    continue;
                }
                Map<String, Object> row = new java.util.LinkedHashMap<>();
                row.put("name", name);
                row.put("path", relative(p));
                row.put("directory", Files.isDirectory(p, LinkOption.NOFOLLOW_LINKS));
                row.put("size", Files.isRegularFile(p, LinkOption.NOFOLLOW_LINKS) ? Files.size(p) : 0);
                row.put("last_modified", Files.getLastModifiedTime(p).toMillis());
                entries.add(row);
                if (entries.size() >= MAX_LIST_ENTRIES) {
                    break;
                }
            }
            Map<String, Object> data = CodecSupport.data();
            data.put("dir", relative(target));
            data.put("entries", entries);
            data.put("count", entries.size());
            if (glob != null) {
                data.put("glob", glob);
            }
            return CodecSupport.ok(data);
        } catch (java.nio.file.NotDirectoryException | java.nio.file.NoSuchFileException e) {
            return CodecSupport.error("directory not found: " + relative(target));
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("list failed: " + e.getClass().getSimpleName());
        }
    }

    private Map<String, Object> delete(Map<String, Object> cfg, Map<String, Object> in) {
        ResolveResult resolved = resolveFileTarget(cfg, DataSupport.inStr(in, "path", null));
        if (resolved.error != null) {
            return CodecSupport.error(resolved.error);
        }
        Path target = resolved.path;
        if (target.equals(baseDir(cfg)) || target.equals(root())) {
            return CodecSupport.error("refusing to delete the base_dir / sandbox root itself");
        }
        String link = linkRefusal(baseDir(cfg), target);
        if (link != null) {
            return CodecSupport.error(link);
        }
        try {
            if (!Files.exists(target, LinkOption.NOFOLLOW_LINKS)) {
                return CodecSupport.error("path not found: " + relative(target));
            }
            Files.delete(target); // non-empty directories fail here — by design
            Map<String, Object> data = CodecSupport.data();
            data.put("path", relative(target));
            data.put("deleted", true);
            return CodecSupport.ok(data);
        } catch (java.nio.file.DirectoryNotEmptyException e) {
            return CodecSupport.error("directory is not empty: " + relative(target));
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("delete failed: " + e.getClass().getSimpleName());
        }
    }

    // --- confinement ------------------------------------------------------------------

    /** Configured base_dir resolved inside the sandbox root; null on escape. */
    private Path baseDir(Map<String, Object> cfg) {
        String base = DataSupport.cfgStr(cfg, "base_dir", ".");
        if (base == null || base.isBlank()) {
            base = ".";
        }
        Path b = Path.of(base);
        if (b.isAbsolute()) {
            return null; // host paths rejected
        }
        Path resolved = root().resolve(b).normalize();
        if (!resolved.startsWith(root())) {
            return null;
        }
        return resolved;
    }

    /**
     * An explicit configuration operation wins. {@code text} implies {@code write}
     * only when configuration does not set an operation.
     */
    static String effectiveOperation(Map<String, Object> cfg, Map<String, Object> in) {
        String configured = DataSupport.cfgStr(cfg, "operation", null);
        if (configured != null && !configured.isBlank()) {
            return configured.trim().toLowerCase(Locale.ROOT);
        }
        String fromInput = in == null ? null : DataSupport.inStr(in, "operation", null);
        if (fromInput != null && !fromInput.isBlank()) {
            return fromInput.trim().toLowerCase(Locale.ROOT);
        }
        if (in != null && in.containsKey("text") && in.get("text") != null) {
            return "write";
        }
        return "read";
    }

    private record ResolveResult(Path path, String error) {
    }

    private ResolveResult resolveFileTarget(Map<String, Object> cfg, String relPath) {
        if (relPath == null || relPath.isBlank()) {
            return new ResolveResult(null, "path is required.");
        }
        return resolveUnderBase(cfg, relPath, false);
    }

    private ResolveResult resolveDirTarget(Map<String, Object> cfg, String relPath) {
        if (relPath == null || relPath.isBlank()) {
            Path base = baseDir(cfg);
            if (base == null) {
                return new ResolveResult(null,
                        "path escapes the configured base_dir (or is an absolute host path)");
            }
            return new ResolveResult(base, null);
        }
        return resolveUnderBase(cfg, relPath, true);
    }

  /** Resolve a sandbox-relative path under base_dir. */
    private ResolveResult resolveUnderBase(Map<String, Object> cfg, String relPath, boolean allowDirectoryPath) {
        Path base = baseDir(cfg);
        if (base == null) {
            return new ResolveResult(null,
                    "path escapes the configured base_dir (or is an absolute host path)");
        }
        String norm = normalizeRelative(relPath);
        if (norm.isEmpty()) {
            return new ResolveResult(null, "path is required.");
        }
        if (!allowDirectoryPath && ".".equals(norm)) {
            return new ResolveResult(null, "path must name a file, not '.' or the base_dir itself");
        }
        if (norm.contains("..")) {
            return new ResolveResult(null,
                    "path escapes the configured base_dir (or is an absolute host path)");
        }
        Path p = Path.of(norm);
        if (p.isAbsolute()) {
            return new ResolveResult(null,
                    "path escapes the configured base_dir (or is an absolute host path)");
        }
        Path resolved = base.resolve(p).normalize();
        if (!resolved.startsWith(base)) {
            return new ResolveResult(null,
                    "path escapes the configured base_dir (or is an absolute host path)");
        }
        if (!allowDirectoryPath && resolved.equals(base)) {
            return new ResolveResult(null, "path must name a file, not the base_dir itself");
        }
        return new ResolveResult(resolved, null);
    }

    static String normalizeRelative(String relPath) {
        if (relPath == null) {
            return "";
        }
        String norm = relPath.trim().replace('\\', '/');
        while (norm.startsWith("./")) {
            norm = norm.substring(2);
        }
        if (norm.endsWith("/") && norm.length() > 1) {
            norm = norm.substring(0, norm.length() - 1);
        }
        return norm;
    }

    private String relative(Path p) {
        Path abs = p.toAbsolutePath().normalize();
        String rel = abs.startsWith(root()) ? root().relativize(abs).toString() : abs.toString();
        return rel.replace('\\', '/');
    }

    private static Charset charset(String name) {
        try {
            return Charset.forName(name == null || name.isBlank() ? "UTF-8" : name.trim());
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return null;
        }
    }

    private static String mime(String name) {
        String n = name == null ? "" : name.toLowerCase(java.util.Locale.ROOT);
        if (n.endsWith(".json")) {
            return "application/json";
        }
        if (n.endsWith(".xml")) {
            return "application/xml";
        }
        if (n.endsWith(".html") || n.endsWith(".htm")) {
            return "text/html";
        }
        if (n.endsWith(".pdf")) {
            return "application/pdf";
        }
        if (n.endsWith(".png")) {
            return "image/png";
        }
        if (n.endsWith(".jpg") || n.endsWith(".jpeg")) {
            return "image/jpeg";
        }
        if (n.endsWith(".txt") || n.endsWith(".csv") || n.endsWith(".md") || n.endsWith(".log")) {
            return "text/plain";
        }
        return "application/octet-stream";
    }
}
