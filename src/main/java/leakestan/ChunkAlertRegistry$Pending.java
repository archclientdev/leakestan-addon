/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import leakestan.ChunkAlertRegistry$LightKind;
import leakestan.LeakestanAddon$LambdaFactory;
import leakestan.MarkerScreenRenderer;

public class ChunkAlertRegistry$Pending
extends Record {
    public long chunkKey;
    public int sectionY;
    public ChunkAlertRegistry.LightKind track;
    public static /* synthetic */ int opaqueSeedJ;
    public static /* synthetic */ int opaqueSeedK;

    /*
     * Enabled aggressive block sorting
     */
    public ChunkAlertRegistry$Pending(long l, int n, ChunkAlertRegistry.LightKind lightKind) {
        this.chunkKey = l;
        this.sectionY = n;
        this.track = lightKind;
    }

    @Override
    public String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ChunkAlertRegistry$Pending.class, "chunkKey;sectionY;track", "chunkKey", "sectionY", "track"}, this);
    }

    @Override
    public int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ChunkAlertRegistry$Pending.class, "chunkKey;sectionY;track", "chunkKey", "sectionY", "track"}, this);
    }

    @Override
    public boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ChunkAlertRegistry$Pending.class, "chunkKey;sectionY;track", "chunkKey", "sectionY", "track"}, this, object);
    }

    public long chunkKey() {
        return this.chunkKey;
    }

    public int sectionY() {
        return this.sectionY;
    }

    public ChunkAlertRegistry.LightKind track() {
        return this.track;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        opaqueSeedK = ChunkAlertRegistry$Pending.opaqueGate();
        opaqueSeedJ = LeakestanAddon$LambdaFactory.opaqueSeedJ + 1640781251 ^ 1948704339 * MarkerScreenRenderer.state11;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static /* synthetic */ void bootstrapHook() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static /* synthetic */ int opaqueGate() {
        long l = -4148653489034259263L;
        for (int i = 0; i < 16; l ^= l >>> 29, ++i) {
            l = l * 1925483103L + (long)i;
        }
        int n = (int)l;
        int n2 = (int)(l >>> 32);
        int n3 = n * -1875210059 ^ n2 + 1106616516;
        n3 = (n * n + n & 1) != 0 ? (n3 -= 7) : ((n2 * n2 + n2 & 1) != 0 ? (n3 += 999) : (n3 ^= n));
        try {
            return (ChunkAlertRegistry$Pending.class.getDeclaredMethods().length ^ ChunkAlertRegistry$Pending.class.getDeclaredFields().length) * -1875210059 ^ n3;
        }
        catch (Throwable throwable) {
            return n3;
        }
    }
}
