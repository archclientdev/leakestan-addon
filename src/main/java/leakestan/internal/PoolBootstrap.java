/*
 * Decompiled with CFR 0.152.
 */
package leakestan.internal;

public final class PoolBootstrap {
    public static PoolBootstrap[] slots;

    public static PoolBootstrap[] slots() {
        return slots;
    }

    public static PoolBootstrap[] check() {
        return slots;
    }

    public static void register(PoolBootstrap[] poolBootstrapArray) {
        slots = poolBootstrapArray;
    }

    public static void touch(PoolBootstrap[] poolBootstrapArray) {
    }

    public static Object handshake(int n, Object object, Object[] objectArray, int n2) {
        return null;
    }
}
