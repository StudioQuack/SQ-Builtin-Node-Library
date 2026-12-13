package com.studioquack.nodelibrary.core;

import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Rejects outbound HTTP(S) targets that resolve to loopback, link-local,
 * metadata, mesh, multicast, or non-public ranges.
 *
 * <p>RFC1918 and unique-local addresses are allowed only when the caller opts in.
 * Loopback is allowed only for an operator-configured local service, and never
 * on ports 8080 or 9876. {@code 169.254.169.254} and {@code 168.63.129.16} are
 * never allowed. A unit-test property permits other loopback ports so ephemeral
 * test servers keep working.
 */
public final class OutboundUrlGuard {

    /** Set only by the test runner. Production images do not define it. */
    public static final String EPHEMERAL_LOOPBACK_PROPERTY = "sq.outbound.allowEphemeralLoopback";

    private static final int DISPATCH_PORT = 8080;
    private static final int OPS_PORT = 9876;
    private static final Set<String> GATEWAY_HOSTS = Set.of(
            "host.docker.internal", "host.containers.internal");
    private static final Set<String> LOCAL_FIRST = Set.of(
            "ollama", "lm-studio", "vllm", "searxng");
    private static final Set<String> LOCAL_CFG_KEYS = Set.of(
            "base_url", "instance_host", "api_server", "hayhooks_url",
            "server_url", "url", "host", "jenkins_url", "project_url");

    private static final ThreadLocal<Policy> ACTIVE = new ThreadLocal<>();

    private OutboundUrlGuard() {
    }

    /** Public internet only. */
    public record Policy(boolean allowPrivateNetwork, boolean allowLocalLoopback) {
        public static final Policy PUBLIC = new Policy(false, false);

        public Policy withPrivate() {
            return new Policy(true, allowLocalLoopback);
        }

        /** Loopback (except the dispatcher and ops ports) and private ranges. */
        public Policy withLocal() {
            return new Policy(true, true);
        }
    }

    /** Restores the previous policy when closed. */
    public static final class Scope implements AutoCloseable {
        private final Policy previous;
        private boolean open = true;

        private Scope(Policy next) {
            this.previous = ACTIVE.get();
            ACTIVE.set(next == null ? Policy.PUBLIC : next);
        }

        @Override
        public void close() {
            if (!open) {
                return;
            }
            open = false;
            if (previous == null) {
                ACTIVE.remove();
            } else {
                ACTIVE.set(previous);
            }
        }
    }

    public static Policy current() {
        Policy p = ACTIVE.get();
        return p == null ? Policy.PUBLIC : p;
    }

    public static Scope open(Policy policy) {
        return new Scope(policy);
    }

    public static Policy fromConfig(Map<String, ?> cfg) {
        if (truthy(cfg == null ? null : cfg.get("allowPrivateNetwork"))) {
            return Policy.PUBLIC.withPrivate();
        }
        return Policy.PUBLIC;
    }

    /**
     * Policy for an Official API call. A local-first node with an operator endpoint,
     * or a request whose host is the host of a configured local URL, may use
     * loopback and private ranges. Metadata addresses stay blocked.
     */
    public static Policy forOperatorUrl(Map<String, ?> cfg, Map<String, ?> defaults,
                                        String nodeKey, String url) {
        Policy p = fromConfig(cfg);
        if (nodeKey != null && LOCAL_FIRST.contains(nodeKey.toLowerCase(Locale.ROOT))
                && hasOperatorEndpoint(cfg)) {
            p = p.withLocal();
        }
        String host = hostOf(url);
        if (host != null && isSensitiveName(host)
                && (mapHasHost(cfg, host) || mapHasHost(defaults, host))) {
            p = p.withLocal();
        }
        return p;
    }

