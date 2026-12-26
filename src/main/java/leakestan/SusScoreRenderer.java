/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  meteordevelopment.meteorclient.renderer.Renderer3D
 *  meteordevelopment.meteorclient.utils.render.color.Color
 *  net.minecraft.class_1923
 *  net.minecraft.class_2338
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import leakestan.ChunkRegion;
import leakestan.ClusterRenderData;
import leakestan.ClusterRingRenderer;
import leakestan.MarkerDistanceRenderer;
import leakestan.MarkerGrid;
import leakestan.MarkerRenderData;
import leakestan.MarkerScreenRenderer;
import leakestan.MarkerTextRenderer;
import leakestan.TeleportMarkerRenderer;
import leakestan.internal.PoolBootstrap;
import meteordevelopment.meteorclient.renderer.Renderer3D;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.class_1923;
import net.minecraft.class_2338;

public final class SusScoreRenderer {
    private static int[] flowTable1;
    private static final /* synthetic */ int opaqueSeed2;
    private static final /* synthetic */ int opaqueSeed3;
    private static /* synthetic */ long opaqueSeed4;
    private static /* synthetic */ int opaqueSeed5;
    private static /* synthetic */ String[] stringPool1;
    private static /* synthetic */ String[] stringPool2;

    static {
        stringPool2 = SusScoreRenderer.initStringPool7();
        stringPool1 = SusScoreRenderer.initStringPool6();
        opaqueSeed3 = 571010541;
        opaqueSeed2 = 688953417;
        SusScoreRenderer.helper4();
    }

