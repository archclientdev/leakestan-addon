/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_6606
 */
package leakestan;

import java.util.concurrent.ConcurrentLinkedQueue;
import leakestan.ChunkEventQueue$Arrival;
import leakestan.ChunkRegion;
import leakestan.ClusterRenderData;
import net.minecraft.class_6606;

/*
 * Exception performing whole class analysis ignored.
 */
public class ChunkEventQueue {
    public static ConcurrentLinkedQueue QUEUE;
    public static /* synthetic */ int opaqueSeedJ;
    public static /* synthetic */ int opaqueSeedK;

    public static void offer(int n, int n2, class_6606 class_66062) {
        block0: {
            if (class_66062 == null) break block0;
            QUEUE.offer(new ChunkEventQueue$Arrival(n, n2, class_66062, System.nanoTime()));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        opaqueSeedK = ChunkEventQueue.opaqueGate();
        opaqueSeedJ = ClusterRenderData.state4 * 1423098905 ^ ChunkRegion.state1 + 497641565;
        QUEUE = new ConcurrentLinkedQueue<E>();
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
        long l = -1616233981786587771L;
        for (int i = 0; i < 16; l ^= l >>> 29, ++i) {
            l = l * -624564271L + (long)i;
        }
        int n = (int)l;
        int n2 = (int)(l >>> 32);
        int n3 = n * 2042418111 ^ n2 + 1709191614;
        n3 = (n * n + n & 1) != 0 ? (n3 -= 7) : ((n2 * n2 + n2 & 1) != 0 ? (n3 += 999) : (n3 ^= n));
        try {
            return (ChunkEventQueue.class.getDeclaredMethods().length ^ ChunkEventQueue.class.getDeclaredFields().length) * 2042418111 ^ n3;
        }
        catch (Throwable throwable) {
            return n3;
        }
    }
}
