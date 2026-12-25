/*
 * Decompiled with CFR 0.152.
 */
package leakestan.chunk;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import leakestan.LeakestanAddon$LambdaFactory;
import leakestan.render.MarkerScreenRenderer;
import leakestan.chunk.ChunkAlertRegistry$LightKind;

public class ChunkAlertRegistry$IlIiIliIl
extends Record {
    public long chunkKey;
    public int sectionY;
    public ChunkAlertRegistry.IliIlIliIi track;
    public static /* synthetic */ int $g;
    public static /* synthetic */ int $hk;

    /*
     * Enabled aggressive block sorting
     */
    public ChunkAlertRegistry$IlIiIliIl(long l, int n, ChunkAlertRegistry.IliIlIliIi iliIlIliIi) {
        this.chunkKey = l;
        this.sectionY = n;
        this.track = iliIlIliIi;
    }

    @Override
    public String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ChunkAlertRegistry$IlIiIliIl.class, "chunkKey;sectionY;track", "chunkKey", "sectionY", "track"}, this);
    }

    @Override
    public int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ChunkAlertRegistry$IlIiIliIl.class, "chunkKey;sectionY;track", "chunkKey", "sectionY", "track"}, this);
    }

    @Override
    public boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ChunkAlertRegistry$IlIiIliIl.class, "chunkKey;sectionY;track", "chunkKey", "sectionY", "track"}, this, object);
    }

    public long chunkKey() {
        return this.chunkKey;
    }

    public int sectionY() {
        return this.sectionY;
    }

    public ChunkAlertRegistry.IliIlIliIi track() {
        return this.track;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        $hk = ChunkAlertRegistry$IlIiIliIl.$h();
        $g = LeakestanAddon$lIlliIlii.$g + 1640781251 ^ 1948704339 * iIlIlllllill.IiIIIlliIIIl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static /* synthetic */ void $p() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static /* synthetic */ int $h() {
        long l = -4148653489034259263L;
        for (int i = 0; i < 16; l ^= l >>> 29, ++i) {
            l = l * 1925483103L + (long)i;
        }
        int n = (int)l;
        int n2 = (int)(l >>> 32);
        int n3 = n * -1875210059 ^ n2 + 1106616516;
        n3 = (n * n + n & 1) != 0 ? (n3 -= 7) : ((n2 * n2 + n2 & 1) != 0 ? (n3 += 999) : (n3 ^= n));
        try {
            return (ChunkAlertRegistry$IlIiIliIl.class.getDeclaredMethods().length ^ ChunkAlertRegistry$IlIiIliIl.class.getDeclaredFields().length) * -1875210059 ^ n3;
        }
        catch (Throwable throwable) {
            return n3;
        }
    }
}

