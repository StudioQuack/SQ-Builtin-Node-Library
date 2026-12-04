package com.studioquack.nodelibrary.nodes.web;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Provider;
import java.security.SecureRandom;

/**
 * TLS 1.3 client context that advertises {@code X25519MLKEM768} first, then
 * {@code x25519} and {@code secp256r1}. The Bouncy Castle providers stay
 * unregistered so other clients in the process keep the JDK defaults.
 */
final class HybridHttpTls {

    static final String HYBRID_GROUP = "X25519MLKEM768";

    private static final String[] NAMED_GROUPS = {HYBRID_GROUP, "x25519", "secp256r1"};
    private static final String[] PROTOCOLS = {"TLSv1.3", "TLSv1.2"};

    private static final BouncyCastleProvider CRYPTO;
    private static final Provider JSSE;
    private static final boolean AVAILABLE;

    static {
        BouncyCastleProvider crypto = null;
        Provider jsse = null;
        boolean ok = false;
        try {
            crypto = new BouncyCastleProvider();
            jsse = new BouncyCastleJsseProvider(crypto);
            SSLContext probe = SSLContext.getInstance("TLSv1.3", jsse);
            probe.init(null, null, new SecureRandom());
            SSLParameters params = probe.getDefaultSSLParameters();
            params.setNamedGroups(new String[]{HYBRID_GROUP, "x25519", "secp256r1"});
            ok = true;
        } catch (Throwable ignored) {
            ok = false;
        }
        CRYPTO = crypto;
        JSSE = jsse;
        AVAILABLE = ok && crypto != null && jsse != null;
    }

    private HybridHttpTls() {
    }

    static boolean available() {
        // CRYPTO is the instance JSSE is bound to; both must stay reachable.
        return AVAILABLE && CRYPTO != null && JSSE != null;
    }

    /**
     * Verifying client context, or {@code null} when hybrid TLS cannot be built.
     * {@code trust} null keeps the platform trust store.
     */
    static SSLContext clientContext(TrustManager[] trust) {
        if (!AVAILABLE || JSSE == null) {
            return null;
        }
        try {
            SSLContext context = SSLContext.getInstance("TLSv1.3", JSSE);
            context.init(null, trust, new SecureRandom());
            return context;
        } catch (Exception e) {
            return null;
        }
    }

    static SSLParameters parameters(SSLContext context) {
        SSLParameters params = context.getDefaultSSLParameters();
        params.setProtocols(PROTOCOLS);
        try {
            params.setNamedGroups(NAMED_GROUPS.clone());
        } catch (IllegalArgumentException e) {
            params.setNamedGroups(new String[]{"x25519", "secp256r1"});
        }
        return params;
    }

    /** Server context used by tests. Production clients do not call this. */
    static SSLContext serverContext(javax.net.ssl.KeyManager[] keys) throws Exception {
        if (JSSE == null) {
            throw new IllegalStateException("hybrid TLS is not available");
        }
        SSLContext context = SSLContext.getInstance("TLSv1.3", JSSE);
        context.init(keys, null, new SecureRandom());
        return context;
    }

    static Provider jsse() {
        return JSSE;
    }

    /**
     * Negotiated named group, or {@code unknown} when the session does not expose it.
     */
    static String negotiatedGroup(SSLSession session) {
        if (session == null) {
            return "unknown";
        }
        Object current = session;
        try {
            for (int depth = 0; depth < 8 && current != null; depth++) {
                String found = groupOn(current);
                if (found != null) {
                    return found;
                }
                Method unwrap = findUnwrap(current);
                if (unwrap == null) {
                    break;
                }
                unwrap.setAccessible(true);
                Object next = unwrap.invoke(current);
                if (next == null || next == current) {
                    break;
                }
                current = next;
            }
        } catch (ReflectiveOperationException e) {
            return "unknown";
        }
        return "unknown";
    }

    private static Method findUnwrap(Object current) {
        Class<?> type = current.getClass();
        while (type != null && type != Object.class) {
            try {
                return type.getDeclaredMethod("unwrap");
            } catch (NoSuchMethodException e) {
                type = type.getSuperclass();
            }
        }
        try {
            return current.getClass().getMethod("unwrap");
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    private static String groupOn(Object carrier) throws ReflectiveOperationException {
        Object parameters = field(carrier, "securityParameters");
        if (parameters == null) {
            return null;
        }
        Object id = parameters.getClass().getMethod("getNegotiatedGroup").invoke(parameters);
        if (!(id instanceof Integer groupId) || groupId < 0) {
            return null;
        }
        Class<?> named = Class.forName("org.bouncycastle.tls.NamedGroup");
        Object name = named.getMethod("getName", int.class).invoke(null, groupId);
        if (name instanceof String s && !s.isBlank()) {
            return s;
        }
        return null;
    }

    private static Object field(Object carrier, String name) {
        Class<?> type = carrier.getClass();
        while (type != null && type != Object.class) {
            try {
                Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                return field.get(carrier);
            } catch (ReflectiveOperationException e) {
                type = type.getSuperclass();
            }
        }
        return null;
    }
}