    private static /* synthetic */ CallSite helper1(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        String[] stringArray;
        char[] cArray;
        block6: {
            if ((opaqueSeed3 & 0) != 0) {
            }
            cArray = "\u0000\u001aInconsistent flow at 31791".toCharArray();
            int n = cArray.length;
            int n2 = 117942876 + opaqueSeed3 ^ opaqueSeed2;
            stringArray = new String[117942875 + opaqueSeed3 ^ opaqueSeed2];
            int n3 = 117942876 + opaqueSeed3 ^ opaqueSeed2;
            do {
                char[] cArray2;
                int n4;
                block7: {
                    if ((opaqueSeed3 & 0) != 0) {
                    }
                    if (n2 >= n) break block6;
                    char c = cArray[n2++];
                    char c2 = cArray[n2++];
                    n4 = c << (117942892 + opaqueSeed3 ^ opaqueSeed2) | c2;
                    cArray2 = new char[n4];
                    int n5 = 0;
                    do {
                        if ((opaqueSeed2 | 1) == 0) {
                        }
                        if (n5 >= n4) break block7;
                        cArray2[n5] = cArray[n2 + n5];
                        ++n5;
                    } while ((opaqueSeed2 | 1) != 0);
                    throw null;
                }
                if ((opaqueSeed3 & 0) != 0) {
                }
                stringArray[n3++] = new String(cArray2);
                Arrays.fill(cArray2, (char)(117942876 + opaqueSeed3 ^ opaqueSeed2));
                n2 += n4;
            } while ((opaqueSeed2 | 1) != 0);
            throw null;
        }
        Arrays.fill(cArray, (char)(117942876 + opaqueSeed3 ^ opaqueSeed2));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper2(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        block49: {
            block48: {
                if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                }
                var22_3 = (int)System.nanoTime();
                var19_4 = var0;
                var20_5 = var1_1;
                var21_6 = var2_2;
                var18_7 = new int[117942884 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2];
                var13_8 = System.identityHashCode(var18_7);
                var14_9 = var13_8 + (-1963674854 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                var15_10 = System.identityHashCode(var18_7) ^ (-1391936938 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                var16_11 = var15_10 + (-1270237643 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                var17_12 = System.identityHashCode(var18_7) + -940618474;
                var3_13 = "".toCharArray();
                if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                var4_14 = var3_13.length;
                var5_15 = SusScoreRenderer.flowTable1[117942929 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (318694363 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                var10_16 = new String[SusScoreRenderer.flowTable1[117942916 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1392116174 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)];
                if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                var11_17 = SusScoreRenderer.flowTable1[117942915 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1367369338 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                while (true) {
                    if (((var22_3 ^ (1643909842 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) & (117942875 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) != 0) {
                        v0 = 1595792234 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                        if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                            throw null;
                        }
                        break block48;
                    }
                    v0 = 99393764 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block48;
                    throw null;
                }
                while (true) {
                    v0 = 95383847 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block48;
                    break;
                }
                while (true) {
                    if ((SusScoreRenderer.opaqueSeed3 & 0) != 0) {
                    }
                    v0 = 1187665065 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block48;
                    throw null;
                }
                while (true) {
                    v0 = 973256680 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block48;
                    throw null;
                }
                while (true) {
                    var9_22 = new char[var8_21];
                    var12_23 = SusScoreRenderer.flowTable1[117942917 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-202665595 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    while (true) {
                        if (((var22_3 ^ (-2029279373 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) & (117942875 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) != 0) {
                            v1 = -2052739545 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                            break block49;
                        }
                        v1 = 993165099 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                        if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block49;
                        throw null;
                    }
                    break;
                }
                while (true) {
                    v1 = 135889050;
                    break block49;
                    break;
                }
lbl59:
                // 1 sources

                while (true) {
                    v1 = -894184248 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block49;
                    throw null;
                    while (true) {
                        v1 = -87000812;
                        break block49;
                        break;
                    }
                    break;
                }
lbl66:
                // 1 sources

                while (true) {
                    v1 = -1567687718 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block49;
                    throw null;
                }
                while (true) {
                    v1 = -2040826191 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block49;
                    throw null;
                }
                while (true) {
                    v1 = 770279317 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block49;
                    throw null;
                }
                while (true) {
                    Arrays.fill(var3_13, (char)(SusScoreRenderer.flowTable1[117942919 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (1454610030 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)));
                    var11_18 = MethodHandles.constant(String[].class, var10_16);
                    return new ConstantCallSite(var11_18);
                }
                while (true) {
                    v1 = 443097724 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block49;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    var9_22[var12_23] = var3_13[var5_15 + var12_23];
                    ++var12_23;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl90:
                // 1 sources

                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl93:
                // 1 sources

                while (true) {
                    if (var5_15 >= var4_14) ** continue;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl97:
                // 1 sources

                while (true) {
                    if (var12_23 >= var8_21) ** continue;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl101:
                // 1 sources

                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl104:
                // 1 sources

                while (true) {
                    var5_15 += var8_21;
                    v2 = var17_12;
                    if ((v2 ^ v2) == 0) ** continue;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl110:
                // 1 sources

                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl113:
                // 1 sources

                while (true) {
                    var10_16[var11_17++] = new String(var9_22);
                    Arrays.fill(var9_22, (char)(SusScoreRenderer.flowTable1[60] ^ (-1723170287 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)));
                    ** continue;
                    break;
                }
lbl117:
                // 1 sources

                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl120:
                // 1 sources

                while (true) {
                    var6_19 = var3_13[var5_15++];
                    var7_20 = var3_13[var5_15++];
                    var8_21 = var6_19 << (SusScoreRenderer.flowTable1[117942918 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (1700902743 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) | var7_20;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl126:
                // 1 sources

                throw null;
            }
            switch (v0 * (521941019 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) ^ (341698280 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) {
                case 1: {
                    ** continue;
                }
                case 2: 
                case 4: {
                    ** continue;
                }
                case 3: {
                    ** continue;
                }
                case 0: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v1 * (-800950929 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) ^ (351479040 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) {
            case 4: {
                ** continue;
            }
            case 1: 
            case 5: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper3(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block26: {
            if ((SusScoreRenderer.opaqueSeed2 ^ SusScoreRenderer.opaqueSeed2) != 0) {
            }
            var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
            var19_5 = (int)System.nanoTime();
            var14_6 = var0;
            var15_7 = var1_1;
            var16_8 = var2_2;
            var17_9 = var3_3;
            var13_10 = new int[117942887 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2];
            var8_11 = System.identityHashCode(var13_10);
            var9_12 = var8_11 ^ (2033566120 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
            if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                throw null;
            }
            var10_13 = System.identityHashCode(var13_10) ^ (-271751179 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
            var11_14 = var10_13 + 1112099787;
            var12_15 = System.identityHashCode(var13_10) + (1998463839 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
            var4_16 = var3_3.toCharArray();
            var5_17 = SusScoreRenderer.flowTable1[62] ^ 1193245316;
            if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                throw null;
                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 ^ SusScoreRenderer.opaqueSeed2) != 0) {
                    }
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(SusScoreRenderer.flowTable1[117942809 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-172620247 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                }
                if (((var19_5 ^ (-1879563078 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) & (117942875 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) != 0) {
                    v0 = 323467707 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ var18_4;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                        throw null;
                    }
                    break block26;
                }
                v0 = 1284411962 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ var18_4;
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block26;
                throw null;
            }
lbl42:
            // 1 sources

            while (true) {
                v0 = 411038916 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ var18_4;
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = -336613738 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ var18_4;
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = -493460467 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ var18_4;
                break block26;
                break;
            }
            while (true) {
                v0 = 1463113521 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ var18_4;
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block26;
                throw null;
            }
            throw new VerifyError(SusScoreRenderer.stringPool1[117942876 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2]);
lbl59:
            // 1 sources

            while (true) {
                ++var5_17;
                if ((System.identityHashCode(var16_8) ^ System.identityHashCode(var16_8) ^ (117942875 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) != 0) ** continue;
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl64:
            // 1 sources

            while (true) {
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl67:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = (char)(var4_16[v1] ^ (SusScoreRenderer.flowTable1[117942921 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-753797347 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)));
                v3 = (char)(v2 >>> (SusScoreRenderer.flowTable1[117942812 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-947984255 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) | v2 << (SusScoreRenderer.flowTable1[117942811 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (118495428 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)));
                v4 = (char)((char)((char)((char)((char)((char)(-((char)((char)((char)((char)(v3 << (SusScoreRenderer.flowTable1[117942814 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1017262704 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) | v3 >>> (SusScoreRenderer.flowTable1[117942813 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (496513515 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) + (SusScoreRenderer.flowTable1[117942816 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-723037280 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) ^ (SusScoreRenderer.flowTable1[117942815 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1598166893 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) - v1))) - (SusScoreRenderer.flowTable1[70] ^ (-417915435 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) + v1) - (SusScoreRenderer.flowTable1[117942817 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1994879782 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) + (SusScoreRenderer.flowTable1[117942804 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1272085693 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) - (SusScoreRenderer.flowTable1[117942803 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1309137288 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)));
                v5 = -((char)((char)(v4 << (SusScoreRenderer.flowTable1[117942806 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1150328508 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) | v4 >>> (SusScoreRenderer.flowTable1[117942805 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (509628716 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) + v1));
                var4_16[v1] = (char)((char)(v5 << (SusScoreRenderer.flowTable1[117942808 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1487310999 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) | v5 >>> (SusScoreRenderer.flowTable1[117942807 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (-1132556738 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2))) ^ (SusScoreRenderer.flowTable1[117942810 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2] ^ (138544668 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)));
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl76:
            // 1 sources

            while (true) {
                if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl79:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                ** continue;
                break;
            }
        }
        switch ((v0 ^ var18_4) * (-166404829 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) ^ -159832005) {
            case 0: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 2: 
            case 5: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    private static void helper4() {
        block103: {
            if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
            }
            SusScoreRenderer.flowTable1 = new int[-195915096 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-195915048 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)];
            SusScoreRenderer.flowTable1[(-1054765113 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1178208541 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1496904654 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1817323307 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
            SusScoreRenderer.flowTable1[(-1824180003 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * 471729805] = (1373635414 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1641238533 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
            if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                throw null;
            }
            v0 = 507254271 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
            if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                throw null;
                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                    }
                    v0 = 919793082 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 261817526 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -1090997127 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 1861837099;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = -304917757 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block103;
                    break;
                }
                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 | 1) == 0) {
                    }
                    v0 = 356432460 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    if ((SusScoreRenderer.opaqueSeed2 ^ SusScoreRenderer.opaqueSeed2) != 0) {
                    }
                    v0 = -1029998065 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 451420801 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -2101963648;
                    break block103;
                    break;
                }
lbl53:
                // 1 sources

                while (true) {
                    v0 = 998560011 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block103;
                    break;
                }
lbl56:
                // 1 sources

                while (true) {
                    v0 = -701847554;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 745578047;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 1943030141 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 388263163 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl71:
                // 1 sources

                while (true) {
                    v0 = 838428870 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 404115264 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl78:
                // 1 sources

                while (true) {
                    v0 = 826771089 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block103;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v0 = 1954683842 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -387874862 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl89:
                // 1 sources

                while (true) {
                    v0 = -903421640 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl93:
                // 1 sources

                while (true) {
                    v0 = 590280756 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -666931323 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl101:
                // 1 sources

                while (true) {
                    v0 = 887831559 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -433021555 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl109:
                // 1 sources

                while (true) {
                    v0 = -915079437 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl113:
                // 1 sources

                while (true) {
                    v0 = -561695416 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1014408016 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    break block103;
                    break;
                }
lbl120:
                // 1 sources

                while (true) {
                    v0 = -678589372 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 764031678 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 277669879 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -1041590578 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) break block103;
                    throw null;
                }
lbl136:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-511643919 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-630377146 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (550705008 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - -510129321;
                    SusScoreRenderer.flowTable1[2118336386 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (2118336374 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1648194460 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ 835108226;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl141:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(2064314919 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1088631201 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -316339059 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (589251874 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-1918818133 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-1918818101 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (441624204 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - -1901078131;
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl146:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[-634802643 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-634802644 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1218341083 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-2011318765 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(537336712 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-1679357786 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (191988769 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (123927591 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl150:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[1749197363 - (524897367 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (998946372 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-705006280 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[1672895221 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (1672895159 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (48115650 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-324340939 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl154:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(707379649 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1663296819 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -1445391468 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-30684411 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-2050936014 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-2050936015 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-898453208 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-29690441 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(1627449217 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1627449192 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-58824412 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-1109442394 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-946819179 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-946819074 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -1702996478 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-102208926 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-326139017 ^ (-1550439104 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (347473786 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (643136431 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[745678824 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (745678805 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-989163272 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1982976823 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(1668929826 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1668929921 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1113611634 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (188681503 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(1357804236 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1568917191 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1336741007 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + 347149612;
                    SusScoreRenderer.flowTable1[-2005766641 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-2005766668 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-644887240 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1248057165 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[2000169384 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ -1336832046] = (-1598273653 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1664361793 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-1697020326 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (554999386 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1800192149 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (1862870361 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[752801472 - (-473603829 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1539927108 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1527399102 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-1593179614 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (451158537 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-658432254 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (2068587949 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(1331118688 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1821823605 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1383765950 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (324542278 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-500292618 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-500292677 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (631676368 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1484813827 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-1206534368 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-979479029 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1786609453 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (511681539 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    return;
                }
lbl172:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(1067329528 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1231235649 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -176103496 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (1082687202 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(2078974009 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (2078974091 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1764266083 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (2050309787 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl176:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(1608933148 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (790081479 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 42043138 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-1038857002 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-233488324 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-233488363 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (2085160203 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (2142464334 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl181:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-1080343282 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-1080343484 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1374436016 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-1148835949 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[1707287165 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ -1361278917] = -1465373455 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (785817125 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl186:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-1739068106 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (597046951 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1445830906 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-1804813245 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(1249671654 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1602377383 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1883919999 - (845687584 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl191:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[-1071176856 + (-188787040 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -560709202 * (1303105453 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-1312027320 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-1312027312 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (664326351 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (564141593 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl196:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(1635244930 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1635244899 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (546222487 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - 243186716;
                    SusScoreRenderer.flowTable1[1941047395 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ -1129681375] = (1206219472 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1778840893 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl201:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[-1653918003 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ -1771782976] = 769755813 ^ (708050759 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[175603248 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (175603262 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1822827034 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (564688229 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl205:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-536245344 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-605775828 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 230576160 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (833383725 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-568868193 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-568868280 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -1109859619 * (-749129729 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl210:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-2070483811 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * -1744455903] = (-2024572145 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-523068799 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-724678822 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1938845589 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1387727190 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (951642988 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl215:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[-543740937 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-543740952 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (704296938 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1842982579 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-1620956644 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-1620956642 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (382515148 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1277873441 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl219:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-286706669 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + -971160089] = (-1757349454 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1877156097 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-929634182 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-929634200 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 287998331 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-382845144 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl223:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-23056965 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-1118964201 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-145023331 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (900167172 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[873750765 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (873750743 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1137635826 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (1052652134 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl228:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[551941056 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (551941063 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -373090933 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ 1641682497;
                    SusScoreRenderer.flowTable1[(-1349717845 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-1349717773 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 603524091 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-140887644 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl233:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(2028458133 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1983921241 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1986400759 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-2104521013 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-1533081921 * (-989318455 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-848703143 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-851500434 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl238:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(610562875 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - 1870526750] = -1648598237 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-2022971242 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(1428288200 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (310839289 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1067964919 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (530997471 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl243:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(1460025717 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1460025686 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -1054641625 - (-1925905928 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[43333754 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (43333761 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (419162839 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1183533305 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl248:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(1404588550 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1404588543 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1803314847 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-1399243387 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-448266852 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-448266749 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1804641027 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-1914126973 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl253:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-532661422 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-609359640 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-415491937 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-1987881214 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(2001511116 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - -1337653018] = (-402986090 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1784095293 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl258:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(730054710 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (730054797 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1183474440 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (1383803783 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-207615749 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + -1018719845] = 1384586215 * 390810545;
                    ** continue;
                    break;
                }
lbl262:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(-1019411289 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-122609889 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (95880718 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-1717014668 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(1798468166 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1798468137 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 818240751 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-984283702 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl267:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(1713269610 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1439676773 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-710907726 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-508319375 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[147882488 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (147882427 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (2009715986 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1848770582 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl272:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[2045890720 + (-1927951905 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (881186076 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * 457956313;
                    SusScoreRenderer.flowTable1[-1249692791 - (2055912841 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = 1060092512 - (1103989944 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl276:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[-1922076359 + (964110681 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (20379410 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-1143025218 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-1459189795 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-1459189795 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1531449335 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1677724797 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl281:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[-1481326683 + (1330834163 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1178395901 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-1122142522 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-1864499905 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-194054659 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-2058365429 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (0x57759759 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl285:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(439036696 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (439036779 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-2109757945 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (1687377226 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-673667205 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (1535647207 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (-1942016865 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (-88862451 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl289:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[(375158486 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) * (-1641104917 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (2139232202 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + (-1142784505 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[-59600811 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-59600766 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = (1902685728 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) - (1909746271 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    if ((SusScoreRenderer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl294:
                // 1 sources

                while (true) {
                    SusScoreRenderer.flowTable1[1247636166 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (1247636242 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)] = -729040942 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2 ^ (-186813771 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2);
                    SusScoreRenderer.flowTable1[(-832218501 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) + 646000673] = -864791512 + 118546;
                    ** continue;
                    break;
                }
            }
        }
        switch (v0 * (-2146332535 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2) ^ (-2042616348 + SusScoreRenderer.opaqueSeed3 ^ SusScoreRenderer.opaqueSeed2)) {
            case 14: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 23: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 29: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 30: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 26: {
                ** continue;
            }
            case 25: {
                ** continue;
            }
            case 28: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
            case 31: {
                ** continue;
            }
            case 21: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 27: {
                ** continue;
            }
            case 24: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ Object helper5(int n, Object object, Object[] objectArray, int n2) {
        if ((opaqueSeed2 | 1) == 0) {
        }
        switch (n ^ n2 * (flowTable1[117942876 + opaqueSeed3 ^ opaqueSeed2] ^ (114497910 + opaqueSeed3 ^ opaqueSeed2))) {
            case -2092801614: {
                MarkerScreenRenderer.H((Renderer3D)objectArray[flowTable1[117942875 + opaqueSeed3 ^ opaqueSeed2] ^ (-1000690056 + opaqueSeed3 ^ opaqueSeed2)], (Set)objectArray[flowTable1[117942878 + opaqueSeed3 ^ opaqueSeed2] ^ (-1545439253 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[117942877 + opaqueSeed3 ^ opaqueSeed2] ^ (-947381114 + opaqueSeed3 ^ opaqueSeed2)], (Color)objectArray[flowTable1[117942880 + opaqueSeed3 ^ opaqueSeed2] ^ (-253393437 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[117942879 + opaqueSeed3 ^ opaqueSeed2] ^ (461590706 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -2083958666: {
                return MarkerTextRenderer.helper9();
            }
            case -2021154261: {
                MarkerScreenRenderer.B((Renderer3D)objectArray[flowTable1[6] ^ (-1175494779 + opaqueSeed3 ^ opaqueSeed2)], (class_1923)objectArray[flowTable1[117942881 + opaqueSeed3 ^ opaqueSeed2] ^ (313417691 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[117942868 + opaqueSeed3 ^ opaqueSeed2] ^ (-786152477 + opaqueSeed3 ^ opaqueSeed2)], (Color)objectArray[flowTable1[117942867 + opaqueSeed3 ^ opaqueSeed2] ^ (-721142170 + opaqueSeed3 ^ opaqueSeed2)], (Color)objectArray[flowTable1[117942870 + opaqueSeed3 ^ opaqueSeed2] ^ (-1081449357 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1957023352: {
                if ((opaqueSeed2 | 1) == 0) {
                }
                ((TeleportMarkerRenderer)object).es();
                return null;
            }
            case -1935845810: {
                MarkerScreenRenderer.x((MarkerScreenRenderer)objectArray[flowTable1[117942869 + opaqueSeed3 ^ opaqueSeed2] ^ (1200001610 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1908399313: {
                ((TeleportMarkerRenderer)object).zb();
                return null;
            }
            case -1903258788: {
                ((MarkerScreenRenderer)object).O();
                return null;
            }
            case -1889670112: {
                ((MarkerRenderData)object).Y();
                return null;
            }
            case -1865255849: {
                if ((opaqueSeed2 | 1) == 0) {
                }
                ((MarkerGrid)object).z();
                return null;
            }
            case -1830173761: {
                if ((opaqueSeed2 ^ opaqueSeed2) != 0) {
                }
                ((MarkerDistanceRenderer)object).L();
                return null;
            }
            case -1783656685: {
                return ClusterRenderData.helper3();
            }
            case -1748303428: {
                MarkerScreenRenderer.d(objectArray);
                return null;
            }
            case -1641418792: {
                ((ClusterRenderData)object).I();
                return null;
            }
            case -1621013362: {
                return ChunkRegion.helper5();
            }
            case -1598569766: {
                MarkerTextRenderer.y(objectArray);
                return null;
            }
            case -1529501575: {
                ChunkRegion.x(objectArray);
                return null;
            }
            case -1434582604: {
                ((MarkerDistanceRenderer)object).D();
                return null;
            }
            case -1424972773: {
                TeleportMarkerRenderer.C();
                return null;
            }
            case -1412051163: {
                MarkerScreenRenderer.A();
                return null;
            }
            case -1358304066: {
                ((ClusterRenderData)object).O();
                return null;
            }
            case -1313990912: {
                ((MarkerRenderData)object).v();
                return null;
            }
            case -1243532158: {
                MarkerTextRenderer.p(objectArray);
                return null;
            }
            case -1163281682: {
                MarkerScreenRenderer.R((MarkerScreenRenderer)objectArray[flowTable1[117942873 + opaqueSeed3 ^ opaqueSeed2] ^ (128357362 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1102751788: {
                MarkerScreenRenderer.y(objectArray);
                return null;
            }
            case -1088408142: {
                ((TeleportMarkerRenderer)object).T();
                return null;
            }
            case -1019201139: {
                MarkerScreenRenderer.v(objectArray);
                return null;
            }
            case -958753262: {
                MarkerGrid.t(objectArray);
                return null;
            }
            case -931681491: {
                MarkerScreenRenderer.u(objectArray);
                return null;
            }
            case -887756032: {
                TeleportMarkerRenderer.registerSlots17((PoolBootstrap[])objectArray[flowTable1[117942892 + opaqueSeed3 ^ opaqueSeed2] ^ 0xFFC8E43]);
                return null;
            }
            case -873844246: {
                MarkerScreenRenderer.lambda$clusterBlocks$0(objectArray);
                return null;
            }
            case -870561259: {
                ((TeleportMarkerRenderer)object).e9();
                return null;
            }
            case -860329084: {
                MarkerGrid.h(objectArray);
                return null;
            }
            case -799266161: {
                ClusterRingRenderer.N();
                return null;
            }
            case -783012736: {
                MarkerScreenRenderer.V(objectArray);
                return null;
            }
            case -781084039: {
                MarkerScreenRenderer.M((Collection)objectArray[flowTable1[117942891 + opaqueSeed3 ^ opaqueSeed2] ^ (-2128929785 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -755763068: {
                ((MarkerRenderData)object).X();
                return null;
            }
            case -745184651: {
                return ClusterRingRenderer.helper3();
            }
            case -647458237: {
                MarkerScreenRenderer.lambda$buildSites$0(objectArray);
                return null;
            }
            case -639647169: {
                ((ClusterRingRenderer)object).w();
                return null;
            }
            case -630740979: {
                MarkerScreenRenderer.H((List)objectArray[flowTable1[117942894 + opaqueSeed3 ^ opaqueSeed2] ^ (1775891765 + opaqueSeed3 ^ opaqueSeed2)], (Collection)objectArray[flowTable1[117942893 + opaqueSeed3 ^ opaqueSeed2] ^ 0x80FD5F02]);
                return null;
            }
            case -608747420: {
                MarkerScreenRenderer.j(objectArray);
                return null;
            }
            case -567696804: {
                MarkerScreenRenderer.i((List)objectArray[flowTable1[0x707AA70 + opaqueSeed3 ^ opaqueSeed2] ^ (861540209 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942895 + opaqueSeed3 ^ opaqueSeed2] ^ (1211038153 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -552777468: {
                MarkerScreenRenderer.Q((MarkerScreenRenderer)objectArray[flowTable1[117942898 + opaqueSeed3 ^ opaqueSeed2] ^ (150405558 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -537871194: {
                MarkerScreenRenderer.R((class_2338)objectArray[flowTable1[117942897 + opaqueSeed3 ^ opaqueSeed2] ^ (-604328568 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942884 + opaqueSeed3 ^ opaqueSeed2] ^ (-1854594921 + opaqueSeed3 ^ opaqueSeed2)], (Map)objectArray[flowTable1[117942883 + opaqueSeed3 ^ opaqueSeed2] ^ (1208821582 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -484096839: {
                ((MarkerGrid)object).J();
                return null;
            }
            case -440898371: {
                MarkerScreenRenderer.Q((Renderer3D)objectArray[flowTable1[117942886 + opaqueSeed3 ^ opaqueSeed2] ^ (-446314394 + opaqueSeed3 ^ opaqueSeed2)], (class_1923)objectArray[flowTable1[117942885 + opaqueSeed3 ^ opaqueSeed2] ^ 0xB593B96A], (Double)objectArray[flowTable1[117942888 + opaqueSeed3 ^ opaqueSeed2] ^ (323893154 + opaqueSeed3 ^ opaqueSeed2)], (Color)objectArray[flowTable1[117942887 + opaqueSeed3 ^ opaqueSeed2] ^ (1542573849 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -430574455: {
                ((MarkerGrid)object).P();
                return null;
            }
            case -414436266: {
                MarkerScreenRenderer.o((List)objectArray[flowTable1[117942890 + opaqueSeed3 ^ opaqueSeed2] ^ (167213528 + opaqueSeed3 ^ opaqueSeed2)], (Collection)objectArray[flowTable1[117942889 + opaqueSeed3 ^ opaqueSeed2] ^ 0x12F166EF]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -393087930: {
                MarkerTextRenderer.g(objectArray);
                return null;
            }
            case -319854272: {
                ClusterRenderData.x();
                return null;
            }
            case -247605528: {
                TeleportMarkerRenderer.V(objectArray);
                return null;
            }
            case -241263737: {
                MarkerScreenRenderer.x((List)objectArray[flowTable1[117942908 + opaqueSeed3 ^ opaqueSeed2] ^ (-1920811779 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -236269749: {
                MarkerScreenRenderer.B((Set)objectArray[flowTable1[117942907 + opaqueSeed3 ^ opaqueSeed2] ^ (-237210555 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942910 + opaqueSeed3 ^ opaqueSeed2] ^ (1714993829 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -227988221: {
                MarkerGrid.x();
                return null;
            }
            case -194361493: {
                ((TeleportMarkerRenderer)object).p();
                return null;
            }
            case -124666916: {
                ((MarkerRenderData)object).E();
                return null;
            }
            case -96209614: {
                return TeleportMarkerRenderer.helper5();
            }
            case -87406249: {
                MarkerTextRenderer.f(objectArray);
                return null;
            }
            case 23771382: {
                MarkerScreenRenderer.g((MarkerScreenRenderer)objectArray[flowTable1[117942909 + opaqueSeed3 ^ opaqueSeed2] ^ (1716614637 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942912 + opaqueSeed3 ^ opaqueSeed2] ^ (1091330896 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 54566968: {
                ((ClusterRingRenderer)object).c();
                return null;
            }
            case 94737248: {
                ((MarkerDistanceRenderer)object).s();
                return null;
            }
            case 122168530: {
                return MarkerScreenRenderer.helper5();
            }
            case 175533430: {
                ClusterRenderData.p();
                return null;
            }
            case 176576964: {
                MarkerScreenRenderer.K((Integer)objectArray[flowTable1[117942911 + opaqueSeed3 ^ opaqueSeed2] ^ (-434990308 + opaqueSeed3 ^ opaqueSeed2)], (Object[])objectArray[flowTable1[117942914 + opaqueSeed3 ^ opaqueSeed2] ^ (1752623959 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 203548298: {
                MarkerScreenRenderer.i((Collection)objectArray[flowTable1[117942913 + opaqueSeed3 ^ opaqueSeed2] ^ 0xE7202C4E], (Integer)objectArray[flowTable1[117942900 + opaqueSeed3 ^ opaqueSeed2] ^ (1420384324 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942899 + opaqueSeed3 ^ opaqueSeed2] ^ (1818072574 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 318100396: {
                ((ClusterRenderData)object).R();
                return null;
            }
            case 336455874: {
                MarkerScreenRenderer.Z(objectArray);
                return null;
            }
            case 398996347: {
                MarkerTextRenderer.N(objectArray);
                return null;
            }
            case 431164116: {
                ((MarkerScreenRenderer)object).l();
                return null;
            }
            case 525194509: {
                return MarkerGrid.helper15();
            }
            case 576886980: {
                ((MarkerScreenRenderer)object).u();
                return null;
            }
            case 591686153: {
                return MarkerDistanceRenderer.helper6();
            }
            case 611018142: {
                MarkerScreenRenderer.X((Collection)objectArray[flowTable1[0x707AA77 + opaqueSeed3 ^ opaqueSeed2] ^ (-1267011959 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[0x707AA7A + opaqueSeed3 ^ opaqueSeed2] ^ (1991906134 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 621628774: {
                MarkerScreenRenderer.D(objectArray);
                return null;
            }
            case 632807997: {
                ((MarkerDistanceRenderer)object).m();
                return null;
            }
            case 667247218: {
                MarkerScreenRenderer.M((class_2338)objectArray[flowTable1[117942905 + opaqueSeed3 ^ opaqueSeed2] ^ (133696956 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942924 + opaqueSeed3 ^ opaqueSeed2] ^ (1044226120 + opaqueSeed3 ^ opaqueSeed2)], (Map)objectArray[flowTable1[49] ^ (-1245960552 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942926 + opaqueSeed3 ^ opaqueSeed2] ^ (-284431286 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 670539969: {
                ((TeleportMarkerRenderer)object).AE();
                return null;
            }
            case 704317020: {
                ((TeleportMarkerRenderer)object).N();
                return null;
            }
            case 779041024: {
                ((MarkerRenderData)object).a();
                return null;
            }
            case 1220560886: {
                MarkerScreenRenderer.g((Collection)objectArray[flowTable1[117942925 + opaqueSeed3 ^ opaqueSeed2] ^ (1070889380 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 1237444456: {
                ((MarkerScreenRenderer)object).o((Integer)objectArray[flowTable1[117942928 + opaqueSeed3 ^ opaqueSeed2] ^ 0x7518A16A]);
                return null;
            }
            case 1369533396: {
                return TeleportMarkerRenderer.slotsArray1();
            }
            case 1426324790: {
                ((ClusterRingRenderer)object).k();
                return null;
            }
            case 1516905606: {
                ((MarkerScreenRenderer)object).K((class_1923)objectArray[flowTable1[117942927 + opaqueSeed3 ^ opaqueSeed2] ^ 0xF99D0743]);
                return null;
            }
            case 1562956943: {
                TeleportMarkerRenderer.M();
                return null;
            }
            case 1572921408: {
                MarkerTextRenderer.C(objectArray);
                return null;
            }
            case 1607198316: {
                MarkerScreenRenderer.m(objectArray);
                return null;
            }
            case 1618882943: {
                ((ClusterRenderData)object).G();
                return null;
            }
            case 1643652941: {
                ((MarkerRenderData)object).Q();
                return null;
            }
            case 1654113731: {
                ((MarkerGrid)object).b();
                return null;
            }
            case 1789393617: {
                MarkerScreenRenderer.J(objectArray);
                return null;
            }
            case 1833965397: {
                ChunkRegion.d();
                return null;
            }
            case 1907121969: {
                MarkerScreenRenderer.F();
                return null;
            }
            case 1948366693: {
                ((ClusterRingRenderer)object).f();
                return null;
            }
            case 1966619193: {
                ((MarkerRenderData)object).H();
                return null;
            }
            case 1983757548: {
                ((MarkerScreenRenderer)object).V();
                return null;
            }
            case 2081131216: {
                ((MarkerGrid)object).u();
                return null;
            }
            case 2085402062: {
                TeleportMarkerRenderer.e();
                return null;
            }
            case 2123431923: {
                return MarkerRenderData.helper9();
            }
            default: {
                throw new IllegalArgumentException(stringPool2[flowTable1[54] ^ (-1528338038 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -497064550: {
                ((TeleportMarkerRenderer)object).e_();
                return null;
            }
            case -1245842788: {
                MarkerScreenRenderer.H((MarkerScreenRenderer)objectArray[flowTable1[117942872 + opaqueSeed3 ^ opaqueSeed2] ^ (-1820856802 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942871 + opaqueSeed3 ^ opaqueSeed2] ^ (1376773644 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[117942874 + opaqueSeed3 ^ opaqueSeed2] ^ (-1895124250 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 608034660: 
        }
        ((MarkerScreenRenderer)object).X((Renderer3D)objectArray[flowTable1[117942902 + opaqueSeed3 ^ opaqueSeed2] ^ (847125509 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[117942901 + opaqueSeed3 ^ opaqueSeed2] ^ (-444918390 + opaqueSeed3 ^ opaqueSeed2)], (Color)objectArray[flowTable1[117942904 + opaqueSeed3 ^ opaqueSeed2] ^ (2117067316 + opaqueSeed3 ^ opaqueSeed2)]);
        if ((opaqueSeed2 | 1) == 0) {
            throw null;
        }
        return null;
    }

    private static /* synthetic */ int $jac22dc99(int n) {
        return (n ^ 0xE03EFB6D) + 1751684018;
    }

    private static /* synthetic */ int $jcc55e47f(int n) {
        return (n ^ 0xB340F067) + 190641241;
    }

    private static /* synthetic */ String[] initStringPool6() {
        return new String[]{"Inconsistent flow at 31791"};
    }

    private static /* synthetic */ String[] initStringPool7() {
        return new String[]{"Unknown dispatcher key"};
    }
}
