package com.studioquack.nodelibrary.fuzz;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;
import com.code_intelligence.jazzer.junit.FuzzTest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.ProviderException;

/** Malformed PEM and algorithm inputs fail closed. */
class PqCryptoFuzzTest {

    // The PEM parser is package-private.
    private static final Method CANONICAL_JWT = method("canonicalJwtAlg", String.class);
    private static final Method CANONICAL_SIGN = method("canonicalSignAlg", String.class);
    private static final Method CANONICAL_KEYGEN = method("canonicalKeygenAlg", String.class);
    private static final Method CANONICAL_KEM = method("canonicalKemAlg", String.class);
    private static final Method PRIVATE_KEY = method("privateKey", String.class, String.class);
    private static final Method PUBLIC_KEY = method("publicKey", String.class, String.class);

    private static final String[] ALGORITHMS = {
            "",
            "HS256",
            "RS256",
            "ML-DSA-65",
            "ML-DSA-87",
            "SLH-DSA-SHA2-192s",
            "ML-KEM-768",
            "ML-KEM-1024",
            "SHA256withRSA"
    };

    @FuzzTest(maxDuration = "2s")
    void fuzzMalformedMaterial(FuzzedDataProvider data) throws Exception {
        String algorithm = data.consumeBoolean()
                ? data.consumeString(48)
                : ALGORITHMS[data.consumeInt(0, ALGORITHMS.length - 1)];
        String pem = data.consumeString(512);
        CANONICAL_JWT.invoke(null, algorithm);
        CANONICAL_SIGN.invoke(null, algorithm);
        CANONICAL_KEYGEN.invoke(null, algorithm);
        CANONICAL_KEM.invoke(null, algorithm);
        reject(() -> invoke(PRIVATE_KEY, algorithm, pem));
        reject(() -> invoke(PUBLIC_KEY, algorithm, pem));
    }

    private static void reject(Call call) throws Exception {
        try {
            call.run();
        } catch (IllegalArgumentException | GeneralSecurityException | SecurityException
                | ProviderException rejected) {
            return;
        }
    }

    private static Object invoke(Method target, Object... args) throws Exception {
        try {
            return target.invoke(null, args);
        } catch (InvocationTargetException ex) {
            Throwable cause = ex.getCause();
            if (cause instanceof Exception exception) {
                throw exception;
            }
            if (cause instanceof Error error) {
                throw error;
            }
            throw ex;
        }
    }

    private static Method method(String name, Class<?>... types) {
        try {
            Class<?> parser = Class.forName("com.studioquack.nodelibrary.nodes.codec.PqCrypto");
            Method target = parser.getDeclaredMethod(name, types);
            target.setAccessible(true);
            return target;
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    @FunctionalInterface
    private interface Call {
        void run() throws Exception;
    }
}
