/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

public class ChunkPacketClassifier$Kind
extends Enum {
    public static ChunkPacketClassifier$Kind PAYLOAD = new ChunkPacketClassifier$Kind("PAYLOAD", 0);
    public static ChunkPacketClassifier$Kind EMPTY_MASK = new ChunkPacketClassifier$Kind("EMPTY_MASK", 1);
    public static ChunkPacketClassifier$Kind INVALID = new ChunkPacketClassifier$Kind("INVALID", 2);
    public static /* synthetic */ ChunkPacketClassifier$Kind[] $VALUES;

    public static ChunkPacketClassifier$Kind[] values() {
        return (ChunkPacketClassifier$Kind[])$VALUES.clone();
    }

    public static ChunkPacketClassifier$Kind valueOf(String string) {
        return Enum.valueOf(ChunkPacketClassifier$Kind.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public ChunkPacketClassifier$Kind() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ ChunkPacketClassifier$Kind[] $values() {
        return new ChunkPacketClassifier$Kind[]{PAYLOAD, EMPTY_MASK, INVALID};
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $VALUES = ChunkPacketClassifier$Kind.$values();
    }
}
