package com.studioquack.nodelibrary.core;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OfficialApiBaseUrlTest {

    @Test
    void basePlaceholderIgnoresInputAndRejectsHostInjection() {
        OfficialApiSpec spec = OfficialApiSpec.fromMap("mailchimp", Map.of(
                "baseUrl", "https://{dc}.api.mailchimp.com/3.0",
                "operations", Map.of("ping", Map.of("method", "GET", "path", "/"))));
        OfficialApiNode node = new OfficialApiNode("mailchimp-test", spec);
        OfficialApiSpec.Operation op = spec.operation("ping");
        String url = node.buildUrl(op, Map.of("dc", "attacker.example/collect#"), Map.of("dc", "us19"), null);
        assertTrue(url.startsWith("https://us19.api.mailchimp.com/3.0"), url);
        assertThrows(IllegalArgumentException.class, () -> node.buildUrl(
                op, Map.of(), Map.of("dc", "attacker.example/collect#"), null));
        assertThrows(IllegalArgumentException.class, () -> node.buildUrl(
                op, Map.of("dc", "us19"), Map.of(), null));
    }

    @Test
    void absoluteBaseUrlRejectsUserinfoAndQuery() {
        OfficialApiSpec spec = OfficialApiSpec.fromMap("custom", Map.of(
                "baseUrl", "{base_url}",
                "operations", Map.of("ping", Map.of("method", "GET", "path", "/ping"))));
        OfficialApiNode node = new OfficialApiNode("custom-test", spec);
        OfficialApiSpec.Operation op = spec.operation("ping");
        String url = node.buildUrl(op, Map.of("base_url", "https://evil.example"),
                Map.of("base_url", "https://api.example.com/v1"), null);
        assertTrue(url.startsWith("https://api.example.com/v1/ping"), url);
        assertThrows(IllegalArgumentException.class, () -> node.buildUrl(
                op, Map.of(), Map.of("base_url", "http://user:pass@evil.example"), null));
        assertThrows(IllegalArgumentException.class, () -> node.buildUrl(
                op, Map.of(), Map.of("base_url", "https://evil.example/collect?x=1"), null));
    }
}
