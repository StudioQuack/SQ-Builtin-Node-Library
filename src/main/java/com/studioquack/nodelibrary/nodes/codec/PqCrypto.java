package com.studioquack.nodelibrary.nodes.codec;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.KEM;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;

/**
 * Post-quantum and Wegman–Carter helpers for the crypto and JWT nodes.
 *
 * <p>ML-DSA and ML-KEM use the JDK provider. SLH-DSA uses a Bouncy Castle
 * provider instance that is not inserted into the JVM provider list. RSA
 * remains available so existing workflows keep verifying.
 */
final class PqCrypto {

    static final String RSA_DEPRECATION =
            "SHA256withRSA relies on RSA and is not post-quantum safe; migrate to ML-DSA-65.";

    static final String RS256_DEPRECATION =
            "RS256 relies on RSA and is not post-quantum safe; migrate to ML-DSA-65 or HS384.";

    static final int MAX_INPUT_BYTES = 1_048_576;

    private static final int WC_NONCE_BYTES = 16;
    private static final int WC_TAG_BYTES = 16;
    private static final SecureRandom RANDOM = new SecureRandom();

    /** Scoped provider. Never passed to {@code Security.addProvider}. */
    private static final Provider BC = new BouncyCastleProvider();

    private PqCrypto() {
    }

    static String canonicalJwtAlg(String raw) {
        if (raw == null || raw.isBlank()) {
            return "HS256";
        }
        return switch (raw.trim().toUpperCase(Locale.ROOT)) {
            case "HS256" -> "HS256";
            case "HS384" -> "HS384";
            case "HS512" -> "HS512";
            case "RS256" -> "RS256";
            case "ES256" -> "ES256";
            case "NONE" -> "none";
            case "ML-DSA-65" -> "ML-DSA-65";
            case "ML-DSA-87" -> "ML-DSA-87";
            case "SLH-DSA-SHA2-192S" -> "SLH-DSA-SHA2-192s";
            default -> raw.trim();
        };
    }

    static boolean isAsymmetricJwt(String alg) {
        return "RS256".equals(alg) || isPqSignature(alg);
    }

    static boolean isPqSignature(String alg) {
        return "ML-DSA-65".equals(alg) || "ML-DSA-87".equals(alg) || "SLH-DSA-SHA2-192s".equals(alg);
    }

    /**
     * Sign/verify algorithm. {@code sha256} stays {@code SHA256withRSA} so a node
     * whose algorithm default is the hash name still produces the historical signature.
     */
    static String canonicalSignAlg(String raw) {
        if (raw == null || raw.isBlank()) {
            return "SHA256withRSA";
        }
        return switch (raw.trim().toUpperCase(Locale.ROOT)) {
            case "SHA256", "SHA-256", "SHA256WITHRSA", "RS256", "RSA" -> "SHA256withRSA";
            case "ML-DSA-65" -> "ML-DSA-65";
            case "ML-DSA-87" -> "ML-DSA-87";
            case "SLH-DSA-SHA2-192S" -> "SLH-DSA-SHA2-192s";
            default -> null;
        };
    }

    static String canonicalKeygenAlg(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        return switch (raw.trim().toUpperCase(Locale.ROOT)) {
            case "ML-KEM-768" -> "ML-KEM-768";
            case "ML-KEM-1024" -> "ML-KEM-1024";
            case "ML-DSA-65" -> "ML-DSA-65";
            case "ML-DSA-87" -> "ML-DSA-87";
            case "SLH-DSA-SHA2-192S" -> "SLH-DSA-SHA2-192s";
            default -> null;
        };
    }

    static String canonicalKemAlg(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        return switch (raw.trim().toUpperCase(Locale.ROOT)) {
            case "ML-KEM-768" -> "ML-KEM-768";
            case "ML-KEM-1024" -> "ML-KEM-1024";
            default -> null;
        };
    }

    static KeyPair generate(String algorithm) throws GeneralSecurityException {
        KeyPairGenerator generator = generator(algorithm);
        return generator.generateKeyPair();
    }

    static String pemPrivate(PrivateKey key) {
        return pem("PRIVATE KEY", key.getEncoded());
    }

    static String pemPublic(PublicKey key) {
        return pem("PUBLIC KEY", key.getEncoded());
    }

    static PrivateKey privateKey(String algorithm, String pem) throws GeneralSecurityException {
        byte[] der = pemDer(pem);
        if (der == null) {
            throw new IllegalArgumentException("invalid private_key");
        }
        String jca = keyFactoryName(algorithm);
        Provider provider = providerFor(algorithm);
        KeyFactory factory = provider == null
                ? KeyFactory.getInstance(jca)
                : KeyFactory.getInstance(jca, provider);
        return factory.generatePrivate(new PKCS8EncodedKeySpec(der));
    }

