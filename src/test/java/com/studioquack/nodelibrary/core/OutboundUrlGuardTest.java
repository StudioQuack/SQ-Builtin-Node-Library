package com.studioquack.nodelibrary.core;

import org.junit.jupiter.api.Test;
import studioquack.StudioQuackError;

import java.net.InetAddress;
import java.net.UnknownHostException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OutboundUrlGuardTest {

    @Test
    void blocksLoopbackMetadataMeshAndPrivateByDefault() {
        String key = OutboundUrlGuard.EPHEMERAL_LOOPBACK_PROPERTY;
        String previous = System.getProperty(key);
        System.clearProperty(key);
        try {
        OutboundUrlGuard.Policy pub = OutboundUrlGuard.Policy.PUBLIC;
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://127.0.0.1:9/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://127.0.0.1:8080/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://127.0.0.1:9876/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[::1]/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://169.254.169.254/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://168.63.129.16/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://10.1.2.3/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://192.168.1.9/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://172.16.0.4/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://100.64.0.1/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://100.127.255.255/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[::ffff:169.254.169.254]/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[::ffff:127.0.0.1]/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[::ffff:100.64.0.1]/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[fd7a:115c:a1e0::1]/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://0.0.0.1/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://224.0.0.1/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[fd00::1]/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://host.docker.internal/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://host.containers.internal/", pub));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://user:pass@example.com/", pub));
        } finally {
            restore(key, previous);
        }
    }

    @Test
    void privateOptInStillBlocksMetadataAndDispatcherPorts() throws Exception {
        OutboundUrlGuard.Policy local = OutboundUrlGuard.Policy.PUBLIC.withLocal();
        assertDoesNotThrow(() -> OutboundUrlGuard.check("http://10.1.2.3/", local));
        assertDoesNotThrow(() -> OutboundUrlGuard.check("http://192.168.1.9:11434/", local));
        assertDoesNotThrow(() -> OutboundUrlGuard.check("http://127.0.0.1:11434/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://127.0.0.1:8080/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://127.0.0.1:9876/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://169.254.169.254/latest/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://168.63.129.16/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://100.64.1.1/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[fd7a:115c:a1e0::1]/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[::ffff:169.254.169.254]/latest/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[::ffff:127.0.0.1]:8080/", local));
        assertDoesNotThrow(() -> OutboundUrlGuard.check("http://[::ffff:10.1.2.3]/", local));
        assertDoesNotThrow(() -> OutboundUrlGuard.check("http://[fd00::1]/", local));
        assertDoesNotThrow(() -> OutboundUrlGuard.check("http://[::ffff:127.0.0.1]:11434/", local));
        assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://[2002:0:0:0:0:0:0:1]/", local));
        String key = OutboundUrlGuard.EPHEMERAL_LOOPBACK_PROPERTY;
        String previous = System.getProperty(key);
        System.clearProperty(key);
        try {
            OutboundUrlGuard.Policy priv = OutboundUrlGuard.Policy.PUBLIC.withPrivate();
            assertDoesNotThrow(() -> OutboundUrlGuard.check("http://10.1.2.3/", priv));
            assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.check("http://127.0.0.1:11434/", priv));
        } finally {
            restore(key, previous);
        }
    }

    @Test
    void directSocketAllowsPrivateAndRefusesMetadata() {
        String key = OutboundUrlGuard.EPHEMERAL_LOOPBACK_PROPERTY;
        String previous = System.getProperty(key);
        System.clearProperty(key);
        try {
            OutboundUrlGuard.Policy priv = OutboundUrlGuard.Policy.PUBLIC.withPrivate();
            assertDoesNotThrow(() -> OutboundUrlGuard.checkEndpoint("10.1.2.3", 5432, priv));
            assertDoesNotThrow(() -> OutboundUrlGuard.checkEndpoint("192.168.1.9", 3306, priv));
            assertDoesNotThrow(() -> OutboundUrlGuard.checkEndpoint("172.16.0.4", 1433, priv));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.checkEndpoint("169.254.169.254", 80, priv));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.checkEndpoint("168.63.129.16", 80, priv));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.checkEndpoint("127.0.0.1", 5432, priv));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.checkEndpoint("100.64.0.1", 5432, priv));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.checkEndpoint("[fd7a:115c:a1e0::1]", 5432, priv));
        } finally {
            restore(key, previous);
        }
    }

    @Test
    void directClientsAllowGatewayNamesAndRefuseEachBlockedClass() throws Exception {
        String key = OutboundUrlGuard.EPHEMERAL_LOOPBACK_PROPERTY;
        String previous = System.getProperty(key);
        System.clearProperty(key);
        try {
            assertDoesNotThrow(() -> OutboundUrlGuard.requireDirect("10.1.2.3", 5432));
            assertDoesNotThrow(() -> OutboundUrlGuard.requireDirect("192.168.1.9", 3306));
            assertDoesNotThrow(() -> OutboundUrlGuard.requireDirect("172.16.0.4", 1433));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("169.254.169.254", 80));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("168.63.129.16", 80));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("169.254.1.2", 5432));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("127.0.0.1", 5432));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("[::1]", 5432));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("100.64.0.1", 5432));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("[fd7a:115c:a1e0::1]", 5432));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("224.0.0.1", 9));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("0.0.0.0", 1));
            assertThrows(StudioQuackError.class, () -> OutboundUrlGuard.requireDirect("[2002::1]", 443));

            byte[] pasta = {(byte) 169, (byte) 254, 1, 2};
            assertDoesNotThrow(() -> OutboundUrlGuard.acceptDirect("host.docker.internal", 5432,
                    new InetAddress[]{InetAddress.getByAddress("host.docker.internal", pasta)}));
            assertDoesNotThrow(() -> OutboundUrlGuard.acceptDirect("host.containers.internal", 5432,
                    new InetAddress[]{InetAddress.getByAddress("host.containers.internal", pasta)}));
            assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.acceptDirect(
                    "host.docker.internal", 80,
                    new InetAddress[]{InetAddress.getByAddress("host.docker.internal",
                            new byte[]{(byte) 169, (byte) 254, (byte) 169, (byte) 254})}));
            assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.acceptDirect(
                    "host.containers.internal", 5432,
                    new InetAddress[]{InetAddress.getByAddress("host.containers.internal",
                            new byte[]{100, 64, 0, 1})}));
            assertThrows(IllegalArgumentException.class, () -> OutboundUrlGuard.acceptDirect(
                    "HOST.DOCKER.INTERNAL", 5432,
                    new InetAddress[]{InetAddress.getByAddress("host.docker.internal", new byte[]{
                            (byte) 0xfd, 0x7a, 0x11, 0x5c, (byte) 0xa1, (byte) 0xe0,
                            0, 0, 0, 0, 0, 0, 0, 0, 0, 1})}));

            StudioQuackError loopback = assertThrows(StudioQuackError.class,
                    () -> OutboundUrlGuard.requireDirect("127.0.0.1", 5432));
            assertTrue(loopback.getMessage().contains("loopback"), loopback.getMessage());
            assertTrue(loopback.getMessage().contains("host.docker.internal"), loopback.getMessage());
            StudioQuackError missing = assertThrows(StudioQuackError.class,
                    () -> OutboundUrlGuard.requireDirect("no-such-host.invalid", 5432));
            assertTrue(missing.getMessage().contains("does not resolve"), missing.getMessage());
            assertFalse(missing.getMessage().contains("not allowed"), missing.getMessage());

            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.check("http://host.docker.internal/", OutboundUrlGuard.Policy.PUBLIC));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.check("http://host.containers.internal/", OutboundUrlGuard.Policy.PUBLIC));
        } finally {
            restore(key, previous);
        }
    }

    private static void restore(String key, String previous) {
        if (previous == null) {
            System.clearProperty(key);
        } else {
            System.setProperty(key, previous);
        }
    }

    @Test
    void ephemeralLoopbackPropertyAllowsTestPortsOnly() {
        String key = OutboundUrlGuard.EPHEMERAL_LOOPBACK_PROPERTY;
        String previous = System.getProperty(key);
        try {
            System.clearProperty(key);
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.check("http://127.0.0.1:9/", OutboundUrlGuard.Policy.PUBLIC));
            System.setProperty(key, "true");
            assertDoesNotThrow(() -> OutboundUrlGuard.check("http://127.0.0.1:9/", OutboundUrlGuard.Policy.PUBLIC));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.check("http://127.0.0.1:8080/", OutboundUrlGuard.Policy.PUBLIC));
            assertThrows(IllegalArgumentException.class,
                    () -> OutboundUrlGuard.check("http://10.1.2.3/", OutboundUrlGuard.Policy.PUBLIC));
        } finally {
            restore(key, previous);
        }
    }

    @Test
    void operatorConfiguredLocalHostIsAllowed() throws UnknownHostException {
        OutboundUrlGuard.Policy p = OutboundUrlGuard.forOperatorUrl(
                java.util.Map.of("base_url", "http://127.0.0.1:11434"),
                java.util.Map.of(),
                "ollama",
                "http://127.0.0.1:11434/api/chat");
        OutboundUrlGuard.check("http://127.0.0.1:11434/api/chat", p);
        assertThrows(IllegalArgumentException.class,
                () -> OutboundUrlGuard.check("http://127.0.0.1:8080/invoke", p));
    }
}
