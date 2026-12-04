package com.studioquack.nodelibrary.nodes.codec;

import com.studioquack.nodelibrary.core.NodeHandler;
import com.studioquack.nodelibrary.core.DataSupport;
import com.studioquack.nodelibrary.nodes.files.FilesSupport;
import studioquack.StudioQuackHelper;

import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * In-process cryptography: {@code hash | hmac | sign | verify | encrypt |
 * decrypt | random | uuid | keygen | kem_encapsulate | kem_decapsulate |
 * wc_mac_sign | wc_mac_verify}.
 *
 * <p>Keys arrive via the {@code key} / {@code passphrase} password configs, are
 * collected into a redaction list, and never appear in errors or logs. The
 * default KDF remains {@code SHA-256(secret)} truncated to the cipher key size
 * ({@code kdf=legacy-sha256}). {@code kdf=hkdf-sha384} prepends a random 16-byte
 * salt to the 12-byte IV. GCM ciphertext layout is otherwise unchanged.
 */
public final class CryptoNode implements NodeHandler {

    public static final String DEFAULT_ID = "5b97e104-1029-407d-a20b-a6a14dfee66d";

    private static final int GCM_IV_BYTES = 12;
    private static final int GCM_TAG_BITS = 128;
    private static final int HKDF_SALT_BYTES = 16;
    private static final int MAX_RANDOM_BYTES = 65_536;

    private static final String OPERATIONS =
            "[hash, hmac, sign, verify, encrypt, decrypt, random, uuid, keygen,"
                    + " kem_encapsulate, kem_decapsulate, wc_mac_sign, wc_mac_verify]";

    private static final SecureRandom RANDOM = new SecureRandom();

    private final String templateId;

    public CryptoNode() {
        this(DEFAULT_ID);
    }

    public CryptoNode(String templateId) {
        this.templateId = (templateId == null || templateId.isBlank()) ? DEFAULT_ID : templateId;
    }

    @Override
    public String templateId() {
        return templateId;
    }

    @Override
    public Map<String, Object> handle(Map<String, Object> request, StudioQuackHelper helper) {
        if (request == null) {
            return CodecSupport.error("request body must be a JSON object");
        }
        Map<String, Object> cfg = DataSupport.readConfig(request);
        Map<String, Object> in = DataSupport.readInput(request, helper);
        List<String> secrets = new ArrayList<>();
        try {
            String op = CodecSupport.op(cfg, in);
            if (op == null) {
                return CodecSupport.error("operation is required. Accepted: " + OPERATIONS);
            }
            String key = DataSupport.cfgStr(cfg, "key", null);
            String passphrase = DataSupport.cfgStr(cfg, "passphrase", null);
            if (key != null) {
                secrets.add(key);
            }
            if (passphrase != null) {
                secrets.add(passphrase);
            }
            String secret = key != null ? key : passphrase;

            return switch (op) {
                case "hash" -> hash(cfg, in);
                case "hmac" -> hmac(cfg, in, secret, secrets);
                case "sign" -> sign(cfg, in, secret, secrets);
                case "verify" -> verify(cfg, in, secret, secrets);
                case "encrypt" -> crypt(cfg, in, secret, true, secrets);
                case "decrypt" -> crypt(cfg, in, secret, false, secrets);
                case "random" -> random(cfg, in);
                case "uuid" -> uuid();
                case "keygen" -> keygen(cfg, secrets);
                case "kem_encapsulate" -> kemEncapsulate(cfg, in, secret, secrets);
                case "kem_decapsulate" -> kemDecapsulate(cfg, in, secret, secrets);
                case "wc_mac_sign" -> wcMac(cfg, in, secret, true, secrets);
                case "wc_mac_verify" -> wcMac(cfg, in, secret, false, secrets);
                default -> CodecSupport.error("Unknown operation: " + op + ". Accepted: " + OPERATIONS);
            };
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("Error: " + e.getClass().getSimpleName(), secrets);
        }
    }

    // --- hash -----------------------------------------------------------------