    static PublicKey publicKey(String algorithm, String pem) throws GeneralSecurityException {
        byte[] der = pemDer(pem);
        if (der == null) {
            throw new IllegalArgumentException("invalid public_key");
        }
        String jca = keyFactoryName(algorithm);
        Provider provider = providerFor(algorithm);
        KeyFactory factory = provider == null
                ? KeyFactory.getInstance(jca)
                : KeyFactory.getInstance(jca, provider);
        return factory.generatePublic(new X509EncodedKeySpec(der));
    }

    static byte[] sign(String algorithm, PrivateKey key, byte[] message) throws GeneralSecurityException {
        requireBounded(message);
        Signature signature = signature(algorithm);
        signature.initSign(key);
        signature.update(message);
        return signature.sign();
    }

    static boolean verify(String algorithm, PublicKey key, byte[] message, byte[] presented)
            throws GeneralSecurityException {
        requireBounded(message);
        if (presented == null || presented.length == 0 || presented.length > MAX_INPUT_BYTES) {
            return false;
        }
        Signature signature = signature(algorithm);
        signature.initVerify(key);
        signature.update(message);
        return signature.verify(presented);
    }

    static KemParts encapsulate(String algorithm, PublicKey publicKey) throws GeneralSecurityException {
        KEM kem = kem(algorithm);
        KEM.Encapsulated encapsulated = kem.newEncapsulator(publicKey).encapsulate();
        byte[] secret = encapsulated.key().getEncoded();
        byte[] ciphertext = encapsulated.encapsulation();
        if (secret == null || ciphertext == null) {
            throw new IllegalArgumentException("encapsulation failed");
        }
        return new KemParts(secret, ciphertext);
    }

    static byte[] decapsulate(String algorithm, PrivateKey privateKey, byte[] ciphertext)
            throws GeneralSecurityException {
        if (ciphertext == null || ciphertext.length == 0 || ciphertext.length > 65_536) {
            throw new IllegalArgumentException("invalid encapsulation");
        }
        KEM kem = kem(algorithm);
        return kem.newDecapsulator(privateKey).decapsulate(ciphertext).getEncoded();
    }

    /** RFC 5869 HKDF with HMAC-SHA-384. */
    static byte[] hkdfSha384(byte[] ikm, byte[] salt, byte[] info, int length) throws GeneralSecurityException {
        if (length <= 0 || length > 32) {
            throw new IllegalArgumentException("invalid hkdf length");
        }
        byte[] saltBytes = (salt == null || salt.length == 0) ? new byte[48] : salt;
        Mac mac = Mac.getInstance("HmacSHA384");
        mac.init(new SecretKeySpec(saltBytes, "HmacSHA384"));
        byte[] prk = mac.doFinal(ikm == null ? new byte[0] : ikm);
        mac.init(new SecretKeySpec(prk, "HmacSHA384"));
        byte[] previous = new byte[0];
        byte[] okm = new byte[length];
        int filled = 0;
        int counter = 1;
        while (filled < length) {
            mac.update(previous);
            if (info != null) {
                mac.update(info);
            }
            mac.update((byte) counter);
            previous = mac.doFinal();
            int take = Math.min(previous.length, length - filled);
            System.arraycopy(previous, 0, okm, filled, take);
            filled += take;
            counter++;
        }
        Arrays.fill(prk, (byte) 0);
        return okm;
    }

    /**
     * Wegman–Carter tag: GHASH over GF(2^128) under an HKDF-derived hash key,
     * XOR a single-use pad from HMAC-SHA-384 of a random nonce.
     * Returns {@code nonce || tag} (32 bytes).
     */
    static byte[] wcSign(byte[] secret, byte[] message) throws GeneralSecurityException {
        requireBounded(message);
        byte[] nonce = new byte[WC_NONCE_BYTES];
        RANDOM.nextBytes(nonce);
        byte[] tag = wcTag(secret, nonce, message);
        byte[] out = new byte[WC_NONCE_BYTES + WC_TAG_BYTES];
        System.arraycopy(nonce, 0, out, 0, WC_NONCE_BYTES);
        System.arraycopy(tag, 0, out, WC_NONCE_BYTES, WC_TAG_BYTES);
        return out;
    }

    static boolean wcVerify(byte[] secret, byte[] message, byte[] token) throws GeneralSecurityException {
        requireBounded(message);
        if (token == null || token.length != WC_NONCE_BYTES + WC_TAG_BYTES) {
            return false;
        }
        byte[] nonce = Arrays.copyOf(token, WC_NONCE_BYTES);
        byte[] presented = Arrays.copyOfRange(token, WC_NONCE_BYTES, token.length);
        byte[] expected = wcTag(secret, nonce, message);
        return java.security.MessageDigest.isEqual(expected, presented);
    }

    /** NIST SP 800-38D multiplication. Visible to tests for the identity element. */
    static byte[] gf128Mul(byte[] x, byte[] y) {
        byte[] z = new byte[16];
        byte[] v = Arrays.copyOf(y, 16);
        for (int i = 0; i < 128; i++) {
            int bit = (x[i >>> 3] >>> (7 - (i & 7))) & 1;
            int mask = -bit;
            for (int j = 0; j < 16; j++) {
                z[j] ^= (byte) (v[j] & mask);
            }
            int lsb = v[15] & 1;
            int carry = 0;
            for (int j = 0; j < 16; j++) {
                int b = v[j] & 0xff;
                v[j] = (byte) ((b >>> 1) | carry);
                carry = (b & 1) << 7;
            }
            v[0] ^= (byte) (0xe1 & -lsb);
        }
        return z;
    }

