/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.util.Arrays;
import java.util.StringJoiner;
import leakestan.ChunkAlertRegistry$Pending;
import leakestan.ChunkPacketClassifier$Kind;
import leakestan.MarkerScreenRenderer;

/*
 * Exception performing whole class analysis ignored.
 */
public class ChunkPacketClassifier {
    public ChunkPacketClassifier$Kind kind;
    public int payloadLength;
    public int[] counts;
    public static /* synthetic */ int opaqueSeedJ;

    /*
     * Enabled aggressive block sorting
     */
    public ChunkPacketClassifier(ChunkPacketClassifier$Kind kind, int n, int[] nArray) {
        this.kind = kind;
        this.payloadLength = n;
        this.counts = nArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static ChunkPacketClassifier fromPayload(byte[] byArray) {
        if (byArray == null || byArray.length != 2048) {
            int n;
            if (byArray != null) {
                n = byArray.length;
                return new ChunkPacketClassifier(ChunkPacketClassifier$Kind.INVALID, n, new int[16]);
            }
            n = -1;
            return new ChunkPacketClassifier(ChunkPacketClassifier$Kind.INVALID, n, new int[16]);
        }
        int[] nArray = new int[16];
        byte[] byArray2 = byArray;
        int n = byArray2.length;
        int n2 = 0;
        while (n2 < n) {
            byte by = byArray2[n2];
            int n3 = by & 0xFF;
            int n4 = n3 & 0xF;
            nArray[n4] = nArray[n4] + 1;
            int n5 = n3 >>> 4 & 0xF;
            nArray[n5] = nArray[n5] + 1;
            ++n2;
        }
        return new ChunkPacketClassifier(ChunkPacketClassifier$Kind.PAYLOAD, byArray.length, nArray);
    }

    public static ChunkPacketClassifier emptyMask() {
        return new ChunkPacketClassifier(ChunkPacketClassifier$Kind.EMPTY_MASK, 0, new int[16]);
    }

    /*
     * Enabled aggressive block sorting
     */
    public String describe() {
        if (this.kind == ChunkPacketClassifier$Kind.EMPTY_MASK) return "EMPTY_MASK (no nibble payload)";
        if (this.kind == ChunkPacketClassifier$Kind.INVALID) {
            if (this.payloadLength < 0) {
                return "INVALID (missing nibble payload)";
            }
        } else {
            StringJoiner stringJoiner = new StringJoiner(", ", "{", "}");
            int n = 0;
            while (true) {
                if (n >= this.counts.length) {
                    String string = String.valueOf(stringJoiner);
                    return "values=" + string + " (4096 nibbles)";
                }
                if (this.counts[n] > 0) {
                    int n2 = this.counts[n];
                    int n3 = n;
                    stringJoiner.add(n3 + "=" + n2);
                }
                ++n;
            }
        }
        int n = this.payloadLength;
        String string = "INVALID (payload bytes=" + n + ", expected=2048)";
        return string;
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ChunkPacketClassifier)) {
            return false;
        }
        ChunkPacketClassifier chunkPacketClassifier = (ChunkPacketClassifier)object;
        if (this.kind != chunkPacketClassifier.kind) return false;
        if (this.payloadLength != chunkPacketClassifier.payloadLength) return false;
        if (!Arrays.equals(this.counts, chunkPacketClassifier.counts)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int hashCode() {
        int n = this.kind.hashCode();
        n = 31 * n + this.payloadLength;
        return 31 * n + Arrays.hashCode(this.counts);
    }

    static {
        opaqueSeedJ = 1505646292 - ~ChunkAlertRegistry$Pending.opaqueSeedJ - 1 ^ 1627379489 * MarkerScreenRenderer.state11;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static /* synthetic */ void bootstrapHook() {
    }
}
