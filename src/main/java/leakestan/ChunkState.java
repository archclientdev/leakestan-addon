/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

public class ChunkState
extends Enum {
    public static ChunkState NORMAL = new ChunkState("NORMAL", 0, 0, 220, 0);
    public static ChunkState EMPTY_MASK = new ChunkState("EMPTY_MASK", 1, 255, 220, 0);
    public static ChunkState ZEROED_PRESENT = new ChunkState("ZEROED_PRESENT", 2, 255, 40, 40);
    public static ChunkState UNIFORM_MAX = new ChunkState("UNIFORM_MAX", 3, 0, 220, 255);
    public static ChunkState MISSING = new ChunkState("MISSING", 4, 140, 140, 140);
    public static ChunkState UNKNOWN = new ChunkState("UNKNOWN", 5, 80, 80, 80);
    public int r;
    public int g;
    public int b;
    public static /* synthetic */ ChunkState[] $VALUES;

    public static ChunkState[] values() {
        return (ChunkState[])$VALUES.clone();
    }

    public static ChunkState valueOf(String string) {
        return Enum.valueOf(ChunkState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public ChunkState(int n3) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.r = n3;
        this.g = var4_2;
        this.b = var5_3;
    }

    public int r() {
        return this.r;
    }

    public int g() {
        return this.g;
    }

    public int b() {
        return this.b;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ ChunkState[] $values() {
        return new ChunkState[]{NORMAL, EMPTY_MASK, ZEROED_PRESENT, UNIFORM_MAX, MISSING, UNKNOWN};
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $VALUES = ChunkState.$values();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static /* synthetic */ void bootstrapHook() {
    }
}