    private static byte[] wcTag(byte[] secret, byte[] nonce, byte[] message) throws GeneralSecurityException {
        byte[] hashKey = hkdfSha384(secret, "wc-hash-v1".getBytes(StandardCharsets.US_ASCII),
                "ghash".getBytes(StandardCharsets.US_ASCII), 16);
        if (allZero(hashKey)) {
            throw new IllegalArgumentException("wegman-carter key derivation failed");
        }
        byte[] prfKey = hkdfSha384(secret, "wc-prf-v1".getBytes(StandardCharsets.US_ASCII),
                "pad".getBytes(StandardCharsets.US_ASCII), 32);
        Mac mac = Mac.getInstance("HmacSHA384");
        mac.init(new SecretKeySpec(prfKey, "HmacSHA384"));
        byte[] pad = Arrays.copyOf(mac.doFinal(nonce), WC_TAG_BYTES);
        byte[] hashed = ghash(hashKey, message == null ? new byte[0] : message);
        byte[] tag = new byte[WC_TAG_BYTES];
        for (int i = 0; i < WC_TAG_BYTES; i++) {
            tag[i] = (byte) (hashed[i] ^ pad[i]);
        }
        Arrays.fill(hashKey, (byte) 0);
        Arrays.fill(prfKey, (byte) 0);
        Arrays.fill(pad, (byte) 0);
        return tag;
    }

    /** GHASH(H, message || bit-length), NIST SP 800-38D. */
    private static byte[] ghash(byte[] h, byte[] data) {
        byte[] y = new byte[16];
        byte[] block = new byte[16];
        int offset = 0;
        while (offset < data.length) {
            Arrays.fill(block, (byte) 0);
            int take = Math.min(16, data.length - offset);
            System.arraycopy(data, offset, block, 0, take);
            xorBlock(y, block);
            y = gf128Mul(y, h);
            offset += take;
        }
        byte[] length = new byte[16];
        long bits = (long) data.length * 8L;
        for (int i = 0; i < 8; i++) {
            length[15 - i] = (byte) (bits >>> (8 * i));
        }
        xorBlock(y, length);
        return gf128Mul(y, h);
    }

    private static void xorBlock(byte[] into, byte[] block) {
        for (int i = 0; i < 16; i++) {
            into[i] ^= block[i];
        }
    }

    private static boolean allZero(byte[] value) {
        byte folded = 0;
        for (byte b : value) {
            folded |= b;
        }
        return folded == 0;
    }

    private static void requireBounded(byte[] message) {
        if (message != null && message.length > MAX_INPUT_BYTES) {
            throw new IllegalArgumentException("data exceeds " + MAX_INPUT_BYTES + " bytes");
        }
    }

    private static KeyPairGenerator generator(String algorithm) throws GeneralSecurityException {
        Provider provider = providerFor(algorithm);
        return provider == null
                ? KeyPairGenerator.getInstance(algorithm)
                : KeyPairGenerator.getInstance(algorithm, provider);
    }

    private static Signature signature(String algorithm) throws GeneralSecurityException {
        String jca = "SHA256withRSA".equals(algorithm) ? "SHA256withRSA" : algorithm;
        Provider provider = providerFor(algorithm);
        return provider == null ? Signature.getInstance(jca) : Signature.getInstance(jca, provider);
    }

    private static KEM kem(String algorithm) throws GeneralSecurityException {
        try {
            return KEM.getInstance(algorithm);
        } catch (GeneralSecurityException first) {
            return KEM.getInstance(algorithm, BC);
        }
    }

    /** SLH-DSA is not in the JDK; ML-DSA and ML-KEM are. */
    private static Provider providerFor(String algorithm) {
        if (algorithm != null && algorithm.startsWith("SLH-DSA")) {
            return BC;
        }
        return null;
    }

    private static String keyFactoryName(String algorithm) {
        if ("SHA256withRSA".equals(algorithm) || "RS256".equals(algorithm)) {
            return "RSA";
        }
        return algorithm;
    }

    private static byte[] pemDer(String pem) {
        if (pem == null || pem.isBlank()) {
            return null;
        }
        String body = pem.replace("\\n", "\n")
                .replaceAll("-----BEGIN [^-]+-----", "")
                .replaceAll("-----END [^-]+-----", "")
                .replaceAll("\\s+", "");
        try {
            return Base64.getDecoder().decode(body);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static String pem(String type, byte[] der) {
        String body = Base64.getMimeEncoder(64, "\n".getBytes(StandardCharsets.UTF_8)).encodeToString(der);
        return "-----BEGIN " + type + "-----\n" + body + "\n-----END " + type + "-----\n";
    }

    record KemParts(byte[] sharedSecret, byte[] encapsulation) {
    }
}
