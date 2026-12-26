/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import leakestan.BaseSiteDetector;
import leakestan.ClusterDetector;
import leakestan.DetectHelper001;

public final class BlockEntityDetector {
    private static int[] flowTable1;
    private static final /* synthetic */ int opaqueSeed2;
    private static final /* synthetic */ int opaqueSeed3;
    private static /* synthetic */ int opaqueSeed4;
    private static /* synthetic */ long opaqueSeed5;
    private static /* synthetic */ long opaqueSeed6;
    private static /* synthetic */ String[] stringPool1;

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper1(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        block61: {
            block60: {
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                }
                var22_3 = (int)System.nanoTime();
                var19_4 = var0;
                var20_5 = var1_1;
                var21_6 = var2_2;
                var18_7 = new int[211601088 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2];
                var13_8 = System.identityHashCode(var18_7);
                var14_9 = var13_8 + (-1330332809 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                var15_10 = System.identityHashCode(var18_7) ^ (-1195604078 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                var16_11 = var15_10 + -1296887228;
                var17_12 = System.identityHashCode(var18_7) + (-1492510493 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                var3_13 = "".toCharArray();
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                if ((BlockEntityDetector.opaqueSeed2 ^ BlockEntityDetector.opaqueSeed2) != 0) {
                }
                var4_14 = var3_13.length;
                var5_15 = BlockEntityDetector.flowTable1[211601106 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (449288811 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                var10_16 = new String[BlockEntityDetector.flowTable1[3] ^ (311305733 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)];
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                var11_17 = BlockEntityDetector.flowTable1[211601104 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-1915760259 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    throw null;
                    while (true) {
                        if (((var22_3 ^ (-1102905602 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) & (211601107 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) != 0) {
                            v0 = -350502762 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                            if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                                throw null;
                            }
                            break block60;
                        }
                        v0 = 1780720672 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block60;
                        throw null;
                    }
                    while (true) {
                        var9_22 = new char[var8_21];
                        var12_23 = BlockEntityDetector.flowTable1[211601102 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (217629327 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                        if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                            throw null;
                        }
                        while (true) {
                            if (((var22_3 ^ (-329884561 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) & (211601107 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) != 0) {
                                v1 = -1853089257 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                                break block61;
                            }
                            v1 = -214701281 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                            if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                            throw null;
                        }
                        break;
                    }
                    while (true) {
                        v1 = 930113417 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
                    while (true) {
                        v1 = 1676760052 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
                    while (true) {
                        v1 = -1010333401;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
                    while (true) {
                        v1 = -1706720906 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
                    while (true) {
                        v1 = 212251091 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
                    while (true) {
                        v1 = -293991488 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        break block61;
                        break;
                    }
                    while (true) {
                        v1 = 800622506 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
lbl78:
                    // 1 sources

                    while (true) {
                        v1 = -1040359595 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
                    while (true) {
                        v1 = 350132530 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block61;
                        throw null;
                    }
                    while (true) {
                        v1 = 1427580316 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                        break block61;
                        break;
                    }
                    while (true) {
                        Arrays.fill(var3_13, (char)(BlockEntityDetector.flowTable1[211601116 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-1881891576 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)));
                        var11_18 = MethodHandles.constant(String[].class, var10_16);
                        return new ConstantCallSite(var11_18);
                    }
                }
                while (true) {
                    v0 = 375263881 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    break block60;
                    break;
                }
                while (true) {
                    v0 = 53681236 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block60;
                    throw null;
                }
lbl100:
                // 1 sources

                while (true) {
                    v0 = -1536719213 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block60;
                    throw null;
                }
lbl104:
                // 1 sources

                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl107:
                // 1 sources

                while (true) {
                    var10_16[var11_17++] = new String(var9_22);
                    Arrays.fill(var9_22, (char)(BlockEntityDetector.flowTable1[7] ^ (1566079422 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)));
                    ** continue;
                    break;
                }
lbl111:
                // 1 sources

                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl114:
                // 1 sources

                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl117:
                // 1 sources

                while (true) {
                    var9_22[var12_23] = var3_13[var5_15 + var12_23];
                    ++var12_23;
                    v2 = var17_12;
                    if (((v2 | ~v2) + (211601107 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) ^ (211601107 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) != 0) ** continue;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl124:
                // 1 sources

                while (true) {
                    var6_19 = var3_13[var5_15++];
                    var7_20 = var3_13[var5_15++];
                    var8_21 = var6_19 << (BlockEntityDetector.flowTable1[211601103 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (626228678 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) | var7_20;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl130:
                // 1 sources

                while (true) {
                    if (var12_23 >= var8_21) ** continue;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl134:
                // 1 sources

                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl137:
                // 1 sources

                while (true) {
                    var5_15 += var8_21;
                    v3 = var17_12;
                    if (v3 - v3 == 0) ** continue;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl143:
                // 1 sources

                while (true) {
                    BlockEntityDetector.v1 ^= 2032606309 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    throw null;
                }
lbl146:
                // 1 sources

                while (true) {
                    BlockEntityDetector.v2 ^= 2032606309 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    throw null;
                }
lbl149:
                // 1 sources

                while (true) {
                    if (var5_15 >= var4_14) ** continue;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl153:
                // 1 sources

                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl156:
                // 1 sources

                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
            }
            switch (v0 * -375061307 ^ (-1937425840 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) {
                case 4: {
                    ** continue;
                }
                case 0: 
                case 2: {
                    ** continue;
                }
                case 3: {
                    ** continue;
                }
                case 1: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v1 * (-829358993 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) ^ (-864718990 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) {
            case 7: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 3: 
            case 11: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ Object helper2(int n, Object object, Object[] objectArray, int n2) {
        if ((opaqueSeed3 & 0) != 0) {
        }
        switch (n ^ n2 * (flowTable1[211601108 + opaqueSeed3 ^ opaqueSeed2] ^ (1667820450 + opaqueSeed3 ^ opaqueSeed2))) {
            case -1695249682: {
                DetectHelper001.V(objectArray);
                return null;
            }
            case -968943837: {
                DetectHelper001.e(objectArray);
                return null;
            }
            case -659708024: {
                if ((opaqueSeed2 ^ opaqueSeed2) != 0) {
                }
                DetectHelper001.N(objectArray);
                return null;
            }
            case -529249508: {
                if ((opaqueSeed3 & 0) != 0) {
                }
                DetectHelper001.i();
                return null;
            }
            case -176137914: {
                if ((opaqueSeed2 ^ opaqueSeed2) != 0) {
                }
                DetectHelper001.n(objectArray);
                return null;
            }
            case -19224068: {
                BaseSiteDetector.q();
                return null;
            }
            case 2022018662: {
                ClusterDetector.S();
                return null;
            }
            default: {
                throw new IllegalArgumentException(stringPool1[flowTable1[211601107 + opaqueSeed3 ^ opaqueSeed2] ^ (909274409 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -441246540: {
                DetectHelper001.P(objectArray);
                return null;
            }
            case 347843828: {
                DetectHelper001.L(objectArray);
                return null;
            }
            case 1945335474: 
        }
        DetectHelper001.u(objectArray);
        return null;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper3(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block25: {
            block26: {
                if ((BlockEntityDetector.opaqueSeed2 ^ BlockEntityDetector.opaqueSeed2) != 0) {
                }
                var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
                var19_5 = (int)System.nanoTime();
                var14_6 = var0;
                var15_7 = var1_1;
                var16_8 = var2_2;
                var17_9 = var3_3;
                var13_10 = new int[0xC9CC6C6 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2];
                var8_11 = System.identityHashCode(var13_10);
                var9_12 = var8_11 ^ (1755660943 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                var10_13 = System.identityHashCode(var13_10) ^ (2107080637 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                var11_14 = var10_13 + (-1898031382 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                var12_15 = System.identityHashCode(var13_10) + 702123027;
                var4_16 = var3_3.toCharArray();
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                var5_17 = BlockEntityDetector.flowTable1[211601115 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-558565663 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                break block26;
                while (true) {
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(BlockEntityDetector.flowTable1[0xC9CC6CC + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-1730422765 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ (1313129570 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) & (211601107 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) != 0) {
                    v0 = -1772773819 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ var18_4;
                    break block25;
                }
                if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                }
                v0 = -539790015 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ var18_4;
                if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block25;
                throw null;
            }
            while (true) {
                v0 = -191713589 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ var18_4;
                break block25;
                break;
            }
lbl42:
            // 1 sources

            while (true) {
                v0 = -235799554 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ var18_4;
                if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block25;
                throw null;
lbl46:
                // 1 sources

                while (true) {
                    v0 = -1468675854 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ var18_4;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block25;
                    throw null;
                }
                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    }
                    v0 = -1223405649 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ var18_4;
                    break block25;
                    break;
                }
lbl56:
                // 1 sources

                while (true) {
                    v0 = -852292988 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ var18_4;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block25;
                    throw null;
lbl60:
                    // 1 sources

                    while (true) {
                        if (var5_17 >= var4_16.length) ** continue;
                        if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                        throw null;
                    }
lbl64:
                    // 1 sources

                    while (true) {
                        v1 = var5_17;
                        v2 = var4_16[v1];
                        v3 = (char)(v2 << (BlockEntityDetector.flowTable1[10] ^ (-1954443523 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) | v2 >>> (BlockEntityDetector.flowTable1[211601113 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ -478226490));
                        v4 = (char)((char)((char)((char)(-((char)((char)((char)(-((char)(-((char)(-((char)((char)(v3 << (BlockEntityDetector.flowTable1[211601112 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (1952589336 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) | v3 >>> (BlockEntityDetector.flowTable1[211601111 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-1302184244 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2))) - v1))))))) ^ (BlockEntityDetector.flowTable1[211601110 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (168172733 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2))) - (BlockEntityDetector.flowTable1[211601109 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-723982179 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2))))) ^ (BlockEntityDetector.flowTable1[211601092 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (2139534040 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2))) ^ (BlockEntityDetector.flowTable1[211601091 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (80576024 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2))) - (BlockEntityDetector.flowTable1[211601090 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-859501837 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)));
                        var4_16[v1] = (char)((char)((char)((char)((char)((char)((char)(v4 >>> (BlockEntityDetector.flowTable1[211601089 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (901176945 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) | v4 << (BlockEntityDetector.flowTable1[211601088 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-1453302611 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)))) + v1) + v1) - (BlockEntityDetector.flowTable1[211601087 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (1658426030 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2))) ^ (BlockEntityDetector.flowTable1[211601086 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (-1628082542 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2))) ^ (BlockEntityDetector.flowTable1[211601085 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2] ^ (1211753308 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)));
                        ** continue;
                        break;
                    }
                    break;
                }
lbl71:
                // 1 sources

                while (true) {
                    ++var5_17;
                    if ((var9_12 ^ var8_11 ^ (1755660943 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) ^ 1) != 0) ** continue;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
                break;
            }
lbl76:
            // 1 sources

            throw null;
        }
        switch ((v0 ^ var18_4) * (2071569529 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) ^ (1112554081 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) {
            case 2: 
            case 6: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
        }
        throw null;
    }

    static {
        stringPool1 = BlockEntityDetector.initStringPool5();
        opaqueSeed3 = -1122103709;
        opaqueSeed2 = -910502601;
        BlockEntityDetector.helper4();
    }

    /*
     * Unable to fully structure code
     */
    private static void helper4() {
        block41: {
            if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
            }
            BlockEntityDetector.flowTable1 = new int[(-1172569270 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-1172569261 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)];
            BlockEntityDetector.flowTable1[(955965806 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (-4921 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = -2003676641 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (-1911520770 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
            BlockEntityDetector.flowTable1[(-1888746570 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (-1454216699 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-469605745 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) + -675368985;
            if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                throw null;
            }
            v0 = 1139346123 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
            if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                throw null;
                while (true) {
                    v0 = 2106590578 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
                while (true) {
                    v0 = 2076100856;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
lbl20:
                // 1 sources

                while (true) {
                    v0 = 73976590;
                    break block41;
                    break;
                }
                while (true) {
                    v0 = -1299117933 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
lbl27:
                // 1 sources

                while (true) {
                    v0 = 703005309 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
lbl31:
                // 1 sources

                while (true) {
                    v0 = -745666764 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
                while (true) {
                    v0 = 397608505 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    break block41;
                    break;
                }
                while (true) {
                    v0 = -863301423 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
lbl42:
                // 1 sources

                while (true) {
                    v0 = 1801193758 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
                while (true) {
                    if ((BlockEntityDetector.opaqueSeed2 | 1) == 0) {
                    }
                    v0 = -1045101449 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
lbl53:
                // 1 sources

                while (true) {
                    v0 = -424541288 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2;
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) break block41;
                    throw null;
                }
lbl57:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(1936989635 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (75682727 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (780590008 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-180657207 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[202312730 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (202312726 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = 2083166285 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (-50225660 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl62:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(1294697146 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (1294697150 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = -917508295 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (1821062479 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[454772157 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (454772158 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (259219241 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (441206995 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl66:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(-2095415901 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (506133167 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-708172762 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-1885241355 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[1879184843 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (1879184851 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-1757684803 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * -1103341721;
                    ** continue;
                    break;
                }
lbl70:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(1041932934 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (1041932926 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-551252976 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * -1003495705;
                    return;
                }
lbl73:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(-1585229045 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * 1641386617] = (-977270548 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - 1404443589;
                    BlockEntityDetector.flowTable1[(772545269 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (772545291 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = -955962137 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (827809556 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl78:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(1769207366 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (-1702413131 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = -623798945 + (-853987510 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[(1792242331 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (201103865 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-1347621870 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (51029269 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(-2096687226 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-2096687219 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (1152817539 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (889090189 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[(81182528 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (-1321626163 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-668980151 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-254620412 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl87:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[-668968635 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (-668968628 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-379439928 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-1783177778 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[-317282640 + (506822148 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-1936997541 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-753749386 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(63316902 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (63316917 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = -204653191 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (730400389 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[1394926032 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (1394926034 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-504225061 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (1005748615 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl96:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[-403572706 + (345425016 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = 1911627350 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (-250849665 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[(-1577204892 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (-1219771083 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = 783988527 * (-1465228057 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl101:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[(-1995522662 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) - (-1995522787 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-1920599888 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (-2096452381 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[-1954069523 * (-1135804949 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-1072139222 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (1028231713 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl105:
                // 1 sources

                while (true) {
                    BlockEntityDetector.flowTable1[2038562648 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2 ^ (2038562639 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-868970965 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) * (911488601 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    BlockEntityDetector.flowTable1[(-2014882846 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) + (-35877045 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)] = (-359656220 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) + (-4905470 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2);
                    if ((BlockEntityDetector.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
            }
        }
        switch (v0 * (-577107663 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2) ^ (-739171727 + BlockEntityDetector.opaqueSeed3 ^ BlockEntityDetector.opaqueSeed2)) {
            case 3: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
        }
        throw null;
    }

    private static /* synthetic */ int $jd5af91d2(int n) {
        return (n ^ 0x12380293) + -1225521294;
    }

    private static /* synthetic */ String[] initStringPool5() {
        return new String[]{"Unknown dispatcher key"};
    }
}
