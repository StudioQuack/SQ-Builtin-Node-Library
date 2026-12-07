package com.studioquack.nodelibrary.nodes.web;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import studioquack.StudioQuackError;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedTrustManager;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.concurrent.atomic.AtomicReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNull;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Validation, non-2xx, and credential-redaction paths. */
class HttpRequestNodeTest {

    private final HttpRequestNode node = new HttpRequestNode();

    @Test
    void emptyUrlIsInvalidInput() {
        StudioQuackError e = assertThrows(StudioQuackError.class,
                () -> node.handle(request(Map.of("url", "", "method", "GET")), null));
        assertEquals("INVALID_INPUT", e.errorCode());
        assertEquals("URL is missing", e.getMessage());
    }

    @Test
    void disallowedMethodIsInvalidInput() {
        StudioQuackError e = assertThrows(StudioQuackError.class,
                () -> node.handle(request(Map.of(
                        "url", "https://example.com/post", "method", "TRACE")), null));
        assertEquals("INVALID_INPUT", e.errorCode());
        assertEquals("HTTP Request Error: method not allowed: TRACE", e.getMessage());
    }

    @Test
    void badSchemeIsInvalidInput() {
        StudioQuackError e = assertThrows(StudioQuackError.class,
                () -> node.handle(request(Map.of(
                        "url", "ftp://files.example.com/a", "method", "GET")), null));
        assertEquals("INVALID_INPUT", e.errorCode());
        assertEquals("HTTP Request Error: unsupported URL scheme: ftp", e.getMessage());
    }

