/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_6606
 */
package leakestan.chunk;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import leakestan.render.ClusterRingRenderer;
import leakestan.render.MarkerGrid;
import net.minecraft.class_6606;

public class ChunkEventQueue$IiIliIlIi
extends Record {
    public int chunkX;
    public int chunkZ;
    public class_6606 data;
    public long arrivalNanos;
    public static /* synthetic */ int $g;
    public static /* synthetic */ int $hk;

    /*
     * Enabled aggressive block sorting
     */
    public ChunkEventQueue$IiIliIlIi(int n, int n2, class_6606 class_66062, long l) {
        this.chunkX = n;
        this.chunkZ = n2;
        this.data = class_66062;
        this.arrivalNanos = l;
    }

    @Override
    public String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ChunkEventQueue$IiIliIlIi.class, "chunkX;chunkZ;data;arrivalNanos", "chunkX", "chunkZ", "data", "arrivalNanos"}, this);
    }

    @Override
    public int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ChunkEventQueue$IiIliIlIi.class, "chunkX;chunkZ;data;arrivalNanos", "chunkX", "chunkZ", "data", "arrivalNanos"}, this);
    }

    @Override
    public boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ChunkEventQueue$IiIliIlIi.class, "chunkX;chunkZ;data;arrivalNanos", "chunkX", "chunkZ", "data", "arrivalNanos"}, this, object);
    }

    public int chunkX() {
        return this.chunkX;
    }

    public int chunkZ() {
        return this.chunkZ;
    }

    public class_6606 data() {
        return this.data;
    }

    public long arrivalNanos() {
        return this.arrivalNanos;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $hk = ChunkEventQueue$IiIliIlIi.$h();
        $g = lIiiIiIlilli.lIilllliIillll - ~526705202 - 1 ^ liiiIIllIl.StringDecryptor033 * 314012723;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static /* synthetic */ int $h() {
        long l = -6333583752058018595L;
        for (int i = 0; i < 16; l ^= l >>> 29, ++i) {
            l = l * 308787655L + (long)i;
        }
        int n = (int)l;
        int n2 = (int)(l >>> 32);
        int n3 = n * 1284487003 ^ n2 + -335870224;
        n3 = (n * n + n & 1) != 0 ? (n3 -= 7) : ((n2 * n2 + n2 & 1) != 0 ? (n3 += 999) : (n3 ^= n));
        try {
            return (ChunkEventQueue$IiIliIlIi.class.getDeclaredMethods().length ^ ChunkEventQueue$IiIliIlIi.class.getDeclaredFields().length) * 1284487003 ^ n3;
        }
        catch (Throwable throwable) {
            return n3;
        }
    }
}

