/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_6606
 */
package leakestan.chunk;

import java.util.BitSet;
import java.util.List;
import leakestan.LeakestanAddon;
import leakestan.render.MarkerTextRenderer;
import leakestan.chunk.ChunkPacketClassifier;
import leakestan.chunk.ChunkState;
import leakestan.chunk.ChunkHelper002;
import net.minecraft.class_6606;

/*
 * Exception performing whole class analysis ignored.
 */
public class ChunkHelper001 {
    public static int NIBBLES_PER_SECTION = 2048;
    public static /* synthetic */ int $g;
    public static /* synthetic */ int $hk;

    /*
     * Unable to fully structure code
     */
    public static ChunkState classifyPayload(byte[] var0) {
        block13: {
            block14: {
                block18: {
                    block16: {
                        block15: {
                            block20: {
                                block12: {
                                    block17: {
                                        block19: {
                                            block11: {
                                                break block19;
lbl1:
                                                // 1 sources

                                                while (true) {
                                                    continue;
                                                    break;
                                                }
lbl3:
                                                // 2 sources

                                                while (true) {
                                                    if (var1_1) break block11;
                                                    break block12;
lbl6:
                                                    // 2 sources

                                                    while (true) {
                                                        if (var5_5 >= var4_4) break block13;
                                                        break block14;
                                                        break;
                                                    }
lbl9:
                                                    // 1 sources

                                                    return ChunkState.NORMAL;
                                                }
lbl11:
                                                // 2 sources

                                                return v0;
lbl13:
                                                // 2 sources

                                                while (true) {
                                                    if (var6_6 == -1) ** GOTO lbl3
                                                    break block15;
                                                    break;
                                                }
lbl16:
                                                // 1 sources

                                                while (var0.length == 2048) {
                                                    break block16;
                                                }
                                                break block20;
lbl19:
                                                // 1 sources

                                                while (true) {
                                                    if (!var2_2) break block17;
                                                    v0 = ChunkState.UNIFORM_MAX;
                                                    ** GOTO lbl11
                                                    break;
                                                }
                                            }
lbl24:
                                            // 2 sources

                                            while (true) {
                                                ++var5_5;
                                                ** GOTO lbl6
                                                break;
                                            }
lbl27:
                                            // 1 sources

                                            while (true) {
                                                if (var6_6 == 0) ** GOTO lbl13
                                                break block18;
                                                break;
                                            }
                                        }
                                        if (var0 == null) break block20;
                                        ** GOTO lbl16
                                    }
                                    v0 = ChunkState.NORMAL;
                                    ** while (true)
                                }
                                ** while (var2_2)
lbl38:
                                // 1 sources

                                ** while (true)
                            }
                            return ChunkState.UNKNOWN;
                        }
                        var2_2 = false;
                        ** while (true)
lbl44:
                        // 1 sources

                        return ChunkState.ZEROED_PRESENT;
                    }
                    var1_1 = true;
                    ** while (true)
                }
                var1_1 = false;
                ** while (true)
            }
            var6_6 = var3_3[var5_5];
            ** while (true)
        }
        ** while (!var1_1)
lbl57:
        // 1 sources

        ** while (true)
        var2_2 = true;
        var3_3 = var0;
        var4_4 = var3_3.length;
        var5_5 = 0;
        ** while (true)
    }

    public static void apply(class_6606 class_66062, ChunkHelper002 ilIlliIlIi, long l) {
        ChunkHelper001.applyTrack(class_66062.method_38608(), class_66062.method_38609(), class_66062.method_38610(), ilIlliIlIi.block, ilIlliIlIi.blockValues, ilIlliIlIi.blockUpdatedNanos, l);
        ChunkHelper001.applyTrack(class_66062.method_38601(), class_66062.method_38604(), class_66062.method_38606(), ilIlliIlIi.sky, ilIlliIlIi.skyValues, ilIlliIlIi.skyUpdatedNanos, l);
    }

    /*
     * Unable to fully structure code
     */
    public static void applyTrack(BitSet var0, BitSet var1_1, List var2_2, ChunkState[] var3_3, ChunkPacketClassifier[] var4_4, long[] var5_5, long var6_6) {
        block16: {
            block15: {
                block13: {
                    block14: {
                        block17: {
                            block12: {
                                block11: {
                                    break block17;
lbl1:
                                    // 1 sources

                                    while (true) {
                                        var4_4[var10_9] = ChunkPacketClassifier.emptyMask();
                                        break block11;
lbl4:
                                        // 1 sources

                                        while (true) {
                                            continue;
                                            break;
                                        }
lbl6:
                                        // 2 sources

                                        while (true) {
                                            var11_10 = v0;
                                            break block12;
                                            break;
                                        }
                                        break;
                                    }
lbl9:
                                    // 1 sources

                                    while (true) {
                                        continue;
                                        break;
                                    }
                                }
lbl12:
                                // 2 sources

                                while (true) {
                                    var5_5[var10_9] = var6_6;
                                    break block13;
                                    return;
                                }
lbl17:
                                // 1 sources

                                while (true) {
                                    var4_4[var10_9] = ChunkPacketClassifier.fromPayload(var11_10);
                                    break block14;
                                    break;
                                }
                            }
                            ++var8_7;
                            ** while (true)
lbl23:
                            // 2 sources

                            while (true) {
                                if (var10_9 >= var9_8) ** continue;
                                break block15;
                                break;
                            }
                            var9_8 = var3_3.length;
                            var10_9 = 0;
                            ** GOTO lbl23
                        }
                        var8_7 = 0;
                        ** while (true)
                        var3_3[var10_9] = ChunkHelper001.classifyPayload(var11_10);
                        ** while (var4_4 != null)
                    }
                    var5_5[var10_9] = var6_6;
                    break block13;
                    while (true) {
                        v0 = null;
                        ** GOTO lbl6
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        if (!var1_1.get(var10_9)) break block13;
                        break block16;
                        break;
                    }
lbl43:
                    // 1 sources

                    while (true) {
                        if (var8_7 >= var2_2.size()) ** continue;
                        v0 = (byte[])var2_2.get(var8_7);
                        ** continue;
                        break;
                    }
                }
                ++var10_9;
                ** while (true)
            }
            ** while (!var0.get((int)var10_9))
lbl52:
            // 1 sources

            ** while (true)
        }
        var3_3[var10_9] = ChunkState.EMPTY_MASK;
        ** while (var4_4 == null)
lbl56:
        // 1 sources

        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $hk = ChunkHelper001.$h();
        $g = -360919455 + LeakestanAddon.$g ^ -57955829 * IIIllIIliIIl.ilIililIiIilil;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static /* synthetic */ int $h() {
        int n;
        block5: {
            int n2;
            block4: {
                block3: {
                    long l = -4283121754606935471L;
                    for (int i = 0; i < 16; l ^= l >>> 29, ++i) {
                        l = l * -2156795211L + (long)i;
                    }
                    n2 = (int)l;
                    int n3 = (int)(l >>> 32);
                    n = n2 * -1635525531 ^ n3 + -243287680;
                    if ((n2 * n2 + n2 & 1) != 0) break block3;
                    if ((n3 * n3 + n3 & 1) == 0) break block4;
                    n += 999;
                    break block5;
                }
                n -= 7;
                break block5;
            }
            n ^= n2;
        }
        try {
            return (ChunkHelper001.class.getDeclaredMethods().length ^ ChunkHelper001.class.getDeclaredFields().length) * -1635525531 ^ n;
        }
        catch (Throwable throwable) {
            return n;
        }
    }
}