    @Test
    void non2xxThrowsHttpStatus() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", ex -> respond(ex, 503, "busy"));
        server.start();
        try {
            String url = "http://127.0.0.1:" + server.getAddress().getPort() + "/";
            StudioQuackError e = assertThrows(StudioQuackError.class,
                    () -> node.handle(request(Map.of("url", url, "method", "GET")), null));
            assertEquals("HTTP_503", e.errorCode());
            assertTrue(e.getMessage().contains("HTTP 503"), e.getMessage());
        } finally {
            server.stop(0);
        }
    }

    @Test
    void unauthorizedThrowsAuthFailedAndRedactsCredential() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", ex -> respond(ex, 401, "nope"));
        server.start();
        try {
            String secret = "supersecret-token";
            String url = "http://127.0.0.1:" + server.getAddress().getPort() + "/?token=" + secret;
            StudioQuackError e = assertThrows(StudioQuackError.class,
                    () -> node.handle(request(Map.of(
                            "url", url,
                            "method", "GET",
                            "headers", Map.of("Authorization", secret))), null));
            assertEquals("AUTH_FAILED", e.errorCode());
            assertTrue(e.getMessage().contains("HTTP 401"), e.getMessage());
            assertFalse(e.getMessage().contains(secret), e.getMessage());
        } finally {
            server.stop(0);
        }
    }

    @Test
    void rateLimitThrowsRateLimited() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", ex -> respond(ex, 429, "slow"));
        server.start();
        try {
            String url = "http://127.0.0.1:" + server.getAddress().getPort() + "/";
            StudioQuackError e = assertThrows(StudioQuackError.class,
                    () -> node.handle(request(Map.of("url", url, "method", "GET")), null));
            assertEquals("RATE_LIMITED", e.errorCode());
            assertTrue(e.getMessage().contains("HTTP 429"), e.getMessage());
        } finally {
            server.stop(0);
        }
    }

    @Test
    void transportFailureThrowsRequestFailed() {
        StudioQuackError e = assertThrows(StudioQuackError.class,
                () -> node.handle(request(Map.of(
                        "url", "http://127.0.0.1:1/nope", "method", "GET")), null));
        assertEquals("REQUEST_FAILED", e.errorCode());
        assertTrue(e.getMessage().startsWith("HTTP Request Error:"), e.getMessage());
    }

    private static void respond(com.sun.net.httpserver.HttpExchange ex, int status, String body)
            throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static Map<String, Object> request(Map<String, Object> input) {
        return Map.of("inputVariables", Map.of("input", input));
    }

    @Test
    void verifyTlsFalseIsRefusedWhenDisallowed() {
        System.setProperty("SQ_DISALLOW_INSECURE_TLS", "true");
        try {
            StudioQuackError e = assertThrows(StudioQuackError.class,
                    () -> node.handle(request(Map.of("url", "https://127.0.0.1/"), Map.of(
                            "verifyTLSDefault", "false")), null));
            assertEquals("INVALID_INPUT", e.errorCode());
            assertTrue(e.getMessage().contains("SQ_DISALLOW_INSECURE_TLS"), e.getMessage());
        } finally {
            System.clearProperty("SQ_DISALLOW_INSECURE_TLS");
        }
    }

    @Test
    void verifyTlsFalseStillConnectsWhenTheFlagIsUnset() throws Exception {
        if ("true".equalsIgnoreCase(System.getenv("SQ_DISALLOW_INSECURE_TLS"))) {
            return;
        }
        Path dir = Files.createTempDirectory("sq-tls");
        Path store = dir.resolve("server.p12");
        try (SSLServerSocket server = tlsServer(store, false, false)) {
            int port = server.getLocalPort();
            AtomicReference<Throwable> failure = new AtomicReference<>();
            Thread accepted = Thread.startVirtualThread(() -> {
                try {
                    answerHttp(server);
                } catch (Throwable t) {
                    failure.set(t);
                }
            });
            Map<String, Object> result = node.handle(request(Map.of(
                    "url", "https://127.0.0.1:" + port + "/",
                    "method", "GET"), Map.of("verifyTLSDefault", "false")), null);
            @SuppressWarnings("unchecked")
            Map<String, Object> output = (Map<String, Object>) result.get("output");
            assertTrue(String.valueOf(output.get("result")).contains("Status: 200"),
                    String.valueOf(output));
            accepted.join(5_000);
            if (failure.get() != null) {
                throw new AssertionError(failure.get());
            }
        } finally {
            deleteTree(dir);
        }
    }

    @Test
    void hybridTlsNegotiatesX25519MlKem768() throws Exception {
        assertTrue(HybridHttpTls.available(), "hybrid TLS context must build");
        assertNull(Security.getProvider("BC"));
        assertNull(Security.getProvider("BCJSSE"));
        Path dir = Files.createTempDirectory("sq-pq-tls");
        Path store = dir.resolve("server.p12");
        try (SSLServerSocket server = tlsServer(store, true, true)) {
            int port = server.getLocalPort();
            AtomicReference<String> protocol = new AtomicReference<>();
            AtomicReference<Throwable> failure = new AtomicReference<>();
            Thread accepted = Thread.startVirtualThread(() -> {
                try (SSLSocket socket = (SSLSocket) server.accept()) {
                    socket.startHandshake();
                    protocol.set(socket.getSession().getProtocol());
                } catch (Throwable t) {
                    failure.set(t);
                }
            });
            SSLContext client = HybridHttpTls.clientContext(trustAll());
            assertTrue(client != null);
            try (SSLSocket socket = (SSLSocket) client.getSocketFactory().createSocket("127.0.0.1", port)) {
                SSLParameters params = HybridHttpTls.parameters(client);
                params.setProtocols(new String[]{"TLSv1.3"});
                params.setNamedGroups(new String[]{HybridHttpTls.HYBRID_GROUP});
                socket.setSSLParameters(params);
                socket.startHandshake();
                assertEquals("TLSv1.3", socket.getSession().getProtocol());
                assertTrue(socket.getSession().getCipherSuite().startsWith("TLS_"),
                        socket.getSession().getCipherSuite());
            }
            accepted.join(10_000);
            if (failure.get() != null) {
                throw new AssertionError(failure.get());
            }
            assertEquals("TLSv1.3", protocol.get());
            AtomicReference<Throwable> classicServer = new AtomicReference<>();
            Thread classicAccept = Thread.startVirtualThread(() -> {
                try (SSLSocket socket = (SSLSocket) server.accept()) {
                    socket.setSoTimeout(3_000);
                    socket.startHandshake();
                    classicServer.set(new AssertionError("x25519 handshake completed"));
                } catch (Throwable t) {
                    classicServer.set(t);
                }
            });
            SSLContext classic = HybridHttpTls.clientContext(trustAll());
            boolean classicCompleted = false;
            try (SSLSocket socket = (SSLSocket) classic.getSocketFactory().createSocket("127.0.0.1", port)) {
                socket.setSoTimeout(3_000);
                SSLParameters params = classic.getDefaultSSLParameters();
                params.setProtocols(new String[]{"TLSv1.3"});
                params.setNamedGroups(new String[]{"x25519"});
                socket.setSSLParameters(params);
                socket.startHandshake();
                classicCompleted = true;
            } catch (Exception expected) {
                classicCompleted = false;
            }
            classicAccept.join(5_000);
            assertTrue(!classicCompleted, "x25519-only client must not complete against an "
                    + HybridHttpTls.HYBRID_GROUP + " server: " + classicServer.get());
        } finally {
            deleteTree(dir);
        }
    }

    @Test
    void defaultTrustRejectsUntrustedCertWithoutInternalError() throws Exception {
        Path dir = Files.createTempDirectory("sq-pq-http-untrusted");
        Path store = dir.resolve("server.p12");
        try (SSLServerSocket server = tlsServer(store, true, false)) {
            int port = server.getLocalPort();
            Thread accepted = Thread.startVirtualThread(() -> {
                try (SSLSocket socket = (SSLSocket) server.accept()) {
                    socket.setSoTimeout(5_000);
                    socket.startHandshake();
                } catch (Throwable ignored) {
                    // client must reject the self-signed certificate
                }
            });
            Exception err = assertThrows(Exception.class, () -> WebNodeSupport.send(
                    "GET",
                    java.net.URI.create("https://127.0.0.1:" + port + "/"),
                    Map.of(),
                    null,
                    5,
                    true,
                    1024,
                    java.net.http.HttpClient.Redirect.NEVER));
            accepted.join(5_000);
            assertFalse(hasCause(err, UnsupportedOperationException.class),
                    "default trust manager must not throw UnsupportedOperationException: " + err);
            assertFalse(String.valueOf(err.getMessage()).contains("internal_error(80)"),
                    "must fail with certificate verification, not internal_error(80): " + err);
        } finally {
            deleteTree(dir);
        }
    }

    @Test
    void httpClientWithBcjssePkixTrustCompletesTls13Request() throws Exception {
        Path dir = Files.createTempDirectory("sq-pq-http-trusted");
        Path store = dir.resolve("server.p12");
        try (SSLServerSocket server = tlsServer(store, true, false)) {
            int port = server.getLocalPort();
            AtomicReference<Throwable> failure = new AtomicReference<>();
            Thread accepted = Thread.startVirtualThread(() -> {
                try {
                    answerHttp(server);
                } catch (Throwable t) {
                    failure.set(t);
                }
            });
            KeyStore trustStore = KeyStore.getInstance("PKCS12");
            try (InputStream in = Files.newInputStream(store)) {
                trustStore.load(in, "changeit".toCharArray());
            }
            SSLContext ctx = HybridHttpTls.clientContext(HybridHttpTls.trustManagers(trustStore));
            assertTrue(ctx != null);
            try (java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder()
                    .connectTimeout(java.time.Duration.ofSeconds(5))
                    .sslContext(ctx)
                    .sslParameters(HybridHttpTls.parameters(ctx))
                    .build()) {
                java.net.http.HttpRequest req = java.net.http.HttpRequest.newBuilder(
                                java.net.URI.create("https://127.0.0.1:" + port + "/"))
                        .timeout(java.time.Duration.ofSeconds(5))
                        .GET()
                        .build();
                java.net.http.HttpResponse<String> resp = client.send(
                        req, java.net.http.HttpResponse.BodyHandlers.ofString());
                assertEquals(200, resp.statusCode());
                assertEquals("ok", resp.body());
                assertEquals("TLSv1.3", resp.sslSession().orElseThrow().getProtocol());
            }
            accepted.join(5_000);
            if (failure.get() != null) {
                throw new AssertionError(failure.get());
            }
        } finally {
            deleteTree(dir);
        }
    }

    private static boolean hasCause(Throwable t, Class<? extends Throwable> type) {
        for (Throwable cur = t; cur != null; cur = cur.getCause()) {
            if (type.isInstance(cur)) {
                return true;
            }
        }
        return false;
    }

    private static Map<String, Object> request(Map<String, Object> input, Map<String, Object> config) {
        List<Map<String, Object>> params = new ArrayList<>();
        config.forEach((key, value) -> {
            Map<String, Object> param = new LinkedHashMap<>();
            param.put("shortCode", key);
            param.put("value", value);
            params.add(param);
        });
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("configurationParameters", params);
        Map<String, Object> currentNode = new LinkedHashMap<>();
        currentNode.put("data", data);
        Map<String, Object> executionContext = new LinkedHashMap<>();
        executionContext.put("currentNode", currentNode);
        Map<String, Object> request = new LinkedHashMap<>();
        request.put("executionContext", executionContext);
        request.put("inputVariables", Map.of("input", input));
        return request;
    }

    private static SSLServerSocket tlsServer(Path store, boolean bouncyCastle, boolean hybridOnly)
            throws Exception {
        Process process = new ProcessBuilder(
                System.getProperty("java.home") + "/bin/keytool",
                "-genkeypair", "-alias", "s", "-keyalg", "RSA", "-keysize", "2048",
                "-storetype", "PKCS12", "-keystore", store.toString(),
                "-storepass", "changeit", "-keypass", "changeit",
                "-dname", "CN=localhost", "-ext", "SAN=ip:127.0.0.1,dns:localhost",
                "-validity", "1", "-noprompt")
                .redirectErrorStream(true)
                .start();
        String log = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        if (process.waitFor() != 0) {
            throw new IllegalStateException(log);
        }
        KeyStore keys = KeyStore.getInstance("PKCS12");
        try (InputStream in = Files.newInputStream(store)) {
            keys.load(in, "changeit".toCharArray());
        }
        KeyManagerFactory factory = bouncyCastle
                ? KeyManagerFactory.getInstance("PKIX", HybridHttpTls.jsse())
                : KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        factory.init(keys, "changeit".toCharArray());
        SSLContext context = bouncyCastle
                ? HybridHttpTls.serverContext(factory.getKeyManagers())
                : SSLContext.getInstance("TLS");
        if (!bouncyCastle) {
            context.init(factory.getKeyManagers(), null, null);
        }
        SSLServerSocket server = (SSLServerSocket) context.getServerSocketFactory().createServerSocket(0);
        SSLParameters params = context.getDefaultSSLParameters();
        params.setProtocols(new String[]{"TLSv1.3", "TLSv1.2"});
        String[] groups = hybridOnly
                ? new String[]{HybridHttpTls.HYBRID_GROUP}
                : new String[]{HybridHttpTls.HYBRID_GROUP, "x25519", "secp256r1"};
        try {
            params.setNamedGroups(groups);
        } catch (IllegalArgumentException e) {
            if (bouncyCastle) {
                throw e;
            }
            params.setNamedGroups(new String[]{"x25519", "secp256r1"});
        }
        server.setSSLParameters(params);
        return server;
    }

    private static void answerHttp(SSLServerSocket server) {
        try (SSLSocket socket = (SSLSocket) server.accept()) {
            socket.startHandshake();
            InputStream in = socket.getInputStream();
            byte[] buf = new byte[4096];
            int n = in.read(buf);
            if (n < 0) {
                return;
            }
            byte[] body = "ok".getBytes(StandardCharsets.UTF_8);
            String response = "HTTP/1.1 200 OK\r\nContent-Length: " + body.length
                    + "\r\nConnection: close\r\n\r\n";
            OutputStream out = socket.getOutputStream();
            out.write(response.getBytes(StandardCharsets.US_ASCII));
            out.write(body);
            out.flush();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static TrustManager[] trustAll() {
        return new TrustManager[]{new X509ExtendedTrustManager() {
            @Override
            public void checkClientTrusted(X509Certificate[] chain, String authType) {
            }

            @Override
            public void checkServerTrusted(X509Certificate[] chain, String authType) {
            }

            @Override
            public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket) {
            }

            @Override
            public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket) {
            }

            @Override
            public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine) {
            }

            @Override
            public void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine engine) {
            }

            @Override
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
    }

    private static void deleteTree(Path dir) throws IOException {
        if (dir == null || !Files.exists(dir)) {
            return;
        }
        try (var walk = Files.walk(dir)) {
            walk.sorted(java.util.Comparator.reverseOrder()).forEach(path -> {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ignored) {
                    // temp dir cleanup is best-effort
                }
            });
        }
    }
}
