package studioquack;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InvokeTokenTest {

    @AfterEach
    void clearOverride() {
        StudioQuackDispatch.invokeTokenOverride = null;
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
    void unsetTokenAllowsInvoke() throws Exception {
        StudioQuackDispatch.invokeTokenOverride = "";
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
