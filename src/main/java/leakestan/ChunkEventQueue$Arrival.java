/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_6606
 */
package leakestan;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import leakestan.ClusterRingRenderer;
import leakestan.MarkerGrid;
import net.minecraft.class_6606;

public class ChunkEventQueue$Arrival
extends Record {
    public int chunkX;
    public int chunkZ;
    public class_6606 data;
    public long arrivalNanos;
    public static /* synthetic */ int opaqueSeedJ;
    public static /* synthetic */ int opaqueSeedK;

    /*
     * Enabled aggressive block sorting
     */
    public ChunkEventQueue$Arrival(int n, int n2, class_6606 class_66062, long l) {
        this.chunkX = n;
        this.chunkZ = n2;
        this.data = class_66062;
        this.arrivalNanos = l;
    }

    @Override
    public String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ChunkEventQueue$Arrival.class, "chunkX;chunkZ;data;arrivalNanos", "chunkX", "chunkZ", "data", "arrivalNanos"}, this);
    }

    @Override
    public int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ChunkEventQueue$Arrival.class, "chunkX;chunkZ;data;arrivalNanos", "chunkX", "chunkZ", "data", "arrivalNanos"}, this);
    }

    @Override
    public boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ChunkEventQueue$Arrival.class, "chunkX;chunkZ;data;arrivalNanos", "chunkX", "chunkZ", "data", "arrivalNanos"}, this, object);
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
        opaqueSeedK = ChunkEventQueue$Arrival.opaqueGate();
        opaqueSeedJ = ClusterRingRenderer.state1 - ~526705202 - 1 ^ MarkerGrid.state6 * 314012723;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static /* synthetic */ int opaqueGate() {
        long l = -6333583752058018595L;
        for (int i = 0; i < 16; l ^= l >>> 29, ++i) {
            l = l * 308787655L + (long)i;
        }
        int n = (int)l;
        int n2 = (int)(l >>> 32);
        int n3 = n * 1284487003 ^ n2 + -335870224;
        n3 = (n * n + n & 1) != 0 ? (n3 -= 7) : ((n2 * n2 + n2 & 1) != 0 ? (n3 += 999) : (n3 ^= n));
        try {
            return (ChunkEventQueue$Arrival.class.getDeclaredMethods().length ^ ChunkEventQueue$Arrival.class.getDeclaredFields().length) * 1284487003 ^ n3;
        }
        catch (Throwable throwable) {
            return n3;
        }
    }
}