    public static void check(String url, Policy policy) throws UnknownHostException {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        URI uri;
        try {
            uri = URI.create(url.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        check(uri, policy);
    }

    public static void check(URI uri, Policy policy) throws UnknownHostException {
        if (uri == null) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        String scheme = uri.getScheme();
        if (scheme == null || !("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        if (uri.getUserInfo() != null && !uri.getUserInfo().isEmpty()) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        String host = uri.getHost();
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        String normalized = host.endsWith(".") ? host.substring(0, host.length() - 1) : host;
        if (GATEWAY_HOSTS.contains(normalized.toLowerCase(Locale.ROOT))) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        int port = effectivePort(uri);
        Policy use = policy == null ? Policy.PUBLIC : policy;
        InetAddress[] addresses = InetAddress.getAllByName(normalized);
        if (addresses == null || addresses.length == 0) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        for (InetAddress address : addresses) {
            if (address == null || blocked(address.getAddress(), port, use)) {
                throw new IllegalArgumentException("outbound target is not allowed");
            }
        }
    }

    public static void checkEndpoint(String host, int port, Policy policy) throws UnknownHostException {
        if (host == null || host.isBlank() || port < 1 || port > 65535) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        String normalized = host.trim();
        if (normalized.startsWith("[") && normalized.endsWith("]") && normalized.length() > 2) {
            normalized = normalized.substring(1, normalized.length() - 1);
        }
        if (normalized.endsWith(".")) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        if (normalized.isBlank() || normalized.indexOf('@') >= 0 || normalized.indexOf('/') >= 0
                || normalized.indexOf('\\') >= 0) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        Policy use = policy == null ? Policy.PUBLIC : policy;
        InetAddress[] addresses = InetAddress.getAllByName(normalized);
        if (addresses == null || addresses.length == 0) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        for (InetAddress address : addresses) {
            if (address == null || blocked(address.getAddress(), port, use)) {
                throw new IllegalArgumentException("outbound target is not allowed");
            }
        }
    }

    // Report a name that does not resolve as a resolution failure, and name the kind of address a policy refusal is.
    public static void requireDirect(String host, int port) {
        String normalized;
        try {
            normalized = directHost(host);
        } catch (IllegalArgumentException e) {
            DataSupport.invalidInput("outbound target is not allowed");
            return;
        }
        if (port < 1 || port > 65535) {
            DataSupport.invalidInput("outbound target is not allowed");
        }
        InetAddress[] addresses;
        try {
            addresses = InetAddress.getAllByName(normalized);
        } catch (UnknownHostException e) {
            DataSupport.invalidInput("host name does not resolve");
            return;
        }
        String why = directRefusal(normalized, port, addresses);
        if (why != null) {
            DataSupport.invalidInput(why);
        }
    }

    // Refuse metadata and mesh addresses for a host-gateway name; any other address that name resolves to stays reachable.
    static void acceptDirect(String host, int port, InetAddress[] addresses) {
        String why = directRefusal(host, port, addresses);
        if (why != null) {
            throw new IllegalArgumentException(why);
        }
    }

    static String directRefusal(String host, int port, InetAddress[] addresses) {
        if (host == null || host.isBlank() || addresses == null || addresses.length == 0) {
            return "outbound target is not allowed";
        }
        boolean gateway = GATEWAY_HOSTS.contains(host.toLowerCase(Locale.ROOT));
        for (InetAddress address : addresses) {
            byte[] raw = address == null ? null : unwrap(address.getAddress());
            if (raw == null) {
                return "outbound target is not allowed";
            }
            if (gateway) {
                if (isMetadata(raw)) {
                    return "metadata address is not allowed";
                }
                if (isCgnat(raw) || isMeshUla(raw)) {
                    return "mesh address is not allowed";
                }
                continue;
            }
            String kind = refusedKind(raw, port);
            if (kind != null) {
                return kind;
            }
        }
        return null;
    }

    private static String refusedKind(byte[] addr, int port) {
        if (isMetadata(addr)) {
            return "metadata address is not allowed";
        }
        if (isLoopback(addr)) {
            if (port == DISPATCH_PORT || port == OPS_PORT || !ephemeralLoopbackAllowed()) {
                return "loopback address is not allowed. This container's loopback is not the machine that runs it. "
                        + "Use host.docker.internal or host.containers.internal to reach a service on that machine.";
            }
            return null;
        }
        if (isLinkLocal(addr)) {
            return "link-local address is not allowed";
        }
        if (isCgnat(addr) || isMeshUla(addr)) {
            return "mesh address is not allowed";
        }
        if (isMulticast(addr)) {
            return "multicast address is not allowed";
        }
        if (isUnspecified(addr)) {
            return "unspecified address is not allowed";
        }
        if (isTransition(addr)) {
            return "transition address is not allowed";
        }
        return null;
    }

    private static String directHost(String host) {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        String normalized = host.trim();
        if (normalized.startsWith("[") && normalized.endsWith("]") && normalized.length() > 2) {
            normalized = normalized.substring(1, normalized.length() - 1);
        }
        if (normalized.endsWith(".")) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        if (normalized.isBlank() || normalized.indexOf('@') >= 0 || normalized.indexOf('/') >= 0
                || normalized.indexOf('\\') >= 0) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        return normalized;
    }

    static boolean blocked(byte[] raw, int port, Policy policy) {
        byte[] addr = unwrap(raw);
        if (addr == null) {
            return true;
        }
        Policy use = policy == null ? Policy.PUBLIC : policy;
        if (isMetadata(addr)) {
            return true;
        }
        if (isLoopback(addr)) {
            if (port == DISPATCH_PORT || port == OPS_PORT) {
                return true;
            }
            return !(use.allowLocalLoopback() || ephemeralLoopbackAllowed());
        }
        if (isLinkLocal(addr) || isCgnat(addr) || isMeshUla(addr) || isMulticast(addr)
                || isUnspecified(addr) || isTransition(addr)) {
            return true;
        }
        if (isPrivate(addr)) {
            return !(use.allowPrivateNetwork() || use.allowLocalLoopback());
        }
        return false;
    }

    static boolean ephemeralLoopbackAllowed() {
        return Boolean.getBoolean(EPHEMERAL_LOOPBACK_PROPERTY);
    }

    private static boolean truthy(Object value) {
        if (value instanceof Boolean b) {
            return b;
        }
        if (value == null) {
            return false;
        }
        String s = String.valueOf(value).trim();
        return "true".equalsIgnoreCase(s) || "1".equals(s) || "yes".equalsIgnoreCase(s);
    }

    private static boolean hasOperatorEndpoint(Map<String, ?> cfg) {
        if (cfg == null) {
            return false;
        }
        for (String key : LOCAL_CFG_KEYS) {
            Object v = cfg.get(key);
            if (v != null && !String.valueOf(v).isBlank()) {
                return true;
            }
        }
        return false;
    }

    private static boolean mapHasHost(Map<String, ?> values, String host) {
        if (values == null || host == null) {
            return false;
        }
        for (Object value : values.values()) {
            if (!(value instanceof String s) || s.isBlank()) {
                continue;
            }
            String h = hostOf(s);
            if (h != null && h.equalsIgnoreCase(host)) {
                return true;
            }
        }
        return false;
    }

    static String hostOf(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String t = value.trim();
        try {
            if (t.contains("://")) {
                return URI.create(t).getHost();
            }
        } catch (IllegalArgumentException e) {
            return null;
        }
        return null;
    }

    private static boolean isSensitiveName(String host) {
        String h = host.toLowerCase(Locale.ROOT);
        if ("localhost".equals(h) || h.endsWith(".localhost")) {
            return true;
        }
        if (!isLiteralIp(h)) {
            return false;
        }
        try {
            byte[] addr = unwrap(InetAddress.getByName(h).getAddress());
            return isLoopback(addr) || isPrivate(addr);
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean isLiteralIp(String host) {
        return host.matches("\\d{1,3}(?:\\.\\d{1,3}){3}") || host.indexOf(':') >= 0;
    }

    static int effectivePort(URI uri) {
        if (uri.getPort() > 0) {
            return uri.getPort();
        }
        if ("https".equalsIgnoreCase(uri.getScheme())) {
            return 443;
        }
        if ("http".equalsIgnoreCase(uri.getScheme())) {
            return 80;
        }
        return -1;
    }

    private static byte[] unwrap(byte[] raw) {
        if (raw == null) {
            return null;
        }
        if (raw.length == 16 && isV4Mapped(raw)) {
            byte[] v4 = new byte[4];
            System.arraycopy(raw, 12, v4, 0, 4);
            return v4;
        }
        return raw;
    }

    private static boolean isV4Mapped(byte[] a) {
        for (int i = 0; i < 10; i++) {
            if (a[i] != 0) {
                return false;
            }
        }
        return (a[10] & 0xff) == 0xff && (a[11] & 0xff) == 0xff;
    }

    private static int u(byte b) {
        return b & 0xff;
    }

    private static boolean isLoopback(byte[] a) {
        if (a.length == 4) {
            return u(a[0]) == 127;
        }
        if (a.length == 16) {
            for (int i = 0; i < 15; i++) {
                if (a[i] != 0) {
                    return false;
                }
            }
            return a[15] == 1;
        }
        return false;
    }

    private static boolean isMetadata(byte[] a) {
        if (a.length == 4) {
            return (u(a[0]) == 169 && u(a[1]) == 254 && u(a[2]) == 169 && u(a[3]) == 254)
                    || (u(a[0]) == 168 && u(a[1]) == 63 && u(a[2]) == 129 && u(a[3]) == 16);
        }
        return false;
    }

    private static boolean isLinkLocal(byte[] a) {
        if (a.length == 4) {
            return u(a[0]) == 169 && u(a[1]) == 254;
        }
        if (a.length == 16) {
            return u(a[0]) == 0xfe && (u(a[1]) & 0xc0) == 0x80;
        }
        return false;
    }

    private static boolean isCgnat(byte[] a) {
        return a.length == 4 && u(a[0]) == 100 && u(a[1]) >= 64 && u(a[1]) <= 127;
    }

    /** Refuses the overlay prefix even when private networks are allowed. */
    private static boolean isMeshUla(byte[] a) {
        return a.length == 16
                && u(a[0]) == 0xfd && u(a[1]) == 0x7a
                && u(a[2]) == 0x11 && u(a[3]) == 0x5c
                && u(a[4]) == 0xa1 && u(a[5]) == 0xe0;
    }

    private static boolean isUnspecified(byte[] a) {
        if (a.length == 4) {
            return u(a[0]) == 0;
        }
        for (byte b : a) {
            if (b != 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMulticast(byte[] a) {
        if (a.length == 4) {
            return u(a[0]) >= 224 && u(a[0]) <= 239;
        }
        return a.length == 16 && u(a[0]) == 0xff;
    }

    private static boolean isPrivate(byte[] a) {
        if (a.length == 4) {
            int b0 = u(a[0]);
            int b1 = u(a[1]);
            if (b0 == 10) {
                return true;
            }
            if (b0 == 172 && b1 >= 16 && b1 <= 31) {
                return true;
            }
            return b0 == 192 && b1 == 168;
        }
        return a.length == 16 && (u(a[0]) & 0xfe) == 0xfc;
    }

    private static boolean isTransition(byte[] a) {
        if (a.length != 16) {
            return false;
        }
        int b0 = u(a[0]);
        int b1 = u(a[1]);
        if (b0 == 0x20 && b1 == 0x02) {
            return true; // 2002::/16
        }
        if (b0 == 0x20 && b1 == 0x01 && u(a[2]) == 0 && u(a[3]) == 0) {
            return true; // 2001::/32
        }
        // 64:ff9b::/96
        return b0 == 0x00 && b1 == 0x64 && u(a[2]) == 0xff && u(a[3]) == 0x9b
                && a[4] == 0 && a[5] == 0 && a[6] == 0 && a[7] == 0
                && a[8] == 0 && a[9] == 0 && a[10] == 0 && a[11] == 0;
    }
}
