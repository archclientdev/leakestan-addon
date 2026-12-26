/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

public class ChunkAlertRegistry$LightKind
extends Enum {
    public static ChunkAlertRegistry$LightKind SKY = new ChunkAlertRegistry$LightKind("SKY", 0);
    public static ChunkAlertRegistry$LightKind BLOCK = new ChunkAlertRegistry$LightKind("BLOCK", 1);
    public static /* synthetic */ ChunkAlertRegistry$LightKind[] $VALUES;

    public static ChunkAlertRegistry$LightKind[] values() {
        return (ChunkAlertRegistry$LightKind[])$VALUES.clone();
    }

    public static ChunkAlertRegistry$LightKind valueOf(String string) {
        return Enum.valueOf(ChunkAlertRegistry$LightKind.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public ChunkAlertRegistry$LightKind() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ ChunkAlertRegistry$LightKind[] $values() {
        return new ChunkAlertRegistry$LightKind[]{SKY, BLOCK};
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $VALUES = ChunkAlertRegistry$LightKind.$values();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static /* synthetic */ void bootstrapHook() {
    }
}