    private static Map<String, Object> hash(Map<String, Object> cfg, Map<String, Object> in) {
        String data = DataSupport.inStr(in, "data", null);
        if (data == null) {
            return CodecSupport.error("data is required for operation hash");
        }
        String algorithm = CodecSupport.lower(DataSupport.cfgStr(cfg, "algorithm", "sha256"), "sha256");
        String jca = digestName(algorithm);
        if (jca == null) {
            return CodecSupport.error("Unknown algorithm: " + algorithm
                    + ". Accepted: sha256 | sha384 | sha512 (sha1/md5 checksum-compat only)");
        }
        String encoding = encoding(cfg);
        try {
            byte[] digest = MessageDigest.getInstance(jca).digest(data.getBytes(StandardCharsets.UTF_8));
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "hash");
            out.put("algorithm", algorithm);
            out.put("encoding", encoding);
            out.put("result", CodecSupport.encode(digest, encoding));
            return CodecSupport.ok(out);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("hash failed: " + e.getClass().getSimpleName());
        }
    }

    // --- hmac -----------------------------------------------------------------

    private static Map<String, Object> hmac(Map<String, Object> cfg, Map<String, Object> in,
                                            String secret, List<String> secrets) {
        String data = DataSupport.inStr(in, "data", null);
        if (data == null) {
            return CodecSupport.error("data is required for operation hmac");
        }
        if (secret == null) {
            return CodecSupport.error("key (or passphrase) is required for operation hmac");
        }
        String algorithm = CodecSupport.lower(DataSupport.cfgStr(cfg, "algorithm", "sha256"), "sha256");
        String jca = hmacName(algorithm);
        if (jca == null) {
            return CodecSupport.error("Unknown algorithm: " + algorithm
                    + ". Accepted: sha256 | sha384 | sha512 (sha1/md5 checksum-compat only)");
        }
        String encoding = encoding(cfg);
        try {
            Mac mac = Mac.getInstance(jca);
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), jca));
            byte[] tag = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "hmac");
            out.put("algorithm", algorithm);
            out.put("encoding", encoding);
            out.put("result", CodecSupport.encode(tag, encoding));
            return CodecSupport.ok(out);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("hmac failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    // --- sign (RSA) -------------------------------------------------------------

    private static Map<String, Object> sign(Map<String, Object> cfg, Map<String, Object> in,
                                            String secret, List<String> secrets) {
        String data = DataSupport.inStr(in, "data", null);
        if (data == null) {
            return CodecSupport.error("data is required for operation sign");
        }
        if (secret == null) {
            return CodecSupport.error("key holding a PKCS8 PEM private key is required for operation sign");
        }
        String encoding = encoding(cfg);
        String algorithm = PqCrypto.canonicalSignAlg(DataSupport.cfgStr(cfg, "algorithm", null));
        if (algorithm == null) {
            return CodecSupport.error("Unknown algorithm: " + DataSupport.cfgStr(cfg, "algorithm", "")
                    + ". Accepted: SHA256withRSA | ML-DSA-65 | ML-DSA-87 | SLH-DSA-SHA2-192s");
        }
        byte[] message = data.getBytes(StandardCharsets.UTF_8);
        if (message.length > PqCrypto.MAX_INPUT_BYTES) {
            return CodecSupport.error("data exceeds " + PqCrypto.MAX_INPUT_BYTES + " bytes");
        }
        try {
            byte[] signed;
            if ("SHA256withRSA".equals(algorithm)) {
                // Historical default. Key PEM may be passphrase-encrypted.
                PrivateKey pk = FilesSupport.loadPkcs8(secret,
                        DataSupport.cfgStr(cfg, "passphrase", null));
                Signature sig = Signature.getInstance("SHA256withRSA");
                sig.initSign(pk);
                sig.update(message);
                signed = sig.sign();
            } else {
                signed = PqCrypto.sign(algorithm, PqCrypto.privateKey(algorithm, secret), message);
            }
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "sign");
            out.put("algorithm", algorithm);
            out.put("encoding", encoding);
            out.put("result", CodecSupport.encode(signed, encoding));
            if ("SHA256withRSA".equals(algorithm)) {
                out.put("deprecationWarning", PqCrypto.RSA_DEPRECATION);
            }
            return CodecSupport.ok(out);
        } catch (FilesSupport.Fail e) {
            return CodecSupport.error(e.getMessage(), secrets);
        } catch (IllegalArgumentException e) {
            return CodecSupport.error(safeMessage(e), secrets);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("sign failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    private static Map<String, Object> verify(Map<String, Object> cfg, Map<String, Object> in,
                                              String secret, List<String> secrets) {
        String data = DataSupport.inStr(in, "data", null);
        String signatureText = DataSupport.inStr(in, "signature", null);
        if (data == null) {
            return CodecSupport.error("data is required for operation verify");
        }
        if (signatureText == null) {
            return CodecSupport.error("signature is required for operation verify");
        }
        if (secret == null) {
            return CodecSupport.error("key holding an X509 PEM public key is required for operation verify");
        }
        String algorithm = PqCrypto.canonicalSignAlg(DataSupport.cfgStr(cfg, "algorithm", null));
        if (algorithm == null) {
            return CodecSupport.error("Unknown algorithm: " + DataSupport.cfgStr(cfg, "algorithm", "")
                    + ". Accepted: SHA256withRSA | ML-DSA-65 | ML-DSA-87 | SLH-DSA-SHA2-192s");
        }
        String encoding = encoding(cfg);
        byte[] message = data.getBytes(StandardCharsets.UTF_8);
        byte[] presented = CodecSupport.decode(signatureText, encoding);
        if (presented == null) {
            return CodecSupport.error("signature is not valid " + encoding + " for operation verify");
        }
        try {
            boolean ok = PqCrypto.verify(algorithm, PqCrypto.publicKey(algorithm, secret), message, presented);
            if (!ok) {
                return CodecSupport.error("verify failed: signature mismatch", secrets);
            }
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "verify");
            out.put("algorithm", algorithm);
            out.put("valid", true);
            if ("SHA256withRSA".equals(algorithm)) {
                out.put("deprecationWarning", PqCrypto.RSA_DEPRECATION);
            }
            return CodecSupport.ok(out);
        } catch (IllegalArgumentException e) {
            return CodecSupport.error(safeMessage(e), secrets);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("verify failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    // --- encrypt / decrypt ------------------------------------------------------

    private static Map<String, Object> crypt(Map<String, Object> cfg, Map<String, Object> in,
                                             String secret, boolean encrypt, List<String> secrets) {
        String op = encrypt ? "encrypt" : "decrypt";
        String data = DataSupport.inStr(in, "data", null);
        if (data == null) {
            return CodecSupport.error("data is required for operation " + op);
        }
        if (secret == null) {
            return CodecSupport.error("key (or passphrase) is required for operation " + op);
        }
        String cipherName = CodecSupport.lower(DataSupport.cfgStr(cfg, "cipher", "aes-256-gcm"), "aes-256-gcm");
        String encoding = encoding(cfg);
        String kdf = kdfName(DataSupport.cfgStr(cfg, "kdf", "legacy-sha256"));
        if (kdf == null) {
            return CodecSupport.error("Unknown kdf: " + DataSupport.cfgStr(cfg, "kdf", "")
                    + ". Accepted: legacy-sha256 | hkdf-sha384");
        }
        boolean hkdf = "hkdf-sha384".equals(kdf);
        try {
            CipherSpec spec = cipherSpec(cipherName);
            if (spec == null) {
                return CodecSupport.error("Unknown cipher: " + cipherName
                        + ". Accepted: aes-256-gcm | aes-128-gcm | chacha20-poly1305");
            }
            Cipher cipher = Cipher.getInstance(spec.jca);
            byte[] ikm = secret.getBytes(StandardCharsets.UTF_8);
            if (encrypt) {
                byte[] salt = null;
                byte[] keyBytes;
                if (hkdf) {
                    salt = new byte[HKDF_SALT_BYTES];
                    RANDOM.nextBytes(salt);
                    keyBytes = PqCrypto.hkdfSha384(ikm, salt, kdfInfo(cipherName), spec.keyBytes);
                } else {
                    keyBytes = legacyKey(ikm, spec.keyBytes);
                }
                byte[] iv = new byte[GCM_IV_BYTES];
                RANDOM.nextBytes(iv);
                // SunJCE ChaCha20-Poly1305 takes IvParameterSpec (12-byte nonce), not
                // ChaCha20ParameterSpec — that one is for the raw ChaCha20 stream cipher.
                cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(keyBytes, spec.keyAlgo),
                        spec.gcm ? new GCMParameterSpec(GCM_TAG_BITS, iv)
                                : new javax.crypto.spec.IvParameterSpec(iv));
                byte[] ct = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
                int prefix = (salt == null ? 0 : salt.length) + iv.length;
                byte[] packed = new byte[prefix + ct.length];
                int cursor = 0;
                if (salt != null) {
                    System.arraycopy(salt, 0, packed, 0, salt.length);
                    cursor = salt.length;
                }
                System.arraycopy(iv, 0, packed, cursor, iv.length);
                System.arraycopy(ct, 0, packed, cursor + iv.length, ct.length);
                Map<String, Object> out = CodecSupport.data();
                out.put("operation", "encrypt");
                out.put("cipher", cipherName);
                out.put("kdf", kdf);
                out.put("encoding", encoding);
                out.put("result", CodecSupport.encode(packed, encoding));
                return CodecSupport.ok(out);
            }
            byte[] packed = CodecSupport.decode(data, encoding);
            int saltLen = hkdf ? HKDF_SALT_BYTES : 0;
            if (packed == null || packed.length <= saltLen + GCM_IV_BYTES) {
                return CodecSupport.error("data is not valid " + encoding + " ciphertext for operation decrypt");
            }
            byte[] salt = saltLen == 0 ? null : Arrays.copyOf(packed, saltLen);
            byte[] iv = Arrays.copyOfRange(packed, saltLen, saltLen + GCM_IV_BYTES);
            byte[] ct = Arrays.copyOfRange(packed, saltLen + GCM_IV_BYTES, packed.length);
            byte[] keyBytes = hkdf
                    ? PqCrypto.hkdfSha384(ikm, salt, kdfInfo(cipherName), spec.keyBytes)
                    : legacyKey(ikm, spec.keyBytes);
            cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(keyBytes, spec.keyAlgo),
                    spec.gcm ? new GCMParameterSpec(GCM_TAG_BITS, iv)
                            : new javax.crypto.spec.IvParameterSpec(iv));
            byte[] plain = cipher.doFinal(ct);
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "decrypt");
            out.put("cipher", cipherName);
            out.put("kdf", kdf);
            out.put("encoding", "utf8");
            out.put("result", new String(plain, StandardCharsets.UTF_8));
            return CodecSupport.ok(out);
        } catch (javax.crypto.AEADBadTagException e) {
            // Wrong key or tampered ciphertext — never say which.
            return CodecSupport.error("decrypt failed: authentication tag mismatch", secrets);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error(op + " failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    // --- random / uuid ------------------------------------------------------------

    private static Map<String, Object> random(Map<String, Object> cfg, Map<String, Object> in) {
        int length = DataSupport.inInt(in, "length", 32);
        if (length <= 0 || length > MAX_RANDOM_BYTES) {
            return CodecSupport.error("length must be between 1 and " + MAX_RANDOM_BYTES + " bytes");
        }
        String encoding = encoding(cfg);
        byte[] bytes = new byte[length];
        RANDOM.nextBytes(bytes);
        Map<String, Object> out = CodecSupport.data();
        out.put("operation", "random");
        out.put("encoding", encoding);
        out.put("length", length);
        out.put("result", CodecSupport.encode(bytes, encoding));
        return CodecSupport.ok(out);
    }

    private static Map<String, Object> keygen(Map<String, Object> cfg, List<String> secrets) {
        String algorithm = PqCrypto.canonicalKeygenAlg(DataSupport.cfgStr(cfg, "algorithm", null));
        if (algorithm == null) {
            return CodecSupport.error("Unknown algorithm: " + DataSupport.cfgStr(cfg, "algorithm", "")
                    + ". Accepted: ML-KEM-768 | ML-KEM-1024 | ML-DSA-65 | ML-DSA-87 | SLH-DSA-SHA2-192s");
        }
        try {
            var pair = PqCrypto.generate(algorithm);
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "keygen");
            out.put("algorithm", algorithm);
            out.put("private_key", PqCrypto.pemPrivate(pair.getPrivate()));
            out.put("public_key", PqCrypto.pemPublic(pair.getPublic()));
            return CodecSupport.ok(out);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("keygen failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    private static Map<String, Object> kemEncapsulate(Map<String, Object> cfg, Map<String, Object> in,
                                                      String secret, List<String> secrets) {
        String algorithm = PqCrypto.canonicalKemAlg(DataSupport.cfgStr(cfg, "algorithm", null));
        if (algorithm == null) {
            return CodecSupport.error("Unknown algorithm: " + DataSupport.cfgStr(cfg, "algorithm", "")
                    + ". Accepted: ML-KEM-768 | ML-KEM-1024");
        }
        String publicPem = secret != null ? secret : DataSupport.inStr(in, "public_key", null);
        if (publicPem == null) {
            return CodecSupport.error("key (X509 PEM public key) is required for operation kem_encapsulate");
        }
        String encoding = encoding(cfg);
        try {
            PqCrypto.KemParts parts = PqCrypto.encapsulate(algorithm, PqCrypto.publicKey(algorithm, publicPem));
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "kem_encapsulate");
            out.put("algorithm", algorithm);
            out.put("encoding", encoding);
            out.put("shared_secret", CodecSupport.encode(parts.sharedSecret(), encoding));
            out.put("encapsulation", CodecSupport.encode(parts.encapsulation(), encoding));
            return CodecSupport.ok(out);
        } catch (IllegalArgumentException e) {
            return CodecSupport.error(safeMessage(e), secrets);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("kem_encapsulate failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    private static Map<String, Object> kemDecapsulate(Map<String, Object> cfg, Map<String, Object> in,
                                                      String secret, List<String> secrets) {
        String algorithm = PqCrypto.canonicalKemAlg(DataSupport.cfgStr(cfg, "algorithm", null));
        if (algorithm == null) {
            return CodecSupport.error("Unknown algorithm: " + DataSupport.cfgStr(cfg, "algorithm", "")
                    + ". Accepted: ML-KEM-768 | ML-KEM-1024");
        }
        String data = DataSupport.inStr(in, "data", null);
        if (data == null) {
            return CodecSupport.error("data (encapsulation) is required for operation kem_decapsulate");
        }
        if (secret == null) {
            return CodecSupport.error("key (PKCS8 PEM private key) is required for operation kem_decapsulate");
        }
        String encoding = encoding(cfg);
        byte[] ciphertext = CodecSupport.decode(data, encoding);
        if (ciphertext == null) {
            return CodecSupport.error("data is not valid " + encoding + " encapsulation");
        }
        try {
            byte[] shared = PqCrypto.decapsulate(algorithm, PqCrypto.privateKey(algorithm, secret), ciphertext);
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "kem_decapsulate");
            out.put("algorithm", algorithm);
            out.put("encoding", encoding);
            out.put("shared_secret", CodecSupport.encode(shared, encoding));
            return CodecSupport.ok(out);
        } catch (IllegalArgumentException e) {
            return CodecSupport.error(safeMessage(e), secrets);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error("kem_decapsulate failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    private static Map<String, Object> wcMac(Map<String, Object> cfg, Map<String, Object> in,
                                             String secret, boolean sign, List<String> secrets) {
        String op = sign ? "wc_mac_sign" : "wc_mac_verify";
        String data = DataSupport.inStr(in, "data", null);
        if (data == null) {
            return CodecSupport.error("data is required for operation " + op);
        }
        if (secret == null) {
            return CodecSupport.error("key (or passphrase) is required for operation " + op);
        }
        byte[] message = data.getBytes(StandardCharsets.UTF_8);
        if (message.length > PqCrypto.MAX_INPUT_BYTES) {
            return CodecSupport.error("data exceeds " + PqCrypto.MAX_INPUT_BYTES + " bytes");
        }
        String encoding = encoding(cfg);
        byte[] key = secret.getBytes(StandardCharsets.UTF_8);
        try {
            if (sign) {
                byte[] token = PqCrypto.wcSign(key, message);
                Map<String, Object> out = CodecSupport.data();
                out.put("operation", "wc_mac_sign");
                out.put("algorithm", "wc-ghash");
                out.put("encoding", encoding);
                out.put("result", CodecSupport.encode(token, encoding));
                return CodecSupport.ok(out);
            }
            String macText = DataSupport.inStr(in, "signature", null);
            if (macText == null) {
                return CodecSupport.error("signature is required for operation wc_mac_verify");
            }
            byte[] token = CodecSupport.decode(macText, encoding);
            if (token == null || !PqCrypto.wcVerify(key, message, token)) {
                return CodecSupport.error("wc_mac_verify failed: authentication mismatch", secrets);
            }
            Map<String, Object> out = CodecSupport.data();
            out.put("operation", "wc_mac_verify");
            out.put("algorithm", "wc-ghash");
            out.put("valid", true);
            return CodecSupport.ok(out);
        } catch (IllegalArgumentException e) {
            return CodecSupport.error(safeMessage(e), secrets);
        } catch (studioquack.StudioQuackError e) {
            throw e;
        } catch (Exception e) {
            return CodecSupport.error(op + " failed: " + e.getClass().getSimpleName(), secrets);
        }
    }

    private static Map<String, Object> uuid() {
        Map<String, Object> out = CodecSupport.data();
        out.put("operation", "uuid");
        out.put("result", UUID.randomUUID().toString());
        return CodecSupport.ok(out);
    }

    // --- helpers ------------------------------------------------------------------

    private static String encoding(Map<String, Object> cfg) {
        return CodecSupport.lower(DataSupport.cfgStr(cfg, "encoding", "hex"), "hex");
    }

    /** Absent and {@code sha256} stay on the historical truncated digest. */
    private static String kdfName(String raw) {
        String name = CodecSupport.lower(raw, "legacy-sha256");
        return switch (name) {
            case "legacy-sha256", "legacy", "sha256", "sha-256" -> "legacy-sha256";
            case "hkdf-sha384", "hkdf" -> "hkdf-sha384";
            default -> null;
        };
    }

    private static byte[] legacyKey(byte[] ikm, int keyBytes) throws Exception {
        return Arrays.copyOf(MessageDigest.getInstance("SHA-256").digest(ikm), keyBytes);
    }

    private static byte[] kdfInfo(String cipherName) {
        return ("node-crypto|" + cipherName).getBytes(StandardCharsets.US_ASCII);
    }

    /** Fixed phrases only. Provider messages can echo key bytes. */
    private static String safeMessage(IllegalArgumentException e) {
        String message = e.getMessage();
        if (message == null) {
            return "crypto failed";
        }
        if (message.startsWith("invalid ") || message.startsWith("data exceeds")
                || message.startsWith("encapsulation") || message.startsWith("wegman-carter")) {
            return message;
        }
        return "crypto failed";
    }

    static String digestName(String algorithm) {
        return switch (algorithm) {
            case "sha256", "sha-256" -> "SHA-256";
            case "sha384", "sha-384" -> "SHA-384";
            case "sha512", "sha-512" -> "SHA-512";
            case "sha1", "sha-1" -> "SHA-1";
            case "md5" -> "MD5";
            default -> null;
        };
    }

    static String hmacName(String algorithm) {
        return switch (algorithm) {
            case "sha256", "sha-256" -> "HmacSHA256";
            case "sha384", "sha-384" -> "HmacSHA384";
            case "sha512", "sha-512" -> "HmacSHA512";
            case "sha1", "sha-1" -> "HmacSHA1";
            case "md5" -> "HmacMD5";
            default -> null;
        };
    }

    private static CipherSpec cipherSpec(String name) {
        return switch (name) {
            case "aes-256-gcm" -> new CipherSpec("AES/GCM/NoPadding", "AES", 32, true);
            case "aes-128-gcm" -> new CipherSpec("AES/GCM/NoPadding", "AES", 16, true);
            case "chacha20-poly1305" -> new CipherSpec("ChaCha20-Poly1305", "ChaCha20", 32, false);
            default -> null;
        };
    }

    private record CipherSpec(String jca, String keyAlgo, int keyBytes, boolean gcm) {
    }
}
