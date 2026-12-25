/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  meteordevelopment.meteorclient.MeteorClient
 *  meteordevelopment.meteorclient.events.world.TickEvent$Pre
 *  meteordevelopment.meteorclient.systems.modules.Modules
 *  meteordevelopment.orbit.EventHandler
 *  net.minecraft.class_1923
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 */
package leakestan.chunk;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.HashSet;
import java.util.Set;
import leakestan.modules.LightChunkModule;
import leakestan.render.TeleportMarkerRenderer;
import leakestan.render.ClusterRingRenderer;
import leakestan.chunk.ChunkAlertRegistry$Pending;
import leakestan.chunk.ChunkAlertRegistry$LightKind;
import leakestan.chunk.ChunkPacketClassifier;
import leakestan.chunk.ChunkHelper001;
import leakestan.chunk.ChunkState;
import leakestan.chunk.ChunkHelper002;
import leakestan.chunk.ChunkEventQueue;
import leakestan.chunk.ChunkEventQueue$Arrival;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1923;
import net.minecraft.class_310;
import net.minecraft.class_638;

/*
 * Exception performing whole class analysis ignored.
 */
public class ChunkAlertRegistry {
    public static ChunkAlertRegistry INSTANCE;
    public static Long2ObjectOpenHashMap SNAPSHOTS;
    public static LongOpenHashSet ALERTED;
    public static Set ALERTED_SECTIONS;
    public static int DETECTION_CUTOFF_Y;
    public static int MAX_DRAIN_PER_TICK;
    public class_638 lastWorld;
    public static /* synthetic */ int $g;

    public static void register() {
        MeteorClient.EVENT_BUS.subscribe((Object)INSTANCE);
    }

    public static boolean hasAlertedChunks() {
        return !ALERTED.isEmpty();
    }

