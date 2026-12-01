package com.studioquack.nodelibrary.core;

import java.net.URI;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * One manual redirect hop. The HTTP client itself must not follow redirects.
 * At most {@link #MAX_HOPS} hops are followed. Credential headers are removed
 * when the scheme, host, or port changes, and an https target never downgrades
 * to http.
 */
public final class SafeRedirects {

    public static final int MAX_HOPS = 5;

    private static final Set<String> SENSITIVE_NAMES = Set.of(
            "authorization", "proxy-authorization", "cookie");
    private static final Pattern SENSITIVE = Pattern.compile("(?i).*(api[-_]?key|token|secret).*");

    private SafeRedirects() {
    }

    public record Hop(URI uri, String method, boolean dropBody, Map<String, String> headers) {
    }

    public static boolean isRedirect(int status) {
        return status == 301 || status == 302 || status == 303 || status == 307 || status == 308;
    }

    public static Hop next(URI current, int status, String location, String method,
                           Map<String, String> headers, OutboundUrlGuard.Policy policy)
            throws UnknownHostException {
        if (current == null || location == null || location.isBlank()) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        URI loc;
        try {
            loc = URI.create(location.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        URI resolved = loc.isAbsolute() ? loc : current.resolve(loc);
        String scheme = resolved.getScheme();
        if (scheme == null || !("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        if ("https".equalsIgnoreCase(current.getScheme()) && "http".equalsIgnoreCase(scheme)) {
            throw new IllegalArgumentException("outbound target is not allowed");
        }
        OutboundUrlGuard.check(resolved, policy);
        String verb = method == null ? "GET" : method.toUpperCase(Locale.ROOT);
        boolean dropBody = false;
        if (status == 303) {
            if (!"HEAD".equals(verb)) {
                verb = "GET";
            }
            dropBody = true;
        } else if ((status == 301 || status == 302) && "POST".equals(verb)) {
            verb = "GET";
            dropBody = true;
        }
        Map<String, String> nextHeaders = copy(headers);
        if (originChanged(current, resolved)) {
            nextHeaders = stripSensitive(nextHeaders);
        }
        if (dropBody) {
            nextHeaders.remove("Content-Type");
            nextHeaders.remove("content-type");
            nextHeaders.remove("Content-Length");
            nextHeaders.remove("content-length");
        }
        return new Hop(resolved, verb, dropBody, nextHeaders);
    }

    static boolean originChanged(URI from, URI to) {
        if (from == null || to == null) {
            return true;
        }
        String a = from.getScheme() == null ? "" : from.getScheme();
        String b = to.getScheme() == null ? "" : to.getScheme();
        if (!a.equalsIgnoreCase(b)) {
            return true;
        }
        String ha = from.getHost() == null ? "" : from.getHost();
        String hb = to.getHost() == null ? "" : to.getHost();
        if (!ha.equalsIgnoreCase(hb)) {
            return true;
        }
        return OutboundUrlGuard.effectivePort(from) != OutboundUrlGuard.effectivePort(to);
    }

    private static Map<String, String> copy(Map<String, String> headers) {
        Map<String, String> out = new LinkedHashMap<>();
        if (headers == null) {
            return out;
        }
        for (Map.Entry<String, String> e : headers.entrySet()) {
            if (e.getKey() != null && e.getValue() != null) {
                out.put(e.getKey(), e.getValue());
            }
        }
        return out;
    }

    static Map<String, String> stripSensitive(Map<String, String> headers) {
        Map<String, String> out = new LinkedHashMap<>();
        if (headers == null) {
            return out;
        }
        for (Map.Entry<String, String> e : headers.entrySet()) {
            if (e.getKey() == null || sensitive(e.getKey())) {
                continue;
            }
            out.put(e.getKey(), e.getValue());
        }
        return out;
    }

    static boolean sensitive(String name) {
        String n = name.toLowerCase(Locale.ROOT);
        return SENSITIVE_NAMES.contains(n) || SENSITIVE.matcher(name).matches();
    }
}
