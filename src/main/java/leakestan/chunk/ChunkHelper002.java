/*
 * Decompiled with CFR 0.152.
 */
package leakestan.chunk;

import java.util.Arrays;
import leakestan.render.ChunkRegion;
import leakestan.render.MarkerScreenRenderer;
import leakestan.chunk.ChunkPacketClassifier;
import leakestan.chunk.ChunkState;

/*
 * Exception performing whole class analysis ignored.
 */
public class ChunkHelper002 {
    public int chunkX;
    public int chunkZ;
    public int sectionCount;
    public int bottomSectionY;
    public ChunkState[] block;
    public ChunkState[] sky;
    public ChunkPacketClassifier[] blockValues;
    public ChunkPacketClassifier[] skyValues;
    public long[] blockUpdatedNanos;
    public long[] skyUpdatedNanos;
    public static /* synthetic */ int $g;

    /*
     * Enabled aggressive block sorting
     */
    public ChunkHelper002(int n, int n2, int n3, int n4) {
        this.chunkX = n;
        this.chunkZ = n2;
        this.sectionCount = n3;
        this.bottomSectionY = n4;
        int n5 = n3 + 2;
        this.block = new ChunkState[n5];
        this.sky = new ChunkState[n5];
        this.blockValues = new ChunkPacketClassifier[n5];
        this.skyValues = new ChunkPacketClassifier[n5];
        this.blockUpdatedNanos = new long[n5];
        this.skyUpdatedNanos = new long[n5];
        Arrays.fill((Object[])this.block, (Object)ChunkState.UNKNOWN);
        Arrays.fill((Object[])this.sky, (Object)ChunkState.UNKNOWN);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        $g = 384254470 + iIlIlllllill.IiIIIlliIIIl ^ -325450731 * IlIlllIlilIl.IIIIiillIIIiil;
    }
}