    public static LongIterator alertedChunkIterator() {
        return ALERTED.iterator();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static float requiredFarPlaneDistance(double d, double d2, float f) {
        double d3 = f;
        LongIterator longIterator = ALERTED.iterator();
        while (longIterator.hasNext()) {
            class_1923 class_19232 = new class_1923(longIterator.nextLong());
            double d4 = (double)(class_19232.field_9181 << 4) + 8.0;
            double d5 = (double)(class_19232.field_9180 << 4) + 8.0;
            d3 = Math.max(d3, Math.hypot(d4 - d, d5 - d2) + 128.0);
        }
        return (float)Math.min(d3, 3.0E7);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void resetBaseline() {
        ALERTED.clear();
        ALERTED_SECTIONS.clear();
    }

    /*
     * Enabled aggressive block sorting
     */
    @EventHandler
    public void onTickPre(TickEvent.Pre pre) {
        class_310 class_3102 = class_310.method_1551();
        class_638 class_6382 = class_3102.field_1687;
        if (class_6382 != this.lastWorld) {
            SNAPSHOTS.clear();
            ALERTED.clear();
            ALERTED_SECTIONS.clear();
            ChunkEventQueue.QUEUE.clear();
            this.lastWorld = class_6382;
        }
        if (class_6382 == null) return;
        int n = class_6382.method_32890();
        int n2 = class_6382.method_32891();
        int n3 = 0;
        do {
            ChunkEventQueue$IiIliIlIi iliIliIiIl$IiIliIlIi;
            if ((iliIliIiIl$IiIliIlIi = (ChunkEventQueue$IiIliIlIi)ChunkEventQueue.QUEUE.poll()) == null) return;
            ChunkAlertRegistry.ingest(iliIliIiIl$IiIliIlIi, n, n2);
        } while (++n3 < 4096);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ingest(ChunkEventQueue$IiIliIlIi iliIliIiIl$IiIliIlIi, int n, int n2) {
        long l = class_1923.method_8331((int)iliIliIiIl$IiIliIlIi.chunkX(), (int)iliIliIiIl$IiIliIlIi.chunkZ());
        ChunkHelper002 ilIlliIlIi = (ChunkHelper002)SNAPSHOTS.get(l);
        if (ilIlliIlIi == null || ilIlliIlIi.sectionCount != n || ilIlliIlIi.bottomSectionY != n2) {
            ilIlliIlIi = new ChunkHelper002(iliIliIiIl$IiIliIlIi.chunkX(), iliIliIiIl$IiIliIlIi.chunkZ(), n, n2);
            SNAPSHOTS.put(l, (Object)ilIlliIlIi);
        }
        try {
            ChunkHelper001.apply(iliIliIiIl$IiIliIlIi.data(), ilIlliIlIi, iliIliIiIl$IiIliIlIi.arrivalNanos());
        }
        catch (Throwable throwable) {}
        ChunkAlertRegistry.maybeAlert(iliIliIiIl$IiIliIlIi.chunkX(), iliIliIiIl$IiIliIlIi.chunkZ(), l, ilIlliIlIi, iliIliIiIl$IiIliIlIi.arrivalNanos());
        return;
        int n3 = iliIliIiIl$IiIliIlIi.chunkZ();
        int n4 = iliIliIiIl$IiIliIlIi.chunkX();
        MeteorClient.LOG.error("[C" + n4 + "," + n3, throwable);
    }

    /*
     * Unable to fully structure code
     */
    public static void maybeAlert(int var0, int var1_1, long var2_2, ChunkHelper002 var4_3, long var5_4) {
        block14: {
            block15: {
                block10: {
                    block9: {
                        block12: {
                            block8: {
                                block13: {
                                    block11: {
                                        block7: {
                                            break block11;
lbl1:
                                            // 1 sources

                                            while (true) {
                                                var9_7 = 1;
                                                break block7;
                                                break;
                                            }
lbl4:
                                            // 1 sources

                                            while (var4_3.skyUpdatedNanos[var9_7] == var5_4) {
                                                break block8;
                                            }
                                            break block12;
                                        }
lbl8:
                                        // 2 sources

                                        while (true) {
                                            if (var9_7 >= var8_6) break block9;
                                            break block10;
                                            break;
                                        }
                                    }
                                    var7_5 = (IlIillIiilIi)Modules.get().get(IlIillIiilIi.class);
                                    break block13;
lbl14:
                                    // 1 sources

                                    while (true) {
                                        var8_6 = var4_3.sectionCount + 1;
                                        ** continue;
                                        break;
                                    }
lbl17:
                                    // 1 sources

                                    while (var10_8 < 1) {
                                        ** GOTO lbl4
                                    }
                                    break block14;
                                }
                                if (var7_5 == null) break block9;
                                break block15;
                            }
                            ChunkAlertRegistry.inspectTrack(var7_5, ChunkAlertRegistry$IliIlIliIi.SKY, var0, var1_1, var2_2, var10_8, var4_3.sky[var9_7], var4_3.skyValues[var9_7]);
                        }
                        if (var4_3.blockUpdatedNanos[var9_7] == var5_4) {
                            ChunkAlertRegistry.inspectTrack(var7_5, ChunkAlertRegistry$IliIlIliIi.BLOCK, var0, var1_1, var2_2, var10_8, var4_3.block[var9_7], var4_3.blockValues[var9_7]);
                        }
                        break block14;
                    }
lbl30:
                    // 2 sources

                    return;
                }
                var10_8 = (var4_3.bottomSectionY + var9_7 - 1) * 16;
                ** GOTO lbl17
            }
            ** while (!var7_5.isActive())
lbl37:
            // 1 sources

            ** while (true)
        }
        ++var9_7;
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void inspectTrack(IlIillIiilIi ilIillIiilIi, ChunkAlertRegistry$IliIlIliIi iIliIlIiIl$IliIlIliIi, int n, int n2, long l, int n3, ChunkState ilIiiIliIl, ChunkPacketClassifier iiIlIiIlIi) {
        if (iiIlIiIlIi == null) return;
        if (ilIiiIliIl == ChunkState.UNKNOWN) return;
        if (ilIiiIliIl == ChunkState.MISSING) return;
        if (ilIiiIliIl == ChunkState.EMPTY_MASK) return;
        if (ilIiiIliIl == ChunkState.NORMAL) return;
        if (!ALERTED_SECTIONS.add(new ChunkAlertRegistry$IlIiIliIl(l, n3, iIliIlIiIl$IliIlIliIi))) return;
        if (!ALERTED.add(l)) return;
        ilIillIiilIi.B(n, n2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        MAX_DRAIN_PER_TICK = 4096;
        DETECTION_CUTOFF_Y = 1;
        $g = IliIlllilIi.IiIiliIiiiIi * -27071433 ^ lIiiIiIlilli.lIilllliIillll + 694779115;
        INSTANCE = new ChunkAlertRegistry();
        SNAPSHOTS = new Long2ObjectOpenHashMap();
        ALERTED = new LongOpenHashSet();
        ALERTED_SECTIONS = new HashSet();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Object $d(int n, Object[] objectArray) {
        switch ((n ^ 0x479DA51F) + 471676412 + 2006913949 + 1204469731 - 830034165 + 874246185) {
            case 633818575: {
                break;
            }
            default: {
                return null;
            }
        }
        ChunkAlertRegistry.ingest((ChunkEventQueue$IiIliIlIi)objectArray[0], (Integer)objectArray[1], (Integer)objectArray[2]);
        return null;
    }
}
