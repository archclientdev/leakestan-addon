/*
 * Decompiled with CFR 0.152.
 */
package leakestan.chunk;

public class ChunkPacketClassifier$IlIliiIll
extends Enum {
    public static ChunkPacketClassifier$IlIliiIll PAYLOAD = new ChunkPacketClassifier$IlIliiIll("PAYLOAD", 0);
    public static ChunkPacketClassifier$IlIliiIll EMPTY_MASK = new ChunkPacketClassifier$IlIliiIll("EMPTY_MASK", 1);
    public static ChunkPacketClassifier$IlIliiIll INVALID = new ChunkPacketClassifier$IlIliiIll("INVALID", 2);
    public static /* synthetic */ ChunkPacketClassifier$IlIliiIll[] $VALUES;

    public static ChunkPacketClassifier$IlIliiIll[] values() {
        return (ChunkPacketClassifier$IlIliiIll[])$VALUES.clone();
    }

    public static ChunkPacketClassifier$IlIliiIll valueOf(String string) {
        return Enum.valueOf(ChunkPacketClassifier$IlIliiIll.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public ChunkPacketClassifier$IlIliiIll() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ ChunkPacketClassifier$IlIliiIll[] $values() {
        return new ChunkPacketClassifier$IlIliiIll[]{PAYLOAD, EMPTY_MASK, INVALID};
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $VALUES = ChunkPacketClassifier$IlIliiIll.$values();
    }
}

