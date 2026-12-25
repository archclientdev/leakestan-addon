/*
 * Decompiled with CFR 0.152.
 */
package leakestan.chunk;

public class ChunkAlertRegistry$IliIlIliIi
extends Enum {
    public static ChunkAlertRegistry$IliIlIliIi SKY = new ChunkAlertRegistry$IliIlIliIi("SKY", 0);
    public static ChunkAlertRegistry$IliIlIliIi BLOCK = new ChunkAlertRegistry$IliIlIliIi("BLOCK", 1);
    public static /* synthetic */ ChunkAlertRegistry$IliIlIliIi[] $VALUES;

    public static ChunkAlertRegistry$IliIlIliIi[] values() {
        return (ChunkAlertRegistry$IliIlIliIi[])$VALUES.clone();
    }

    public static ChunkAlertRegistry$IliIlIliIi valueOf(String string) {
        return Enum.valueOf(ChunkAlertRegistry$IliIlIliIi.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public ChunkAlertRegistry$IliIlIliIi() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ ChunkAlertRegistry$IliIlIliIi[] $values() {
        return new ChunkAlertRegistry$IliIlIliIi[]{SKY, BLOCK};
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $VALUES = ChunkAlertRegistry$IliIlIliIi.$values();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static /* synthetic */ void $p() {
    }
}

