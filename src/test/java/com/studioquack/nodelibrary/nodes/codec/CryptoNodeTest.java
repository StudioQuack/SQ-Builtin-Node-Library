package com.studioquack.nodelibrary.nodes.codec;

import org.junit.jupiter.api.Test;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Crypto node: known-answer hash/HMAC, AES-GCM and ChaCha20 round-trips,
 * wrong-key failure, RSA sign, random/uuid shape, and secret redaction.
 */
class CryptoNodeTest {

    private final CryptoNode node = new CryptoNode();

    @Test
    void hashSha256KnownAnswer() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "hash", "algorithm", "sha256"),
                CodecTestSupport.input("data", "abc")));
        assertTrue(CodecTestSupport.isOk(result), () -> CodecTestSupport.error(result));
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
                CodecTestSupport.data(result).get("result"));
    }

    @Test
    void hashBase64Encoding() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "hash", "algorithm", "sha256", "encoding", "base64"),
                CodecTestSupport.input("data", "abc")));
        assertTrue(CodecTestSupport.isOk(result), () -> CodecTestSupport.error(result));
        assertEquals("ungWv48Bz+pBQUDeXa4iI7ADYaOWF3qctBD/YfIAFa0=",
                CodecTestSupport.data(result).get("result"));
    }

    @Test
    void hmacSha256KnownAnswer() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "hmac", "algorithm", "sha256", "key", "key"),
                CodecTestSupport.input("data", "The quick brown fox jumps over the lazy dog")));
        assertTrue(CodecTestSupport.isOk(result), () -> CodecTestSupport.error(result));
        assertEquals("f7bc83f430538424b13298e6aa6fb143ef4d59a14946175997479dbc2d1a3cd8",
                CodecTestSupport.data(result).get("result"));
    }

    @Test
    void hmacRequiresKey() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "hmac"),
                CodecTestSupport.input("data", "x")));
        assertNotNull(CodecTestSupport.error(result));
    }

    @Test
    void aesGcmRoundTrip() {
        Map<String, Object> cfg = CodecTestSupport.cfg("operation", "encrypt",
                "cipher", "aes-256-gcm", "key", "correct horse battery staple",
                "encoding", "base64");
        Map<String, Object> enc = CodecTestSupport.run(node, CodecTestSupport.request(cfg,
                CodecTestSupport.input("data", "attack at dawn")));
        assertTrue(CodecTestSupport.isOk(enc), () -> CodecTestSupport.error(enc));
        String ciphertext = String.valueOf(CodecTestSupport.data(enc).get("result"));

        Map<String, Object> decCfg = CodecTestSupport.cfg("operation", "decrypt",
                "cipher", "aes-256-gcm", "key", "correct horse battery staple",
                "encoding", "base64");
        Map<String, Object> dec = CodecTestSupport.run(node, CodecTestSupport.request(decCfg,
                CodecTestSupport.input("data", ciphertext)));
        assertTrue(CodecTestSupport.isOk(dec), () -> CodecTestSupport.error(dec));
        assertEquals("attack at dawn", CodecTestSupport.data(dec).get("result"));
    }

    @Test
    void aes128GcmRoundTrip() {
        Map<String, Object> enc = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "encrypt", "cipher", "aes-128-gcm",
                        "passphrase", "pw"),
                CodecTestSupport.input("data", "payload")));
        assertTrue(CodecTestSupport.isOk(enc), () -> CodecTestSupport.error(enc));
        Map<String, Object> dec = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "cipher", "aes-128-gcm",
                        "passphrase", "pw"),
                CodecTestSupport.input("data",
                        String.valueOf(CodecTestSupport.data(enc).get("result")))));
        assertEquals("payload", CodecTestSupport.data(dec).get("result"));
    }

    @Test
    void chacha20RoundTrip() {
        Map<String, Object> enc = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "encrypt", "cipher", "chacha20-poly1305",
                        "key", "k"),
                CodecTestSupport.input("data", "secret text")));
        assertTrue(CodecTestSupport.isOk(enc), () -> CodecTestSupport.error(enc));
        Map<String, Object> dec = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "cipher", "chacha20-poly1305",
                        "key", "k"),
                CodecTestSupport.input("data",
                        String.valueOf(CodecTestSupport.data(enc).get("result")))));
        assertEquals("secret text", CodecTestSupport.data(dec).get("result"));
    }

    @Test
    void wrongKeyFails() {
        Map<String, Object> enc = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "encrypt", "key", "right"),
                CodecTestSupport.input("data", "sensitive")));
        String ciphertext = String.valueOf(CodecTestSupport.data(enc).get("result"));
        Map<String, Object> dec = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "key", "wrong"),
                CodecTestSupport.input("data", ciphertext)));
        assertNotNull(CodecTestSupport.error(dec));
    }

    @Test
    void decryptGarbageFails() {
        Map<String, Object> dec = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "key", "k"),
                CodecTestSupport.input("data", "!!!not-hex!!!")));
        assertNotNull(CodecTestSupport.error(dec));
    }

    @Test
    void signProducesVerifiableRsaSignature() throws Exception {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        KeyPair kp = kpg.generateKeyPair();
        String pem = "-----BEGIN PRIVATE KEY-----\n"
                + Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(kp.getPrivate().getEncoded())
                + "\n-----END PRIVATE KEY-----\n";
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "sign", "key", pem, "encoding", "base64"),
                CodecTestSupport.input("data", "message")));
        assertTrue(CodecTestSupport.isOk(result), () -> CodecTestSupport.error(result));
        byte[] signature = Base64.getDecoder().decode(
                String.valueOf(CodecTestSupport.data(result).get("result")));
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(kp.getPublic());
        verifier.update("message".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        assertTrue(verifier.verify(signature));
        assertEquals(PqCrypto.RSA_DEPRECATION, CodecTestSupport.data(result).get("deprecationWarning"));
    }

    @Test
    void sha256AlgorithmStillSignsRsa() throws Exception {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        KeyPair kp = kpg.generateKeyPair();
        String pem = "-----BEGIN PRIVATE KEY-----\n"
                + Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(kp.getPrivate().getEncoded())
                + "\n-----END PRIVATE KEY-----\n";
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "sign", "algorithm", "sha256", "key", pem, "encoding", "base64"),
                CodecTestSupport.input("data", "message")));
        assertTrue(CodecTestSupport.isOk(result), () -> CodecTestSupport.error(result));
        assertEquals("SHA256withRSA", CodecTestSupport.data(result).get("algorithm"));
    }

    @Test
    void randomHonoursLengthAndEncoding() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "random", "encoding", "hex"),
                CodecTestSupport.input("length", "16")));
        assertTrue(CodecTestSupport.isOk(result), () -> CodecTestSupport.error(result));
        assertEquals(32, String.valueOf(CodecTestSupport.data(result).get("result")).length());
    }

    @Test
    void randomRejectsAbsurdLength() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "random"),
                CodecTestSupport.input("length", "99999999")));
        assertNotNull(CodecTestSupport.error(result));
    }

    @Test
    void uuidShape() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "uuid"), CodecTestSupport.input()));
        assertTrue(CodecTestSupport.isOk(result), () -> CodecTestSupport.error(result));
        String uuid = String.valueOf(CodecTestSupport.data(result).get("result"));
        assertTrue(uuid.matches("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}"));
    }

    @Test
    void twoRandomCallsDiffer() {
        Map<String, Object> a = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "random"), CodecTestSupport.input()));
        Map<String, Object> b = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "random"), CodecTestSupport.input()));
        assertNotEquals(CodecTestSupport.data(a).get("result"), CodecTestSupport.data(b).get("result"));
    }

    @Test
    void unknownOperationFails() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "warp"), CodecTestSupport.input()));
        assertNotNull(CodecTestSupport.error(result));
    }

    @Test
    void keyNeverAppearsInError() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "key", "supersecretkeyvalue"),
                CodecTestSupport.input("data", "zzzz")));
        String error = CodecTestSupport.error(result);
        assertNotNull(error);
        assertTrue(!error.contains("supersecretkeyvalue"));
    }

    @Test
    void hkdfRoundTripAndLegacyCiphertextStillDecrypts() {
        Map<String, Object> legacy = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "encrypt", "key", "legacy-secret", "encoding", "base64"),
                CodecTestSupport.input("data", "old ciphertext")));
        assertTrue(CodecTestSupport.isOk(legacy), () -> CodecTestSupport.error(legacy));
        assertEquals("legacy-sha256", CodecTestSupport.data(legacy).get("kdf"));
        String legacyCt = String.valueOf(CodecTestSupport.data(legacy).get("result"));
        Map<String, Object> legacyDec = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "kdf", "legacy-sha256",
                        "key", "legacy-secret", "encoding", "base64"),
                CodecTestSupport.input("data", legacyCt)));
        assertEquals("old ciphertext", CodecTestSupport.data(legacyDec).get("result"));
        Map<String, Object> wrongKdf = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "kdf", "hkdf-sha384",
                        "key", "legacy-secret", "encoding", "base64"),
                CodecTestSupport.input("data", legacyCt)));
        assertNotNull(CodecTestSupport.error(wrongKdf));

        Map<String, Object> enc = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "encrypt", "kdf", "hkdf-sha384",
                        "key", "hkdf-secret", "encoding", "base64"),
                CodecTestSupport.input("data", "new ciphertext")));
        assertTrue(CodecTestSupport.isOk(enc), () -> CodecTestSupport.error(enc));
        assertEquals("hkdf-sha384", CodecTestSupport.data(enc).get("kdf"));
        Map<String, Object> dec = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "decrypt", "kdf", "hkdf-sha384",
                        "key", "hkdf-secret", "encoding", "base64"),
                CodecTestSupport.input("data", String.valueOf(CodecTestSupport.data(enc).get("result")))));
        assertEquals("new ciphertext", CodecTestSupport.data(dec).get("result"));
    }

    @Test
    void mlKemRoundTripAndMlDsaVerify() {
        for (String kem : new String[]{"ML-KEM-768", "ML-KEM-1024"}) {
            String[] pem = keygen(kem);
            Map<String, Object> enc = CodecTestSupport.run(node, CodecTestSupport.request(
                    CodecTestSupport.cfg("operation", "kem_encapsulate", "algorithm", kem,
                            "key", pem[1], "encoding", "base64"),
                    CodecTestSupport.input()));
            assertTrue(CodecTestSupport.isOk(enc), () -> kem + " " + CodecTestSupport.error(enc));
            Map<String, Object> dec = CodecTestSupport.run(node, CodecTestSupport.request(
                    CodecTestSupport.cfg("operation", "kem_decapsulate", "algorithm", kem,
                            "key", pem[0], "encoding", "base64"),
                    CodecTestSupport.input("data",
                            String.valueOf(CodecTestSupport.data(enc).get("encapsulation")))));
            assertTrue(CodecTestSupport.isOk(dec), () -> kem + " " + CodecTestSupport.error(dec));
            assertEquals(CodecTestSupport.data(enc).get("shared_secret"),
                    CodecTestSupport.data(dec).get("shared_secret"));
        }
        for (String alg : new String[]{"ML-DSA-65", "ML-DSA-87", "SLH-DSA-SHA2-192s"}) {
            String[] pem = keygen(alg);
            Map<String, Object> signed = CodecTestSupport.run(node, CodecTestSupport.request(
                    CodecTestSupport.cfg("operation", "sign", "algorithm", alg, "key", pem[0],
                            "encoding", "base64"),
                    CodecTestSupport.input("data", "message")));
            assertTrue(CodecTestSupport.isOk(signed), () -> alg + " " + CodecTestSupport.error(signed));
            Map<String, Object> verified = CodecTestSupport.run(node, CodecTestSupport.request(
                    CodecTestSupport.cfg("operation", "verify", "algorithm", alg, "key", pem[1],
                            "encoding", "base64"),
                    CodecTestSupport.input("data", "message", "signature",
                            String.valueOf(CodecTestSupport.data(signed).get("result")))));
            assertTrue(CodecTestSupport.isOk(verified), () -> alg + " " + CodecTestSupport.error(verified));
            Map<String, Object> bad = CodecTestSupport.run(node, CodecTestSupport.request(
                    CodecTestSupport.cfg("operation", "verify", "algorithm", alg, "key", pem[1],
                            "encoding", "base64"),
                    CodecTestSupport.input("data", "message-tampered", "signature",
                            String.valueOf(CodecTestSupport.data(signed).get("result")))));
            assertNotNull(CodecTestSupport.error(bad), alg);
        }
    }

    @Test
    void wegmanCarterTamperFails() {
        Map<String, Object> signed = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "wc_mac_sign", "key", "mac-key", "encoding", "hex"),
                CodecTestSupport.input("data", "payload")));
        assertTrue(CodecTestSupport.isOk(signed), () -> CodecTestSupport.error(signed));
        String mac = String.valueOf(CodecTestSupport.data(signed).get("result"));
        Map<String, Object> ok = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "wc_mac_verify", "key", "mac-key", "encoding", "hex"),
                CodecTestSupport.input("data", "payload", "signature", mac)));
        assertTrue(CodecTestSupport.isOk(ok), () -> CodecTestSupport.error(ok));

        byte[] raw = java.util.HexFormat.of().parseHex(mac);
        raw[raw.length - 1] ^= 0x01;
        String flipped = java.util.HexFormat.of().formatHex(raw);
        Map<String, Object> tampered = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "wc_mac_verify", "key", "mac-key", "encoding", "hex"),
                CodecTestSupport.input("data", "payload", "signature", flipped)));
        String error = CodecTestSupport.error(tampered);
        assertNotNull(error);
        assertTrue(!error.contains("mac-key"), error);

        byte[] hashKey = new byte[16];
        hashKey[0] = 0x66;
        byte[] identity = new byte[16];
        identity[0] = (byte) 0x80;
        assertTrue(java.util.Arrays.equals(hashKey, PqCrypto.gf128Mul(identity, hashKey)));
    }

    @Test
    void privateKeyIsRedactedWhenKeygenMaterialIsRejected() {
        Map<String, Object> result = CodecTestSupport.run(node, CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "sign", "algorithm", "ML-DSA-65",
                        "key", "SUPERSECRETPEMVALUE"),
                CodecTestSupport.input("data", "message")));
        String error = CodecTestSupport.error(result);
        assertNotNull(error);
        assertTrue(!error.contains("SUPERSECRETPEMVALUE"), error);
    }

    private static String[] keygen(String algorithm) {
        Map<String, Object> generated = CodecTestSupport.run(new CryptoNode(), CodecTestSupport.request(
                CodecTestSupport.cfg("operation", "keygen", "algorithm", algorithm),
                CodecTestSupport.input()));
        assertTrue(CodecTestSupport.isOk(generated), () -> algorithm + " " + CodecTestSupport.error(generated));
        return new String[]{
                String.valueOf(CodecTestSupport.data(generated).get("private_key")),
                String.valueOf(CodecTestSupport.data(generated).get("public_key"))
        };
    }
}
