package com.studioquack.nodelibrary.nodes.protocol;

import org.junit.jupiter.api.Test;
import studioquack.StudioQuackError;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StrictHostBindingTest {

    @Test
    void bareFingerprintRefusesInputHostOverride() {
        StudioQuackError e = assertThrows(StudioQuackError.class, () -> ProtocolSupport.requireHost(
                Map.of("host", "evil.example"),
                Map.of("host", "db.example"),
                "SHA256:abc"));
        assertEquals("INVALID_INPUT", e.errorCode());
        assertEquals("db.example", ProtocolSupport.requireHost(
                Map.of(), Map.of("host", "db.example"), "SHA256:abc"));
    }

    @Test
    void knownHostsFileStillAcceptsTheInputHost() {
        String known = "db.example ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA";
        assertEquals("other.example", ProtocolSupport.requireHost(
                Map.of("host", "other.example"),
                Map.of("host", "db.example"),
                known));
    }
}
