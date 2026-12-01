package com.studioquack.nodelibrary.core;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.net.InetSocketAddress;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SafeRedirectTest {

    @Test
    void postRedirectBecomesGetAndStripsCredentialsOnOriginChange() throws Exception {
        SafeRedirects.Hop hop = SafeRedirects.next(
                URI.create("https://1.1.1.1/v1"),
                302,
                "https://8.8.8.8/next",
                "POST",
                Map.of("Authorization", "Bearer s", "X-Api-Key", "k", "X-Trace", "1", "Content-Type", "application/json"),
                OutboundUrlGuard.Policy.PUBLIC);
        assertEquals("GET", hop.method());
        assertTrue(hop.dropBody());
        assertEquals("1", hop.headers().get("X-Trace"));
        assertFalse(hop.headers().containsKey("Authorization"));
        assertFalse(hop.headers().containsKey("X-Api-Key"));
        assertFalse(hop.headers().containsKey("Content-Type"));
    }

    @Test
    void httpsDoesNotDowngrade() {
        assertThrows(IllegalArgumentException.class, () -> SafeRedirects.next(
                URI.create("https://api.example/v1"),
                302,
                "http://api.example/v1",
                "GET",
                Map.of(),
                OutboundUrlGuard.Policy.PUBLIC));
    }

    @Test
    void redirectDropsAuthorizationWhenThePortChanges() throws Exception {
        AtomicReference<String> auth = new AtomicReference<>("unset");
        AtomicReference<String> trace = new AtomicReference<>("unset");
        HttpServer dest = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        dest.createContext("/land", ex -> {
            auth.set(ex.getRequestHeaders().getFirst("Authorization"));
            trace.set(ex.getRequestHeaders().getFirst("X-Trace"));
            byte[] body = "landed".getBytes();
            ex.sendResponseHeaders(200, body.length);
            ex.getResponseBody().write(body);
            ex.close();
        });
        dest.start();
        HttpServer src = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        int destPort = dest.getAddress().getPort();
        src.createContext("/", ex -> {
            ex.getResponseHeaders().put("Location", List.of("http://127.0.0.1:" + destPort + "/land"));
            ex.sendResponseHeaders(302, -1);
            ex.close();
        });
        src.start();
        try {
            DataSupport.HttpResp resp = DataSupport.get(
                    "http://127.0.0.1:" + src.getAddress().getPort() + "/",
                    Map.of("Authorization", "Bearer secret", "X-Trace", "keep"),
                    5);
            assertEquals(200, resp.status());
            assertEquals("landed", resp.body());
            assertNull(auth.get());
            assertEquals("keep", trace.get());
        } finally {
            src.stop(0);
            dest.stop(0);
        }
    }
}
