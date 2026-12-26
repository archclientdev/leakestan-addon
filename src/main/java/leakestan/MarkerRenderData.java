/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.Set;
import leakestan.ChunkRegion;
import leakestan.MarkerDistanceRenderer;
import leakestan.SusScoreRenderer;

/*
 * Exception performing whole class analysis ignored.
 */
public class MarkerRenderData
extends Record {
    public Set state1;
    public double state2;
    public double state3;
    public static ThreadLocal threadState4;
    public double state5;
    public static /* synthetic */ int state6;
    private static int[] flowTable7;
    public double state8;
    public double state9;
    public double state10;
    private static final /* synthetic */ int opaqueSeed11;
    private static final /* synthetic */ int opaqueSeed12;
    private static /* synthetic */ int opaqueSeed13;
    private static /* synthetic */ int opaqueSeed14;
    private static /* synthetic */ String[] stringPool1;
    private static /* synthetic */ String[] stringPool2;
    private static /* synthetic */ String[] stringPool3;
    private static /* synthetic */ String[] stringPool4;

    public static /* synthetic */ double helper1(MarkerRenderData markerRenderData) {
        if ((opaqueSeed11 | 1) == 0) {
        }
        return markerRenderData.state5;
    }

    /*
     * Unable to fully structure code
     */
    public void Y() {
        block40: {
            block41: {
                if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
                }
                var8_1 = (int)System.nanoTime();
                var7_2 = new int[-2035805581 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11];
                var2_3 = System.identityHashCode(var7_2);
                var3_4 = var2_3 + (241015148 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                var4_5 = System.identityHashCode(var7_2) ^ (1955092651 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                var5_6 = var4_5 + (-2029193854 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                var6_7 = System.identityHashCode(var7_2) + (513060437 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if (var5_6 - var4_5 - (-2029193854 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) == 0) break block41;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
                v0 = -1975767805 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                    while (true) {
                        if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
                        }
                        if (((var8_1 ^ (989511166 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) & (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) {
                            v0 = -1799708552;
                            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                                throw null;
                            }
                        } else {
                            v0 = 349601866 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        }
                        break block40;
                        break;
                    }
                }
                break block40;
            }
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
            }
            v0 = -840676018 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block40;
            throw null;
            while (true) {
                v0 = -248553457 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block40;
                throw null;
            }
            return;
            while (true) {
                v0 = 1650259404 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block40;
                break;
            }
            while (true) {
                v0 = -1408811068 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block40;
                break;
            }
            while (true) {
                v0 = 319581065 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block40;
                throw null;
            }
            while (true) {
                v0 = 1050268427 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block40;
                break;
            }
lbl55:
            // 2 sources

            while (true) {
                if ((v1 ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) ** continue;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
                v0 = -1541338995 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block40;
                throw null;
            }
            while (true) {
                v0 = 1719134786 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block40;
                throw null;
            }
lbl66:
            // 1 sources

            while (true) {
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl69:
            // 1 sources

            while (true) {
                MarkerRenderData.v1 ^= 1613685833 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                throw null;
            }
lbl72:
            // 1 sources

            while (true) {
                v1 = -2035805576 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl55
                throw null;
            }
lbl76:
            // 1 sources

            while (true) {
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl79:
            // 1 sources

            while (true) {
                v1 = -2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl83:
            // 1 sources

            while (true) {
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl86:
            // 1 sources

            while (true) {
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl89:
            // 1 sources

            while (true) {
                if (var7_2 == var7_2) ** continue;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl93:
            // 1 sources

            throw null;
lbl95:
            // 1 sources

            while (true) {
                var1_8 = MarkerRenderData.helper1(this);
                ((Object[])SusScoreRenderer.helper5((int)(MarkerRenderData.flowTable7[-2035805585 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-619307614 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)), null, null, (int)(MarkerRenderData.flowTable7[-2035805586 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-143166504 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))))[MarkerRenderData.flowTable7[-2035805587 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-454120338 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (MarkerRenderData.flowTable7[-2035805588 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (304572677 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (MarkerRenderData.flowTable7[29] ^ (1737361881 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))] = var1_8;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch (v0 * (1643161399 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (569051340 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) {
            case 6: {
                ** continue;
            }
            case 2: 
            case 4: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 0: {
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

    /*
     * Unable to fully structure code
     */
    private static void helper2() {
        block63: {
            if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
            }
            MarkerRenderData.flowTable7 = new int[(595250237 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + 1556887643];
            MarkerRenderData.flowTable7[(1270212121 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (913873629 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-421219074 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-1178698114 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            MarkerRenderData.flowTable7[(-1377169035 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + -692191469] = -604335401 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (1605952713 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            v0 = -1065162937 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            break block63;
            while (true) {
                v0 = -673536574 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
lbl15:
            // 1 sources

            while (true) {
                v0 = -1404278703 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
lbl19:
            // 1 sources

            while (true) {
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                }
                v0 = -156015027 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
            while (true) {
                if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
                }
                v0 = 83710967 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
            while (true) {
                if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
                }
                v0 = 474672192 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
lbl40:
            // 1 sources

            while (true) {
                v0 = 620061866;
                break block63;
                break;
            }
            while (true) {
                v0 = 236219658 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
            while (true) {
                v0 = 1198352933 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block63;
                break;
            }
            while (true) {
                v0 = 2115158249 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block63;
                break;
            }
lbl53:
            // 1 sources

            while (true) {
                v0 = 1742488035 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block63;
                break;
            }
            while (true) {
                v0 = 619457461 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
            while (true) {
                v0 = 966965947 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block63;
                break;
            }
            while (true) {
                v0 = -2035023762 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
            while (true) {
                v0 = -868007905 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
            while (true) {
                v0 = -1788182636 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block63;
                break;
            }
lbl74:
            // 1 sources

            while (true) {
                v0 = -911989028 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
lbl78:
            // 1 sources

            while (true) {
                v0 = 772482296 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
lbl82:
            // 1 sources

            while (true) {
                v0 = 1887140646 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block63;
                throw null;
            }
lbl86:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(-469471395 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (-1123767345 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -901197311 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (1343866902 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(1916795719 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (1916795733 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -1906899216 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (143259036 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                ** continue;
                break;
            }
lbl90:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[837072348 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ -1387942539] = (1208442834 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (547273517 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(-1698906158 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (1276786434 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-2081631604 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (-1746165127 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl95:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(-1499356698 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (1170292627 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-1999121348 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (339503281 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[-113784804 ^ (1568070253 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = 202256916 * (-1131248929 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl100:
            // 1 sources

            return;
lbl102:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[-1608815145 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (-1608815137 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -1455530543 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (1366382597 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(-2145670018 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (1723549811 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-248468599 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (508094466 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                ** continue;
                break;
            }
lbl106:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[-221660273 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (-221660304 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-1128688853 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (1437094857 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[1855899260 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (1855899289 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -2116053306 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (1789219168 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                ** continue;
                break;
            }
lbl110:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[851592071 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (851592090 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = 1460196654 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (-614385987 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(886393457 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-1308513202 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -140214992 + (774337288 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl115:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(1155931963 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (1155931933 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -97860208 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (-1948525085 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(1285972122 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (1285972128 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -290559516 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (-967097104 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                ** continue;
                break;
            }
lbl119:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(148684185 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-570803929 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-1079029913 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-440097967 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[-1130844736 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (-1130844746 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (534539775 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-615339816 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl124:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[-2078848311 * (-222283373 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = 394722454 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (1830578961 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[69377130 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (69377146 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (120432159 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-2047313587 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl129:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(-994648746 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (-994648789 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (1483701435 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-1630024977 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(987103671 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-1409223383 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (1240987804 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (172710438 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl134:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(-268219331 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (1233030757 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (1659342742 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (961845319 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(1913536068 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (1913536096 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-1804234080 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (65810143 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl139:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[2070044432 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (2070044434 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (909572919 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (246955245 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(-270852226 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - 1867723506] = -1800778119 - (-1943115758 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                ** continue;
                break;
            }
lbl143:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(925567165 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (925567105 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -933970624 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (1395193967 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(-106067339 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * (1944681077 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (2121478954 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (-503451682 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                ** continue;
                break;
            }
lbl147:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(-908009832 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (-908009876 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = -1779987086 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ 1835270142;
                MarkerRenderData.flowTable7[(-1820071456 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (-1820071500 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-1177677276 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - 1750593041;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl152:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[-675818812 - (938918198 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (108638766 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (1948091730 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(1593585670 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (1593585645 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-980080860 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (1139370063 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                ** continue;
                break;
            }
lbl156:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[(1033155410 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - -652894007] = (1377261108 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (135907124 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[-1858533615 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (-1858533612 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = 224835346 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (2038121698 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl161:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[-842416925 + (-1804185722 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-606498328 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (-86540143 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(-659373254 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - (-659373259 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-309859805 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) * -355034521;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
lbl166:
            // 1 sources

            while (true) {
                MarkerRenderData.flowTable7[208906426 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11 ^ (208906412 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-215993172 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-1275008521 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                MarkerRenderData.flowTable7[(1919983225 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (1952863868 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)] = (-265762585 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (-699367283 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch (v0 * (-1184023697 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-268596995 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) {
            case 11: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ ThreadLocal helper3() {
        if ((opaqueSeed11 | 1) == 0) {
        }
        return threadState4;
    }

    private static /* synthetic */ CallSite helper4(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        String[] stringArray;
        char[] cArray;
        block5: {
            if ((opaqueSeed11 ^ opaqueSeed11) != 0) {
            }
            cArray = "\u0000\u0019Inconsistent flow at 9362\u0000\u001aInconsistent flow at 55465\u0000\u001aInconsistent flow at 31800\u0000\u001aInconsistent flow at 46881".toCharArray();
            int n = cArray.length;
            int n2 = 0;
            stringArray = new String[-2035805580 + opaqueSeed12 ^ opaqueSeed11];
            int n3 = -2035805576 + opaqueSeed12 ^ opaqueSeed11;
            do {
                if ((opaqueSeed11 | 1) == 0) {
                }
                if (n2 >= n) break block5;
                char c = cArray[n2++];
                char c2 = cArray[n2++];
                int n4 = c << (-2035805592 + opaqueSeed12 ^ opaqueSeed11) | c2;
                char[] cArray2 = new char[n4];
                for (int i = -2035805576 + opaqueSeed12 ^ opaqueSeed11; i < n4; ++i) {
                    cArray2[i] = cArray[n2 + i];
                }
                stringArray[n3++] = new String(cArray2);
                Arrays.fill(cArray2, (char)(-2035805576 + opaqueSeed12 ^ opaqueSeed11));
                n2 += n4;
            } while ((opaqueSeed11 | 1) != 0);
            throw null;
        }
        if ((opaqueSeed11 ^ opaqueSeed11) != 0) {
        }
        Arrays.fill(cArray, (char)(-2035805576 + opaqueSeed12 ^ opaqueSeed11));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    public static /* synthetic */ Set helper5(MarkerRenderData markerRenderData) {
        if ((opaqueSeed12 & 0) != 0) {
        }
        return markerRenderData.state1;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public String toString() {
        if ((opaqueSeed12 & 0) != 0) {
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{MarkerRenderData.class, "x;q;h;v;a;y;e", "v2", "v3", "v4", "v5", "v6", "v7", "v8"}, this);
    }

    /*
     * Unable to fully structure code
     */
    public void E() {
        block31: {
            if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-2035805593 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (-1484346605 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var4_5 = System.identityHashCode(var7_2) ^ (399951111 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var5_6 = var4_5 + (-156360901 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            v0 = var6_7 = System.identityHashCode(var7_2) + (135376242 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if (v0 - v0 != 0) {
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                }
                v1 = 218094831 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                        }
                        if (((var8_1 ^ (-1873949382 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) & (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) {
                            v1 = 1590636060 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                                throw null;
                            }
                        } else {
                            v1 = 795577029 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        }
                        break;
                    }
                }
            } else {
                v1 = 796324432 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                    while (true) {
                        v1 = -2093364238 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block31;
                        throw null;
                    }
lbl39:
                    // 1 sources

                    return;
                    while (true) {
                        v1 = 1099018981;
                        break block31;
                        break;
                    }
                    while (true) {
                        v1 = -392872183 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block31;
                        throw null;
                    }
                    throw new VerifyError(MarkerRenderData.stringPool1[-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11]);
lbl50:
                    // 1 sources

                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl53:
                    // 1 sources

                    while (true) {
                        var1_8 = MarkerRenderData.helper5(this);
                        ((Object[])SusScoreRenderer.helper5((int)(MarkerRenderData.flowTable7[-2035805590 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (1499692572 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)), null, null, (int)(MarkerRenderData.flowTable7[31] ^ (-188571044 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))))[MarkerRenderData.flowTable7[-2035805544 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-1335508405 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (MarkerRenderData.flowTable7[-2035805545 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (1538245930 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (MarkerRenderData.flowTable7[-2035805546 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-2091016961 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))] = var1_8;
                        ** continue;
                        break;
                    }
lbl57:
                    // 1 sources

                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl60:
                    // 1 sources

                    while (true) {
                        if ((var5_6 - var4_5 - (-156360901 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) ** continue;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl64:
                    // 1 sources

                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl67:
                    // 1 sources

                    throw null;
                }
            }
        }
        switch (v1 * -364835611 ^ (-333721301 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) {
            case 5: {
                ** continue;
            }
            case 3: {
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
            case 1: 
            case 2: {
                ** continue;
            }
        }
        throw null;
    }

    @Override
    public boolean equals(Object object) {
        if ((opaqueSeed12 & 0) != 0) {
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed12 & 0) != 0) {
        }
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{MarkerRenderData.class, "x;q;h;v;a;y;e", "v2", "v3", "v4", "v5", "v6", "v7", "v8"}, this, object);
    }

    public static /* synthetic */ double helper6(MarkerRenderData markerRenderData) {
        if ((opaqueSeed11 ^ opaqueSeed11) != 0) {
        }
        return markerRenderData.state3;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void H() {
        block31: {
            if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-2035805590 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 + (1348351699 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var4_5 = System.identityHashCode(var7_2) ^ (-335537028 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var5_6 = var4_5 ^ (1706876580 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
            }
            var6_7 = System.identityHashCode(var7_2) + (1467108862 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if ((var7_2.length ^ (-2035805590 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) == 0) break block31;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            v0 = -2021929170 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl61
        }
        v0 = 892419978 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl61
        throw null;
        while (true) {
            v0 = -266683802 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl61
            throw null;
        }
        while (true) {
            v0 = -241494404 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl61
            throw null;
            while (true) {
                v0 = 648426515 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl61
                throw null;
            }
            while (true) {
                v0 = -1975755487 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl61
                throw null;
lbl43:
                // 2 sources

                while (true) {
                    block32: {
                        if ((v1 ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) break block32;
                        if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                            throw null;
                        }
                        v0 = -734420671;
                        if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                            throw null;
                        }
                        ** GOTO lbl61
                    }
                    v0 = 967898036 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl61
                    throw null;
                }
                break;
            }
            break;
        }
        {
            v0 = -1559785777 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl61
            throw null;
            {
                v0 = -1900216021 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
lbl61:
                // 11 sources

                block21: while (true) {
                    switch (v0 * 136740695 ^ (812848737 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) {
                        case 0: {
                            v0 = -1622243128 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            continue block21;
                        }
                        case 11: {
                            var1_8 = MarkerRenderData.helper8(this);
                            ((Object[])SusScoreRenderer.helper5((int)(MarkerRenderData.flowTable7[-2035805570 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-867882544 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)), null, null, (int)(MarkerRenderData.flowTable7[-2035805571 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (913713647 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))))[MarkerRenderData.flowTable7[-2035805572 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (793690361 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (MarkerRenderData.flowTable7[13] ^ (-1109752141 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (MarkerRenderData.flowTable7[-2035805574 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (1520038370 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))] = var1_8;
                            return;
                        }
                        case 12: {
                            throw null;
                        }
                        case 1: {
                            if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
                            }
                            if (((var8_1 ^ (1648097893 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) & 1) == 0) ** continue;
                            v0 = 623237149 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            continue block21;
                        }
                        case 2: {
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 6: {
                            v1 = -2035805576 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl43
                            throw null;
                        }
                        case 7: {
                            throw null;
                        }
                        case 4: {
                            v1 = -2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 8: {
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) continue block20;
                            throw null;
                        }
                        case 3: {
                            if (var7_2 == var7_2) ** continue;
                            v0 = -1668351291 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            continue block21;
                        }
                        case 9: 
                        case 10: {
                            throw null;
                        }
                        case 5: {
                            if ((var7_2.length ^ (-2035805590 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) == 0) ** continue;
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) continue block19;
                            throw null;
                        }
                    }
                    break;
                }
            }
        }
        throw null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        stringPool4 = MarkerRenderData.initStringPool15();
        stringPool3 = MarkerRenderData.initStringPool14();
        stringPool2 = MarkerRenderData.initStringPool13();
        stringPool1 = MarkerRenderData.initStringPool12();
        opaqueSeed12 = 211059871;
        opaqueSeed11 = -1824745705;
        MarkerRenderData.helper2();
        threadState4 = new ThreadLocal<T>();
        state6 = ChunkRegion.state1 + (flowTable7[-2035805548 + opaqueSeed12 ^ opaqueSeed11] ^ (-1859921449 + opaqueSeed12 ^ opaqueSeed11)) ^ (flowTable7[-2035805547 + opaqueSeed12 ^ opaqueSeed11] ^ (-794225293 + opaqueSeed12 ^ opaqueSeed11)) * MarkerDistanceRenderer.state5;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int hashCode() {
        if ((opaqueSeed11 ^ opaqueSeed11) != 0) {
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 ^ opaqueSeed11) != 0) {
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed12 & 0) != 0) {
        }
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{MarkerRenderData.class, "x;q;h;v;a;y;e", "v2", "v3", "v4", "v5", "v6", "v7", "v8"}, this);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void v() {
        block20: {
            if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-2035805590 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (503024667 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var4_5 = System.identityHashCode(var7_2) ^ (-589233437 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var5_6 = var4_5 + (1836188144 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            var6_7 = System.identityHashCode(var7_2) + (-1844971896 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if ((var7_2.length ^ (-2035805590 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) break block20;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            v0 = 1497011877 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl43
        }
        v0 = 1544344231 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
        if (true) ** GOTO lbl43
        block8: while (true) {
            block21: {
                if (((var8_1 ^ (731681529 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) & (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) == 0) break block21;
                v0 = -112679342;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl43
            }
            if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
            }
            v0 = 1882465442 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl43
            throw null;
            while (true) {
                v0 = 1424050851 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl43
                throw null;
            }
            {
                v0 = 1527668900 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
lbl43:
                // 7 sources

                block11: while (true) {
                    switch (v0 * (-1884950967 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-2036789734 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) {
                        case 1: {
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 6: {
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) continue block10;
                            throw null;
                        }
                        case 2: {
                            MarkerRenderData.v23 ^= 1613685833 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            throw null;
                        }
                        case 3: {
                            throw new VerifyError(MarkerRenderData.stringPool2[-2035805576 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11]);
                        }
                        case 0: 
                        case 4: {
                            var1_8 = MarkerRenderData.helper11(this);
                            ((Object[])SusScoreRenderer.helper5((int)(MarkerRenderData.flowTable7[-2035805575 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-1538715246 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)), null, null, (int)(MarkerRenderData.flowTable7[-2035805592 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-1257632416 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))))[MarkerRenderData.flowTable7[-2035805593 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (612128543 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (MarkerRenderData.flowTable7[-2035805594 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-1834351150 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (MarkerRenderData.flowTable7[-2035805595 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (1675005300 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))] = var1_8;
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) {
                                if ((MarkerRenderData.opaqueSeed12 & 0) == 0) return;
                                return;
                            }
                            throw null;
                        }
                        case 5: {
                            if ((var3_4 ^ var2_3 ^ (503024667 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) continue block8;
                            v0 = 1809979568 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) continue block11;
                            throw null;
                        }
                    }
                    break;
                }
            }
            break;
        }
        throw null;
    }

    public static /* synthetic */ double helper7(MarkerRenderData markerRenderData) {
        if ((opaqueSeed11 ^ opaqueSeed11) != 0) {
        }
        return markerRenderData.state9;
    }

    /*
     * Enabled aggressive block sorting
     */
    public MarkerRenderData(double d, double d2, double d3, double d4, double d5, double d6, Set set) {
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        this.state9 = d;
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        this.state2 = d2;
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        this.state10 = d3;
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        this.state8 = d4;
        if ((opaqueSeed11 | 1) != 0) {
            this.state3 = d5;
            if ((opaqueSeed11 | 1) == 0) {
                throw null;
            }
            if ((opaqueSeed11 | 1) == 0) {
                throw null;
            }
        } else {
            throw null;
        }
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        this.state5 = d6;
        if ((opaqueSeed11 | 1) == 0) {
            throw null;
        }
        this.state1 = set;
        if ((opaqueSeed11 | 1) != 0) {
            return;
        }
        throw null;
    }

    public static /* synthetic */ double helper8(MarkerRenderData markerRenderData) {
        if ((opaqueSeed12 & 0) != 0) {
        }
        return markerRenderData.state10;
    }

    /*
     * Unable to fully structure code
     */
    public static Object[] helper9() {
        block14: {
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
            }
            if ((var0 = (Object[])MarkerRenderData.helper3().get()) == null) {
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
            } else {
                while (true) {
                    v0 = 1550670137 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                    if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                        throw null;
                    }
                    break block14;
                    break;
                }
            }
            v0 = 1836055396 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
lbl16:
                // 1 sources

                while (true) {
                    var0 = new Object[MarkerRenderData.flowTable7[-2035805549 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (435507429 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)];
                    MarkerRenderData.helper3().set(var0);
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                    throw null;
                }
lbl21:
                // 1 sources

                while (true) {
                    if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
                    }
                    return var0;
                }
            }
        }
        switch (v0 * (-1185117755 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-509001141 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) {
            case 1: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ double helper10(MarkerRenderData markerRenderData) {
        if ((opaqueSeed11 | 1) == 0) {
        }
        return markerRenderData.state2;
    }

    /*
     * Unable to fully structure code
     */
    public void a() {
        block28: {
            block29: {
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                }
                var8_1 = (int)System.nanoTime();
                var7_2 = new int[-2035805589 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11];
                var2_3 = System.identityHashCode(var7_2);
                var3_4 = var2_3 ^ (-1801366006 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                var4_5 = System.identityHashCode(var7_2) ^ (-424898739 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                var5_6 = var4_5 + (-1437496140 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
                var6_7 = System.identityHashCode(var7_2) + (-378708404 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
                if ((var7_2.length ^ (-2035805589 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) == 0) break block29;
                v0 = -1069861580 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                break block28;
lbl16:
                // 1 sources

                while (true) {
                    if (((var8_1 ^ (1170847787 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) & (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) {
                        v0 = 2076584046 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                            throw null;
                        }
                    } else {
                        v0 = -577854413 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                            throw null;
                        }
                    }
                    break block28;
                    break;
                }
            }
            v0 = 961629640 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
                while (true) {
                    v0 = 570138329 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block28;
                    throw null;
                }
                while (true) {
                    if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    }
                    return;
                }
                while (true) {
                    v0 = -2072987281 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block28;
                    throw null;
                }
                while (true) {
                    if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    }
                    v0 = -916093387 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block28;
                    throw null;
                }
                throw new VerifyError(MarkerRenderData.stringPool3[-2035805579 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11]);
lbl52:
                // 1 sources

                while (true) {
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                    throw null;
                }
lbl55:
                // 1 sources

                while (true) {
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                    throw null;
                }
lbl58:
                // 1 sources

                throw null;
lbl60:
                // 1 sources

                while (true) {
                    if (var5_6 - var4_5 - (-1437496140 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) == 0) ** continue;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                    throw null;
                }
lbl64:
                // 1 sources

                while (true) {
                    var1_8 = MarkerRenderData.helper6(this);
                    ((Object[])SusScoreRenderer.helper5((int)(MarkerRenderData.flowTable7[-2035805596 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ -2127160137), null, null, (int)(MarkerRenderData.flowTable7[-2035805597 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-1909856680 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))))[MarkerRenderData.flowTable7[-2035805598 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-1531428421 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (MarkerRenderData.flowTable7[-2035805599 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (159521046 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (MarkerRenderData.flowTable7[-2035805584 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ -1352314897)] = var1_8;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                    throw null;
                }
            }
        }
        switch (v0 * (1720295755 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (4809735 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) {
            case 6: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 0: 
            case 3: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ double helper11(MarkerRenderData markerRenderData) {
        if ((opaqueSeed11 ^ opaqueSeed11) != 0) {
        }
        return markerRenderData.state8;
    }

    /*
     * Unable to fully structure code
     */
    public void Q() {
        block36: {
            if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-2035805574 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (-345111274 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var4_5 = System.identityHashCode(var7_2) ^ (1150252310 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var5_6 = var4_5 + (1419254368 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            var6_7 = System.identityHashCode(var7_2) + (-17935106 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if (((var6_7 | 1438171663 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) + (var6_7 & (1438171663 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) - (var6_7 + (1438171663 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) == 0) {
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
                v0 = 2122470189 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                    while (true) {
                        v0 = -1914801430 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block36;
                        throw null;
                    }
lbl23:
                    // 1 sources

                    while (true) {
                        if (((var8_1 ^ (-1287080617 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) & (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) {
                            v0 = 575134828 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                            break block36;
                        }
                        if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
                        }
                        v0 = 799342121 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block36;
                        throw null;
                    }
                    while (true) {
                        if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
                        }
                        v0 = -468273237 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        break block36;
                        break;
                    }
                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 ^ MarkerRenderData.opaqueSeed11) != 0) {
                        }
                        return;
                    }
                    while (true) {
                        v0 = -890441242 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                            throw null;
                        }
                        break;
                    }
                }
            } else {
                v0 = -1482280592 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                    while (true) {
                        v0 = 1391180975 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        break block36;
                        break;
                    }
                    while (true) {
                        v0 = 1920175002;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) break block36;
                        throw null;
                    }
lbl60:
                    // 1 sources

                    while (true) {
                        MarkerRenderData.v24 ^= 1613685833 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                        throw null;
                    }
lbl63:
                    // 1 sources

                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl66:
                    // 1 sources

                    while (true) {
                        if ((var6_7 + (1500932501 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) - var6_7 - (1500932501 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) ** continue;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl70:
                    // 1 sources

                    throw null;
lbl72:
                    // 1 sources

                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl75:
                    // 1 sources

                    while (true) {
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
lbl78:
                    // 1 sources

                    while (true) {
                        var1_8 = MarkerRenderData.helper10(this);
                        ((Object[])SusScoreRenderer.helper5((int)(MarkerRenderData.flowTable7[-2035805581 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-403748995 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)), null, null, (int)(MarkerRenderData.flowTable7[6] ^ (-1937166930 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))))[MarkerRenderData.flowTable7[-2035805583 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-663333143 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (MarkerRenderData.flowTable7[-2035805568 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (1810997037 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (MarkerRenderData.flowTable7[-2035805569 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (895361574 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))] = var1_8;
                        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                        throw null;
                    }
                }
            }
        }
        switch (v0 * (-1623209673 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ -510827750) {
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 5: 
            case 6: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void X() {
        block22: {
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-2035805588 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (-1707958431 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var4_5 = System.identityHashCode(var7_2) ^ (-1881742183 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            var5_6 = var4_5 + (132122834 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11);
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            var6_7 = System.identityHashCode(var7_2) + 1049958921;
            if ((var3_4 ^ var2_3 ^ (-1707958431 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) == 0) break block22;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
            }
            v0 = -860037156 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl51
        }
        v0 = -1033218778 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
        if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl51
        throw null;
        while (true) {
            block23: {
                if ((MarkerRenderData.opaqueSeed12 & 0) != 0) {
                }
                if (((var8_1 ^ (-977865853 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) & (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) == 0) break block23;
                v0 = 1198181903 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl51
            }
            v0 = 834631845 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl51
            throw null;
        }
        while (true) {
            v0 = 1740400371 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
            if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl51
            throw null;
            while (true) {
                v0 = -711608176 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** GOTO lbl51
                throw null;
            }
            break;
        }
        {
            v0 = 924424198;
            if ((MarkerRenderData.opaqueSeed11 | 1) == 0) {
                throw null;
            }
lbl51:
            // 8 sources

            switch (v0 * (397057267 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ -462274788) {
                case 5: {
                    if ((var3_4 ^ var2_3 ^ (-1707958431 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) != 0) ** continue;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                    throw null;
                }
                case 0: {
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) {
                        throw new VerifyError(MarkerRenderData.stringPool4[-2035805578 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11]);
                    }
                    throw null;
                }
                case 6: {
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) ** continue;
                    throw null;
                }
                case 1: 
                case 3: {
                    var1_8 = MarkerRenderData.helper7(this);
                    ((Object[])SusScoreRenderer.helper5((int)(MarkerRenderData.flowTable7[-2035805576 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (1053445620 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)), null, null, (int)(MarkerRenderData.flowTable7[-2035805577 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (688703677 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))))[MarkerRenderData.flowTable7[-2035805578 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (807043861 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11) ^ (MarkerRenderData.flowTable7[-2035805579 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-328579594 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11)) ^ (MarkerRenderData.flowTable7[-2035805580 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11] ^ (-85520997 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11))] = var1_8;
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) {
                        return;
                    }
                    throw null;
                }
                case 2: {
                    MarkerRenderData.v25 ^= 1613685833 + MarkerRenderData.opaqueSeed12 ^ MarkerRenderData.opaqueSeed11;
                    throw null;
                }
                case 4: {
                    if ((MarkerRenderData.opaqueSeed11 | 1) != 0) continue block11;
                    throw null;
                }
            }
        }
        throw null;
    }

    private static /* synthetic */ int $jdb16ffa2(int n) {
        return (n ^ 0x7E9138CB) + -906338660;
    }

    private static /* synthetic */ int $jc9b757e4(int n) {
        return (n ^ 0x2D9B2708) + 847260262;
    }

    private static /* synthetic */ String[] initStringPool12() {
        return new String[]{"Inconsistent flow at 9362", "Inconsistent flow at 55465", "Inconsistent flow at 31800", "Inconsistent flow at 46881"};
    }

    private static /* synthetic */ String[] initStringPool13() {
        return new String[]{"Inconsistent flow at 9362", "Inconsistent flow at 55465", "Inconsistent flow at 31800", "Inconsistent flow at 46881"};
    }

    private static /* synthetic */ String[] initStringPool14() {
        return new String[]{"Inconsistent flow at 9362", "Inconsistent flow at 55465", "Inconsistent flow at 31800", "Inconsistent flow at 46881"};
    }

    private static /* synthetic */ String[] initStringPool15() {
        return new String[]{"Inconsistent flow at 9362", "Inconsistent flow at 55465", "Inconsistent flow at 31800", "Inconsistent flow at 46881"};
    }
}
