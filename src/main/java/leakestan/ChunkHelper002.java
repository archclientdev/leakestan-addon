/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.util.Arrays;
import leakestan.ChunkPacketClassifier;
import leakestan.ChunkRegion;
import leakestan.ChunkState;
import leakestan.MarkerScreenRenderer;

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
    public static /* synthetic */ int opaqueSeedJ;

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
        Arrays.fill((Object[])this.block, (Object)((Object)ChunkState.UNKNOWN));
        Arrays.fill((Object[])this.sky, (Object)((Object)ChunkState.UNKNOWN));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        opaqueSeedJ = 384254470 + MarkerScreenRenderer.state11 ^ -325450731 * ChunkRegion.state1;
    }
}
