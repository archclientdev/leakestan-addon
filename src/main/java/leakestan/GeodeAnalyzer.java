/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 *  net.minecraft.class_638
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import java.util.List;
import leakestan.HoleAnalyzer;
import leakestan.PocketAnalyzer;
import leakestan.SurfaceMode;
import leakestan.WorldHelper001;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_638;

public final class GeodeAnalyzer {
    private static int[] flowTable1;
    private static final /* synthetic */ int opaqueSeed2;
    private static final /* synthetic */ int opaqueSeed3;
    private static /* synthetic */ int opaqueSeed4;
    private static /* synthetic */ String[] stringPool1;
    private static /* synthetic */ String[] stringPool2;
    private static /* synthetic */ String[] stringPool3;
    private static /* synthetic */ String[] stringPool4;

    static {
        stringPool4 = GeodeAnalyzer.initStringPool9();
        stringPool3 = GeodeAnalyzer.initStringPool8();
        stringPool2 = GeodeAnalyzer.initStringPool7();
        stringPool1 = GeodeAnalyzer.initStringPool6();
        opaqueSeed3 = 1828433213;
        opaqueSeed2 = 168671035;
        GeodeAnalyzer.helper3();
    }

    public static /* synthetic */ Object helper1(int n, Object object, Object[] objectArray, int n2) {
        if ((opaqueSeed2 ^ opaqueSeed2) != 0) {
        }
        switch (n ^ n2 * (flowTable1[-1659762178 + opaqueSeed3 ^ opaqueSeed2] ^ (-1287266109 + opaqueSeed3 ^ opaqueSeed2))) {
            case -2060799185: {
                PocketAnalyzer.P(objectArray);
                return null;
            }
            case -2022403305: {
                if ((opaqueSeed2 ^ opaqueSeed2) != 0) {
                }
                PocketAnalyzer.p(objectArray);
                return null;
            }
            case -1987765215: {
                PocketAnalyzer.x(objectArray);
                return null;
            }
            case -1889360207: {
                return SurfaceMode.values();
            }
            case -1484115870: {
                HoleAnalyzer.c(objectArray);
                return null;
            }
            case -1440793772: {
                WorldHelper001.M(objectArray);
                return null;
            }
            case -1400760071: {
                if ((opaqueSeed3 & 0) != 0) {
                }
                PocketAnalyzer.T(objectArray);
                return null;
            }
            case -629396728: {
                HoleAnalyzer.r(objectArray);
                return null;
            }
            case -449807521: {
                PocketAnalyzer.u(objectArray);
                return null;
            }
            case -263937232: {
                PocketAnalyzer.w(objectArray);
                return null;
            }
            case -259751092: {
                WorldHelper001.U(objectArray);
                return null;
            }
            case -169458078: {
                PocketAnalyzer.B(objectArray);
                return null;
            }
            case -155316594: {
                PocketAnalyzer.X();
                return null;
            }
            case -141144864: {
                PocketAnalyzer.a();
                return null;
            }
            case -3521735: {
                return HoleAnalyzer.helper2();
            }
            case 166913737: {
                PocketAnalyzer.I((class_2818)objectArray[flowTable1[-1659762179 + opaqueSeed3 ^ opaqueSeed2] ^ (83555489 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1659762180 + opaqueSeed3 ^ opaqueSeed2] ^ (-919813041 + opaqueSeed3 ^ opaqueSeed2)], (class_2338.class_2339)objectArray[flowTable1[3] ^ 0x58F9E24D], (Integer)objectArray[flowTable1[-1659762174 + opaqueSeed3 ^ opaqueSeed2] ^ (-874164357 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1659762175 + opaqueSeed3 ^ opaqueSeed2] ^ (31613728 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 223736441: {
                PocketAnalyzer.I((class_638)objectArray[flowTable1[-1659762176 + opaqueSeed3 ^ opaqueSeed2] ^ (-1447363784 + opaqueSeed3 ^ opaqueSeed2)], (class_2338)objectArray[flowTable1[-1659762177 + opaqueSeed3 ^ opaqueSeed2] ^ (-471366489 + opaqueSeed3 ^ opaqueSeed2)], (class_2338.class_2339)objectArray[flowTable1[-1659762186 + opaqueSeed3 ^ opaqueSeed2] ^ (-1571802962 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 425649949: {
                return SurfaceMode.L();
            }
            case 632591024: {
                return PocketAnalyzer.helper11();
            }
            case 892326163: {
                PocketAnalyzer.l((class_638)objectArray[flowTable1[-1659762187 + opaqueSeed3 ^ opaqueSeed2] ^ (1586906760 + opaqueSeed3 ^ opaqueSeed2)], (class_2818)objectArray[flowTable1[-1659762188 + opaqueSeed3 ^ opaqueSeed2] ^ 0xEAB4872F], (class_2338)objectArray[flowTable1[-1659762189 + opaqueSeed3 ^ opaqueSeed2] ^ (-1820746349 + opaqueSeed3 ^ opaqueSeed2)], (List)objectArray[flowTable1[-1659762182 + opaqueSeed3 ^ opaqueSeed2] ^ (1753971271 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1659762183 + opaqueSeed3 ^ opaqueSeed2] ^ (-1681079440 + opaqueSeed3 ^ opaqueSeed2)], (class_2338.class_2339)objectArray[flowTable1[-1659762184 + opaqueSeed3 ^ opaqueSeed2] ^ (-69382539 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 951186336: {
                WorldHelper001.o(objectArray);
                return null;
            }
            case 1054687016: {
                return WorldHelper001.helper3();
            }
            case 1266157717: {
                PocketAnalyzer.Q((class_2818)objectArray[flowTable1[-1659762185 + opaqueSeed3 ^ opaqueSeed2] ^ (-676147901 + opaqueSeed3 ^ opaqueSeed2)], (class_638)objectArray[flowTable1[-1659762194 + opaqueSeed3 ^ opaqueSeed2] ^ (28167687 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1659762195 + opaqueSeed3 ^ opaqueSeed2] ^ (764967602 + opaqueSeed3 ^ opaqueSeed2)], (class_2338.class_2339)objectArray[flowTable1[-1659762196 + opaqueSeed3 ^ opaqueSeed2] ^ (-1234228660 + opaqueSeed3 ^ opaqueSeed2)], (class_2338.class_2339)objectArray[flowTable1[-1659762197 + opaqueSeed3 ^ opaqueSeed2] ^ (679430891 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 1517636462: {
                WorldHelper001.R(objectArray);
                return null;
            }
            case 1519076016: {
                return SurfaceMode.valueOf((String)objectArray[flowTable1[-1659762190 + opaqueSeed3 ^ opaqueSeed2] ^ (741036611 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1610839978: {
                PocketAnalyzer.l((class_2680)objectArray[flowTable1[-1659762191 + opaqueSeed3 ^ opaqueSeed2] ^ (2067187562 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 1666932078: {
                PocketAnalyzer.V(objectArray);
                return null;
            }
            case 1868284912: {
                PocketAnalyzer.A(objectArray);
                return null;
            }
            case 1899858008: {
                WorldHelper001.F(objectArray);
                return null;
            }
            case 1992369104: {
                PocketAnalyzer.Q((class_2680)objectArray[flowTable1[-1659762192 + opaqueSeed3 ^ opaqueSeed2] ^ (133178558 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 2044805328: {
                PocketAnalyzer.q(objectArray);
                return null;
            }
            case 2052161974: {
                WorldHelper001.x(objectArray);
                return null;
            }
            default: {
                throw new IllegalArgumentException(stringPool1[flowTable1[-1659762193 + opaqueSeed3 ^ opaqueSeed2] ^ (-1191575456 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -847919692: {
                WorldHelper001.W(objectArray);
                return null;
            }
            case 595065451: {
                PocketAnalyzer.L(objectArray);
                return null;
            }
            case -1241002704: 
        }
        WorldHelper001.a(objectArray);
        return null;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper2(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        block63: {
            block62: {
                if ((GeodeAnalyzer.opaqueSeed2 ^ GeodeAnalyzer.opaqueSeed2) != 0) {
                }
                var22_3 = (int)System.nanoTime();
                var19_4 = var0;
                var20_5 = var1_1;
                var21_6 = var2_2;
                var18_7 = new int[-1659762196 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2];
                var13_8 = System.identityHashCode(var18_7);
                var14_9 = var13_8 ^ (642659946 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                if ((GeodeAnalyzer.opaqueSeed3 & 0) != 0) {
                }
                var15_10 = System.identityHashCode(var18_7) ^ (-856533573 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                var16_11 = var15_10 + (2046279806 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                var17_12 = System.identityHashCode(var18_7) + (1244586375 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                var3_13 = "".toCharArray();
                if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                }
                var4_14 = var3_13.length;
                var5_15 = GeodeAnalyzer.flowTable1[-1659762202 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ 1375148500;
                var10_16 = new String[GeodeAnalyzer.flowTable1[-1659762203 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-175280886 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)];
                if ((GeodeAnalyzer.opaqueSeed3 & 0) != 0) {
                }
                var11_17 = GeodeAnalyzer.flowTable1[-1659762204 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-2053694980 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                while (true) {
                    if (((var22_3 ^ (639641761 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) & (-1659762179 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) != 0) {
                        v0 = -1134183602 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                        break block62;
                    }
                    v0 = 2024662361 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    v0 = -281663656 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    v0 = -1995708500;
                    break block62;
                    break;
                }
                while (true) {
                    v0 = 1239247191 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block62;
                    break;
                }
                while (true) {
                    var9_22 = new char[var8_21];
                    var12_23 = GeodeAnalyzer.flowTable1[-1659762198 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (497000046 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    while (true) {
                        if (((var22_3 ^ (-1753490697 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) & (-1659762179 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) != 0) {
                            v1 = -1368426283 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                            if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                                throw null;
                            }
                            break block63;
                        }
                        v1 = -1779071719 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                        if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block63;
                        throw null;
                    }
                    break;
                }
                while (true) {
                    v1 = -1495171423 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block63;
                    break;
                }
                while (true) {
                    v1 = 440438579 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block63;
                    break;
                }
lbl69:
                // 1 sources

                while (true) {
                    v1 = -326044186 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block63;
                    break;
                }
                while (true) {
                    v1 = 1609828360 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block63;
                    throw null;
                }
lbl76:
                // 1 sources

                throw new VerifyError(GeodeAnalyzer.stringPool2[-1659762178 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2]);
                while (true) {
                    Arrays.fill(var3_13, (char)(GeodeAnalyzer.flowTable1[-1659762200 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-1932893552 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)));
                    var11_18 = MethodHandles.constant(String[].class, var10_16);
                    return new ConstantCallSite(var11_18);
                }
                while (true) {
                    v1 = 567221111 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block63;
                    break;
                }
                while (true) {
                    v1 = -675931658;
                    break block63;
                    break;
                }
                while (true) {
                    v1 = -817099206;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block63;
                    throw null;
                }
                while (true) {
                    v1 = -609903010 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block63;
                    throw null;
                }
                while (true) {
                    v1 = 848982783 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block63;
                    throw null;
                }
lbl100:
                // 2 sources

                while (true) {
                    if ((v2 ^ (-1659762179 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) != 0) ** continue;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                        throw null;
                    }
                    v1 = -736161238 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block63;
                    throw null;
                }
                throw new VerifyError(GeodeAnalyzer.stringPool3[-1659762179 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2]);
lbl109:
                // 1 sources

                while (true) {
                    var10_16[var11_17++] = new String(var9_22);
                    Arrays.fill(var9_22, (char)(GeodeAnalyzer.flowTable1[-1659762199 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-385168762 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)));
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl114:
                // 1 sources

                while (true) {
                    if (var5_15 >= var4_14) ** continue;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl118:
                // 1 sources

                while (true) {
                    if (var12_23 >= var8_21) ** continue;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl122:
                // 1 sources

                while (true) {
                    var9_22[var12_23] = var3_13[var5_15 + var12_23];
                    ++var12_23;
                    v3 = var17_12;
                    if ((v3 ^ v3) == 0) ** continue;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl129:
                // 1 sources

                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl132:
                // 1 sources

                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl135:
                // 1 sources

                while (true) {
                    var6_19 = var3_13[var5_15++];
                    var7_20 = var3_13[var5_15++];
                    var8_21 = var6_19 << (GeodeAnalyzer.flowTable1[-1659762205 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (133743209 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) | var7_20;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl141:
                // 1 sources

                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl144:
                // 1 sources

                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl147:
                // 1 sources

                while (true) {
                    v2 = -1659762179 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** GOTO lbl100
                    throw null;
                }
lbl151:
                // 1 sources

                while (true) {
                    v2 = -1659762178 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    ** continue;
                    break;
                }
lbl154:
                // 1 sources

                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl157:
                // 1 sources

                while (true) {
                    var5_15 += var8_21;
                    if (var18_7 == var18_7) ** continue;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
            }
            switch (v0 * (949869959 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) ^ (1769392686 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) {
                case 0: 
                case 3: {
                    ** continue;
                }
                case 2: {
                    ** continue;
                }
                case 1: {
                    ** continue;
                }
                case 4: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v1 * (288599543 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) ^ (-145732322 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) {
            case 5: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 3: 
            case 7: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    private static void helper3() {
        block75: {
            if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
            }
            GeodeAnalyzer.flowTable1 = new int[(-847862598 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-847862679 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)];
            GeodeAnalyzer.flowTable1[(-1808906864 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (-1847959591 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1811370984 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (621001183 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
            GeodeAnalyzer.flowTable1[(-8999820 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - 1719660131] = (-809922265 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-650115117 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
            if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
            }
            v0 = 1675124831 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
            if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                throw null;
                while (true) {
                    v0 = -2102566033 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block75;
                    break;
                }
                while (true) {
                    v0 = 1955606800 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = -1252054869 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block75;
                    break;
                }
                while (true) {
                    v0 = -1992097215 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = 1335001680;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = 904031172 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
lbl35:
                // 1 sources

                while (true) {
                    v0 = 264530361 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
lbl39:
                // 1 sources

                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed2 ^ GeodeAnalyzer.opaqueSeed2) != 0) {
                    }
                    v0 = -13526904 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed3 & 0) != 0) {
                    }
                    v0 = 623876883 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block75;
                    break;
                }
                while (true) {
                    v0 = -226605609 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = -1713978638 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = -1611135791 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block75;
                    break;
                }
                while (true) {
                    v0 = -972162724 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = 1183988981 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block75;
                    break;
                }
                while (true) {
                    v0 = -1221007796 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    break block75;
                    break;
                }
                while (true) {
                    v0 = 1394937766 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = 1236320369;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = -1434053221 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = 1516072768;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = -1889455072 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
                while (true) {
                    v0 = -940787843 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
lbl97:
                // 1 sources

                while (true) {
                    v0 = 545012330 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block75;
                    throw null;
                }
lbl101:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-230345426 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (868446373 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1778369609 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (681504066 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-283528802 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (921629760 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (362685914 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-668960935 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl106:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[1159523702 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (1159523695 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (2063948871 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (272800158 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-1559674093 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-1235139603 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1198056967 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - -1331325056;
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl111:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(2012461428 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (1375917225 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (623044764 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (1905951793 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-1854400559 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (-1802465874 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = 2025798543 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (342729329 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl115:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(621721381 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-1722255611 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = 597317197 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (-1827412449 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-138055695 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (1869265095 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (593924451 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (124077935 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl120:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[40654510 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (40654517 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1666710621 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-380358785 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(125321875 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (125321920 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-881736119 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-1567790382 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl125:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[-392565341 + (-1334839276 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-623861879 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (1376964465 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[2102739138 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (2102739124 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1761167578 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (876315834 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl130:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(1029583570 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-941247783 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (1148885064 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-1252694344 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-947224475 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-947224468 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = -1487464888 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (-507471842 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl135:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[1253365862 * (489146037 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (221954502 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-1906501370 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(1069098329 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (-430997481 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-299085437 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (-1201317775 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl140:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-590758236 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - 1137237209] = (1909712045 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (1077516786 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(2124972949 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (2124972867 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = -2124272714 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (1482186501 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl145:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-920050081 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (1558150939 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-241902064 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-422540239 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-1680220432 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (114249383 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1172725714 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-1754715757 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl150:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-2073523991 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-2073523577 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = -478011208 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (918210502 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[97472027 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (97472003 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1325174694 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-1373161689 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl154:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-495260559 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (484818117 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = -1574152567 * 892205771;
                    GeodeAnalyzer.flowTable1[(-520558362 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-520558343 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (1488495164 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (-1011415713 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl159:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(428080196 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - -1938678090] = 665103834 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (961635162 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[1398847774 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (1398847762 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1462729695 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-135169433 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl164:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(1617857799 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (1617857825 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (2118004124 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-1748051987 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-144354931 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (782455747 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (2056429870 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (1584277215 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl169:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-490405360 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-490405328 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1713483830 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (-1031864016 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[-960555986 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ 968324703] = (1608471588 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (549778205 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl174:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-791302428 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (1955968321 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = 804665805 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (869823615 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-1426163156 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (2064264008 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1296360405 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (-672576557 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl179:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(-342192340 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-1782323427 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = 2126649686 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (1440676069 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-1083947688 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-1083947648 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1113110656 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (380940903 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    ** continue;
                    break;
                }
lbl183:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[925921963 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (925921986 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-340809420 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (354627183 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-642846377 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-642846379 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = 472119264 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (682167574 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl188:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[516596420 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (516596451 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-1724809460 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-647578374 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(-1708348485 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (-1708348604 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (125541222 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) - (1238851684 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl193:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[-1819921762 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (-1819921775 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (2041393810 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (381459851 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[1210675363 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ -1087853880] = (2094817669 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (1596650871 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl198:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[23791620 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (23791620 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (-101728618 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (1796700960 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[(628025131 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (1133820599 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (443380806 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) + (1471082558 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl203:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[(956508374 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-830289063 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (592458128 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-1496034925 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    GeodeAnalyzer.flowTable1[745248750 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ (745248747 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = (823761453 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) * (-1020564889 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl208:
                // 1 sources

                while (true) {
                    GeodeAnalyzer.flowTable1[773979756 * (-947638459 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)] = 1558036060 ^ (475983006 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                    return;
                }
            }
        }
        switch (v0 * (-983424083 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) ^ (-1156876501 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) {
            case 3: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 21: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
        }
        throw null;
    }

    private static /* synthetic */ CallSite helper4(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        int n;
        if ((opaqueSeed2 | 1) == 0) {
        }
        char[] cArray = "\u0000\u0018Inconsistent flow at 322\u0000\u001aInconsistent flow at 65027\u0000\u0019Inconsistent flow at 4072".toCharArray();
        int n2 = cArray.length;
        String[] stringArray = new String[-1659762181 + opaqueSeed3 ^ opaqueSeed2];
        int n3 = -1659762178 + opaqueSeed3 ^ opaqueSeed2;
        for (int i = -1659762178 + opaqueSeed3 ^ opaqueSeed2; i < n2; i += n) {
            char c = cArray[i++];
            char c2 = cArray[i++];
            n = c << (-1659762194 + opaqueSeed3 ^ opaqueSeed2) | c2;
            char[] cArray2 = new char[n];
            for (int j = -1659762178 + opaqueSeed3 ^ opaqueSeed2; j < n; ++j) {
                cArray2[j] = cArray[i + j];
                if ((opaqueSeed2 | 1) != 0) continue;
                throw null;
            }
            if ((opaqueSeed2 | 1) == 0) {
            }
            stringArray[n3++] = new String(cArray2);
            Arrays.fill(cArray2, (char)(-1659762178 + opaqueSeed3 ^ opaqueSeed2));
            if ((opaqueSeed2 | 1) != 0) continue;
            throw null;
        }
        Arrays.fill(cArray, (char)(-1659762178 + opaqueSeed3 ^ opaqueSeed2));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper5(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block23: {
            block24: {
                if ((GeodeAnalyzer.opaqueSeed2 ^ GeodeAnalyzer.opaqueSeed2) != 0) {
                }
                var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
                var19_5 = (int)System.nanoTime();
                var14_6 = var0;
                var15_7 = var1_1;
                var16_8 = var2_2;
                var17_9 = var3_3;
                var13_10 = new int[-1659762175 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2];
                var8_11 = System.identityHashCode(var13_10);
                var9_12 = var8_11 ^ (-725893019 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                var10_13 = System.identityHashCode(var13_10) ^ (953653889 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                var11_14 = var10_13 ^ (20249217 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                var12_15 = System.identityHashCode(var13_10) + (1111077815 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                var4_16 = var3_3.toCharArray();
                if ((GeodeAnalyzer.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                if ((GeodeAnalyzer.opaqueSeed3 & 0) != 0) {
                }
                var5_17 = GeodeAnalyzer.flowTable1[-1659762201 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-430876057 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2);
                break block24;
                while (true) {
                    if ((GeodeAnalyzer.opaqueSeed3 & 0) != 0) {
                    }
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(GeodeAnalyzer.flowTable1[-1659762216 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-1274497459 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                v0 = ((var19_5 ^ (-1647212070 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) & (-1659762179 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) != 0 ? 673665488 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ var18_4 : 2038205386 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ var18_4;
                break block23;
                break;
            }
            while (true) {
                v0 = 968610882 ^ var18_4;
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block23;
                throw null;
            }
            while (true) {
                v0 = 1659121349 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ var18_4;
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block23;
                throw null;
            }
            while (true) {
                v0 = 92660939 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ var18_4;
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block23;
                throw null;
            }
            while (true) {
                v0 = -1407625017 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2 ^ var18_4;
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) break block23;
                throw null;
            }
            throw new VerifyError(GeodeAnalyzer.stringPool4[-1659762180 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2]);
lbl54:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl58:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = (char)((char)(var4_16[v1] ^ v1) + (GeodeAnalyzer.flowTable1[-1659762210 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-884287227 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)));
                v3 = (char)((char)((char)(v2 << (GeodeAnalyzer.flowTable1[-1659762211 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (1220631580 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) | v2 >>> (GeodeAnalyzer.flowTable1[-1659762212 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-106467133 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2))) - v1) + (GeodeAnalyzer.flowTable1[-1659762213 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (1194947115 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)));
                v4 = (char)(v3 << (GeodeAnalyzer.flowTable1[-1659762206 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (739724690 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) | v3 >>> (GeodeAnalyzer.flowTable1[-1659762207 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-1177160319 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)));
                v5 = (char)((char)(v4 >>> (GeodeAnalyzer.flowTable1[-1659762208 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (1236899150 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) | v4 << (GeodeAnalyzer.flowTable1[-1659762209 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (1830468237 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2))) + v1);
                v6 = (char)((char)(v5 << (GeodeAnalyzer.flowTable1[40] ^ (1325148619 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) | v5 >>> (GeodeAnalyzer.flowTable1[-1659762219 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (897879282 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2))) ^ (GeodeAnalyzer.flowTable1[-1659762220 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (2120360804 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)));
                var4_16[v1] = (char)((char)((char)(v6 >>> (GeodeAnalyzer.flowTable1[-1659762221 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (-1228579042 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) | v6 << (GeodeAnalyzer.flowTable1[-1659762214 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (1959636683 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2))) - (GeodeAnalyzer.flowTable1[-1659762215 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2] ^ (95853502 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2))) + v1);
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl68:
            // 1 sources

            while (true) {
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl71:
            // 1 sources

            while (true) {
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl74:
            // 1 sources

            while (true) {
                ++var5_17;
                v7 = var12_15;
                if ((v7 ^ v7) == 0) ** continue;
                if ((GeodeAnalyzer.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch ((v0 ^ var18_4) * (-1087444431 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2) ^ (1627546008 + GeodeAnalyzer.opaqueSeed3 ^ GeodeAnalyzer.opaqueSeed2)) {
            case 0: 
            case 2: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
        }
        throw null;
    }

    private static /* synthetic */ int $j5f064d19(int n) {
        return (n ^ 0xDC1271F6) + -473558817;
    }

    private static /* synthetic */ int $j404c707(int n) {
        return (n ^ 0x3599AE1F) + -290574123;
    }

    private static /* synthetic */ String[] initStringPool6() {
        return new String[]{"Unknown dispatcher key"};
    }

    private static /* synthetic */ String[] initStringPool7() {
        return new String[]{"Inconsistent flow at 322", "Inconsistent flow at 65027", "Inconsistent flow at 4072"};
    }

    private static /* synthetic */ String[] initStringPool8() {
        return new String[]{"Inconsistent flow at 322", "Inconsistent flow at 65027", "Inconsistent flow at 4072"};
    }

    private static /* synthetic */ String[] initStringPool9() {
        return new String[]{"Inconsistent flow at 322", "Inconsistent flow at 65027", "Inconsistent flow at 4072"};
    }
}
