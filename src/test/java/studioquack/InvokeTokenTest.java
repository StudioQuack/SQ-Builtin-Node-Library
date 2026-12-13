package studioquack;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InvokeTokenTest {

    @AfterEach
    void clearOverride() {
        StudioQuackDispatch.invokeTokenOverride = null;
        System.clearProperty("sq.invoke.allowEmptyToken");
    }

    @Test
    void tokenRequiredOnInvokeAndCancel() throws Exception {
        StudioQuackDispatch.invokeTokenOverride = "secret";
        HttpServer server = StudioQuackDispatch.dispatcher("tpl_unary")
                .localHandler((req, helper) -> Map.of("ok", true))
                .startLocalForTest();
        HttpClient http = HttpClient.newHttpClient();
        int port = server.getAddress().getPort();
        try {
            HttpResponse<String> denied = http.send(post(port, "/invoke", null), HttpResponse.BodyHandlers.ofString());
            assertEquals(401, denied.statusCode());
            assertTrue(denied.body().contains("unauthorized"), denied.body());

            HttpResponse<String> wrong = http.send(post(port, "/invoke", "nope"), HttpResponse.BodyHandlers.ofString());
            assertEquals(401, wrong.statusCode());

            HttpResponse<String> cancel = http.send(post(port, "/invoke/cancel", null), HttpResponse.BodyHandlers.ofString());
            assertEquals(401, cancel.statusCode());

            HttpResponse<String> allowed = http.send(post(port, "/invoke", "secret"), HttpResponse.BodyHandlers.ofString());
            assertEquals(200, allowed.statusCode());
            assertTrue(allowed.body().contains("ok"), allowed.body());
        } finally {
            server.stop(0);
        }
    }

    @Test
    void unsetTokenRefusesInvoke() throws Exception {
        StudioQuackDispatch.invokeTokenOverride = "";
        System.clearProperty("sq.invoke.allowEmptyToken");
        HttpServer server = StudioQuackDispatch.dispatcher("tpl_unary")
                .localHandler((req, helper) -> Map.of("ok", true))
                .startLocalForTest();
        try {
            HttpResponse<String> resp = HttpClient.newHttpClient().send(
                    post(server.getAddress().getPort(), "/invoke", null),
                    HttpResponse.BodyHandlers.ofString());
            assertEquals(401, resp.statusCode());
            assertTrue(resp.body().contains("unauthorized"), resp.body());
        } finally {
            server.stop(0);
        }
    }

    @Test
    void emptyTokenAllowedOnlyWhenTestPropertySet() throws Exception {
        StudioQuackDispatch.invokeTokenOverride = "";
        System.setProperty("sq.invoke.allowEmptyToken", "true");
        HttpServer server = StudioQuackDispatch.dispatcher("tpl_unary")
                .localHandler((req, helper) -> Map.of("ok", true))
                .startLocalForTest();
        try {
            HttpResponse<String> resp = HttpClient.newHttpClient().send(
                    post(server.getAddress().getPort(), "/invoke", null),
                    HttpResponse.BodyHandlers.ofString());
            assertEquals(200, resp.statusCode());
        } finally {
            server.stop(0);
            System.clearProperty("sq.invoke.allowEmptyToken");
        }
    }

    @Test
    void tokenFileIsReadAndRemoved() throws Exception {
        Path dir = java.nio.file.Files.createTempDirectory("sq-invoke.");
        Path file = dir.resolve("token");
        java.nio.file.Files.writeString(file, "file-secret\n");
        try {
            assertEquals("file-secret", StudioQuackDispatch.loadInvokeToken(file.toString(), "env-secret"));
            assertFalse(java.nio.file.Files.exists(file));
        } finally {
            java.nio.file.Files.deleteIfExists(file);
            java.nio.file.Files.deleteIfExists(dir);
        }
    }

    @Test
    void tokenFileSymlinkIsNotFollowed() throws Exception {
        Path dir = java.nio.file.Files.createTempDirectory("sq-tok");
        Path real = dir.resolve("real");
        java.nio.file.Files.writeString(real, "secret-value");
        Path link = dir.resolve("link");
        java.nio.file.Files.createSymbolicLink(link, real);
        try {
            assertEquals("from-env", StudioQuackDispatch.loadInvokeToken(link.toString(), "from-env"));
            assertTrue(java.nio.file.Files.exists(real));
        } finally {
            java.nio.file.Files.deleteIfExists(link);
            java.nio.file.Files.deleteIfExists(real);
            java.nio.file.Files.deleteIfExists(dir);
        }
    }

    @Test
    void forwardedRelayPresentsConfiguredInvokeToken() throws Exception {
        StudioQuackDispatch.invokeTokenOverride = "relay-secret";
        HttpServer client = StudioQuackDispatch.dispatcher("tpl_client")
                .localHandler((req, helper) -> Map.of("relayed", true))
                .startLocalForTest();
        HttpServer master = HttpServer.create(new java.net.InetSocketAddress("127.0.0.1", 0), 0);
        int clientPort = client.getAddress().getPort();
        master.createContext("/invoke", ex -> {
            if (StudioQuackDispatch.rejectIfUnauthorized(ex)) {
                return;
            }
            StudioQuackDispatch.forwardRaw(ex, clientPort, StudioQuackDispatch.readUtf8(ex), "tpl_client");
        });
        master.start();
        HttpClient http = HttpClient.newHttpClient();
        try {
            // Direct unauthenticated call to client still fails closed with 401.
            HttpResponse<String> directDenied = http.send(
                    post(clientPort, "/invoke", null), HttpResponse.BodyHandlers.ofString());
            assertEquals(401, directDenied.statusCode());

            // Authorized call through master succeeds because forwardRaw attaches X-SQ-Invoke-Token.
            HttpRequest req = HttpRequest.newBuilder(
                            URI.create("http://127.0.0.1:" + master.getAddress().getPort() + "/invoke"))
                    .header("Content-Type", "application/json")
                    .header("X-SQ-Invoke-Token", "relay-secret")
                    .POST(HttpRequest.BodyPublishers.ofString("{\"templateId\":\"tpl_client\",\"requestId\":\"r2\"}"))
                    .build();
            HttpResponse<String> relayed = http.send(req, HttpResponse.BodyHandlers.ofString());
            assertEquals(200, relayed.statusCode());
            assertTrue(relayed.body().contains("relayed"), relayed.body());
        } finally {
            master.stop(0);
            client.stop(0);
        }
    }

    private static HttpRequest post(int port, String path, String token) {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString("{\"templateId\":\"tpl_unary\",\"requestId\":\"r1\"}"));
        if (token != null) {
            b.header("X-SQ-Invoke-Token", token);
        }
        return b.build();
    }
}
