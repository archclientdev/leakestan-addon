/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;

/*
 * Exception performing whole class analysis ignored.
 */
public class SurfaceMode
extends Enum {
    public static SurfaceMode state1;
    public static SurfaceMode state2;
    private static int[] flowTable3;
    public static /* synthetic */ SurfaceMode[] state4;
    public static SurfaceMode state5;
    private static final /* synthetic */ int opaqueSeed6;
    private static final /* synthetic */ int opaqueSeed7;
    private static /* synthetic */ int opaqueSeed8;
    private static /* synthetic */ String[] stringPool1;
    private static /* synthetic */ String[] stringPool2;
    private static /* synthetic */ String[] stringPool3;
    private static /* synthetic */ String[] stringPool4;
    private static /* synthetic */ String[] stringPool5;
    private static /* synthetic */ String[] stringPool6;
    private static /* synthetic */ String[] stringPool7;
    private static /* synthetic */ String[] stringPool8;
    private static /* synthetic */ String[] stringPool9;
    private static /* synthetic */ String[] stringPool10;

    private static /* synthetic */ CallSite helper1(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        String[] stringArray;
        char[] cArray;
        block5: {
            if ((opaqueSeed6 | 1) == 0) {
            }
            cArray = "\u0000\u001aInconsistent flow at 27089\u0000\u001aInconsistent flow at 27558\u0000\u001aInconsistent flow at 14245\u0000\u0018Inconsistent flow at 386\u0000\u001aInconsistent flow at 14759\u0000\u001aInconsistent flow at 38453\u0000\u001aInconsistent flow at 56148".toCharArray();
            int n = cArray.length;
            int n2 = -1980712222 + opaqueSeed7 ^ opaqueSeed6;
            stringArray = new String[-1980712229 + opaqueSeed7 ^ opaqueSeed6];
            int n3 = -1980712222 + opaqueSeed7 ^ opaqueSeed6;
            do {
                char[] cArray2;
                int n4;
                block6: {
                    if ((opaqueSeed7 & 0) != 0) {
                    }
                    if (n2 >= n) break block5;
                    char c = cArray[n2++];
                    char c2 = cArray[n2++];
                    n4 = c << (-1980712238 + opaqueSeed7 ^ opaqueSeed6) | c2;
                    cArray2 = new char[n4];
                    int n5 = 0;
                    do {
                        if ((opaqueSeed6 | 1) == 0) {
                        }
                        if (n5 >= n4) break block6;
                        cArray2[n5] = cArray[n2 + n5];
                        ++n5;
                    } while ((opaqueSeed6 | 1) != 0);
                    throw null;
                }
                stringArray[n3++] = new String(cArray2);
                Arrays.fill(cArray2, (char)(-1980712222 + opaqueSeed7 ^ opaqueSeed6));
                n2 += n4;
            } while ((opaqueSeed6 | 1) != 0);
            throw null;
        }
        Arrays.fill(cArray, (char)(-1980712222 + opaqueSeed7 ^ opaqueSeed6));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    /*
     * Unable to fully structure code
     */
    private static void helper2() {
        block47: {
            if ((SurfaceMode.opaqueSeed7 & 0) != 0) {
            }
            SurfaceMode.flowTable3 = new int[(-1804487196 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-1804487375 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)];
            SurfaceMode.flowTable3[1549213589 ^ (-1382166962 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (-39016381 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (1804959568 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            SurfaceMode.flowTable3[8244996 * (1279938209 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = 117183559 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (-966354517 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            v0 = 429325538;
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                throw null;
lbl10:
                // 1 sources

                while (true) {
                    v0 = -2005987031 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    break block47;
                    break;
                }
                while (true) {
                    v0 = -1423511114 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
                while (true) {
                    if ((SurfaceMode.opaqueSeed7 & 0) != 0) {
                    }
                    v0 = -219980773 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
lbl24:
                // 1 sources

                while (true) {
                    v0 = 1687473463 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    break block47;
                    break;
                }
                while (true) {
                    v0 = -1187523649 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
lbl31:
                // 1 sources

                while (true) {
                    v0 = 968191146 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
                while (true) {
                    v0 = -1790865331 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    break block47;
                    break;
                }
                while (true) {
                    v0 = 365607096 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    break block47;
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    v0 = -569659188 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
                while (true) {
                    v0 = 150515332 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    break block47;
                    break;
                }
                while (true) {
                    v0 = -804630781 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
lbl52:
                // 1 sources

                while (true) {
                    v0 = 734796481 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
                while (true) {
                    v0 = 1311734734 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block47;
                    throw null;
                }
lbl60:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(-430561427 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-1277181502 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (-829687951 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (386437565 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[-641261454 - (841865875 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = -1052251211 ^ (204076901 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl65:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[-939098625 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ 1178488608] = (1887743157 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-496607025 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[(-15092361 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-1692650609 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (-462734095 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (995134214 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl70:
                // 1 sources

                while (true) {
                    if ((SurfaceMode.opaqueSeed6 ^ SurfaceMode.opaqueSeed6) != 0) {
                    }
                    SurfaceMode.flowTable3[(-142114747 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-1565628205 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = 1574328902 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (436516147 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[733093543 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (733093536 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1016712692 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (1286400049 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl78:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(-878773517 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-878773505 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (-1303939437 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (-646311119 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    return;
                }
lbl81:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(-1132920347 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-1132920524 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1373719718 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (-2134201017 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[(-72354394 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-72354321 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1993822423 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (883501282 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    ** continue;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(-432890778 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-432890950 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1817284656 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (-311205453 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[-2052690911 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (-2052690904 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1723237612 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (1255332599 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl90:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(1166950149 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (1166950143 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1090195240 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-1936958100 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[64502265 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (64502271 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = -1547332288 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (-2030474443 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    ** continue;
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(937152537 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (937152527 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = 700796665 - (-1357765718 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[-482684272 ^ (755632480 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (817540889 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (1359384089 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl99:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[1374915443 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (1374915451 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (-438175053 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (-289469817 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[(-483507864 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-483508029 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (709498100 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-1686637516 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl104:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(-1009694635 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (1058470897 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1648487196 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-863190451 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[(1115625475 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (1471598863 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1274427426 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-1311081408 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    ** continue;
                    break;
                }
lbl108:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(1257323913 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (353926665 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1955353928 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - 1787914768;
                    SurfaceMode.flowTable3[1889535632 ^ (-1718569637 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = 1797244559 * (-832978009 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    ** continue;
                    break;
                }
lbl112:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(1052872818 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (-656315249 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (740303475 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + 2058676034;
                    SurfaceMode.flowTable3[1837278136 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (1837278133 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = -1304282940 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (-731897283 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    ** continue;
                    break;
                }
lbl116:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(1772547026 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (814677293 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (-452926430 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-2112891480 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[(-754108262 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) * (1993184191 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = 1517375547 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ (1503586411 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl121:
                // 1 sources

                while (true) {
                    SurfaceMode.flowTable3[(-1564885336 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (-142857690 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (-884830436 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - (-1264777649 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                    SurfaceMode.flowTable3[0 * (1871398197 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)] = (1220262913 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) - 2082978854;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
            }
        }
        switch (v0 * (-1246598051 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) ^ (-2089592380 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) {
            case 6: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public static SurfaceMode[] values() {
        block38: {
            block37: {
                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                }
                var6 = (int)System.nanoTime();
                var5_1 = new int[-1980712235 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6];
                var0_2 = System.identityHashCode(var5_1);
                var1_3 = var0_2 + (1088806250 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                var2_4 = System.identityHashCode(var5_1) ^ -1008103014;
                var3_5 = var2_4 ^ (1102550520 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                v0 = var4_6 = System.identityHashCode(var5_1) + (-869661654 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                if ((v0 ^ v0) != 0) {
                    v1 = -2067635145 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                        throw null;
                    }
                } else {
                    v1 = -1569668440 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                        throw null;
                        while (true) {
                            if ((SurfaceMode.opaqueSeed6 ^ SurfaceMode.opaqueSeed6) != 0) {
                            }
                            if (((var6 ^ (1725967531 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) & (-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) != 0) {
                                v1 = 1873992180 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                                    throw null;
                                }
                            } else {
                                v1 = 1524584289 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                            }
                            break block37;
                            break;
                        }
lbl30:
                        // 2 sources

                        while (true) {
                            var7_7 = v2;
                            if (((var6 ^ (255967447 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) & (-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) != 0) {
                                v3 = -1704824481 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                                    throw null;
                                }
                                break block38;
                            }
                            v3 = -390639768 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                            if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block38;
                            throw null;
                        }
                        while (true) {
                            v1 = 2085585293;
                            if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block37;
                            throw null;
                        }
                        while (true) {
                            if ((SurfaceMode.opaqueSeed7 & 0) != 0) {
                            }
                            var7_7 = v4;
                            v3 = 1406919097;
                            if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block38;
                            throw null;
                        }
                        while (true) {
                            v1 = -1216332325 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                            if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block37;
                            throw null;
                        }
                        while (true) {
                            v1 = -867186658 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                            if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block37;
                            throw null;
                        }
                        while (true) {
                            var7_7 = v4;
                            v3 = -1982409398 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                            break block38;
                            break;
                        }
                    }
                }
            }
            block23: while (true) lbl-1000:
            // 3 sources

            {
                switch (v1 * (-1452535353 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) ^ (-432933046 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) {
                    case 2: 
                    case 3: {
                        throw null;
                    }
                    case 6: {
                        if (var1_3 - var0_2 - (1088806250 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) == 0) ** continue;
                        v1 = -1408395902 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                        if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** GOTO lbl-1000
                        throw null;
                    }
                    case 8: {
                        if ((SurfaceMode.opaqueSeed6 | 1) != 0) throw new VerifyError(SurfaceMode.stringPool1[-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6]);
                        throw null;
                    }
                    case 0: {
                        if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 5: {
                        if ((var4_6 | 388730730 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) + (var4_6 & (388730730 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) - (var4_6 + (388730730 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) == 0) ** continue;
                        v1 = -123522888;
                        if ((SurfaceMode.opaqueSeed6 | 1) != 0) continue block23;
                        throw null;
                    }
                    case 7: {
                        v4 = SurfaceMode.helper6();
                        v5 = var4_6;
                        if ((v5 ^ v5) == 0) ** continue;
                        if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 1: {
                        if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 4: {
                        SurfaceMode.v1 ^= 272969267 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                        throw null;
                    }
                }
                break;
            }
            throw null;
        }
        block24: while (true) {
            switch (v3 * 1792842387 ^ (-1947396616 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) {
                case 2: {
                    v2 = (SurfaceMode[])var7_7.clone();
                    if ((SurfaceMode.opaqueSeed7 & 0) == 0) ** GOTO lbl30
                    ** continue;
                }
                case 1: {
                    v3 = 729644244 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) continue block24;
                    throw null;
                }
                case 3: 
                case 4: {
                    return var7_7;
                }
                case 0: {
                    v6 = var7_7;
                    SurfaceMode.v2 ^= 272969267 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    throw null;
                }
            }
            break;
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper3(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        block62: {
            block61: {
                if ((SurfaceMode.opaqueSeed7 & 0) != 0) {
                }
                var22_3 = (int)System.nanoTime();
                var19_4 = var0;
                var20_5 = var1_1;
                var21_6 = var2_2;
                var18_7 = new int[-1980712239 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6];
                var13_8 = System.identityHashCode(var18_7);
                var14_9 = var13_8 + -524934107;
                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                    throw null;
                }
                var15_10 = System.identityHashCode(var18_7) ^ (-1262888388 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                var16_11 = var15_10 ^ (-142401607 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                var17_12 = System.identityHashCode(var18_7) + (-484584418 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                var3_13 = "".toCharArray();
                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                    throw null;
                }
                var4_14 = var3_13.length;
                var5_15 = SurfaceMode.flowTable3[-1980712216 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (992625250 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                var10_16 = new String[SurfaceMode.flowTable3[11] ^ (1936739505 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)];
                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                    throw null;
                }
                var11_17 = SurfaceMode.flowTable3[-1980712218 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (765614031 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                    throw null;
                }
                while (true) {
                    if (((var22_3 ^ (-1577358935 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) & (-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) != 0) {
                        v0 = -1872760841;
                        if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                            throw null;
                        }
                        break block61;
                    }
                    v0 = 346749754 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    v0 = -579726425 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    if ((SurfaceMode.opaqueSeed7 & 0) != 0) {
                    }
                    v0 = -2108785843;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block61;
                    throw null;
                }
lbl47:
                // 1 sources

                while (true) {
                    v0 = -2103580544 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block61;
                    throw null;
                }
lbl51:
                // 1 sources

                while (true) {
                    if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                    }
                    var9_22 = new char[var8_21];
                    var12_23 = SurfaceMode.flowTable3[-1980712220 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (831253725 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
lbl57:
                    // 2 sources

                    while (true) {
                        if (((var22_3 ^ (575650187 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) & (-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) != 0) {
                            v1 = 1647987941 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                            break block62;
                        }
                        v1 = -797148554 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                        if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                        throw null;
                    }
                    break;
                }
lbl64:
                // 1 sources

                while (true) {
                    v1 = 180348713 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    if ((SurfaceMode.opaqueSeed6 ^ SurfaceMode.opaqueSeed6) != 0) {
                    }
                    v1 = -1594905618 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    v1 = -216240304 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    v1 = -1577885726 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    v1 = 1501993121 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    v1 = -2057714369 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
                while (true) {
                    v1 = -61853036 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
lbl95:
                // 2 sources

                while (true) {
                    if (v2 == 0) ** continue;
                    if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                        throw null;
                    }
                    v1 = 238913923 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
lbl102:
                // 1 sources

                while (true) {
                    v1 = -1235016761 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    break block62;
                    break;
                }
                while (true) {
                    Arrays.fill(var3_13, (char)(SurfaceMode.flowTable3[-1980712238 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-1351939615 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)));
                    var11_18 = MethodHandles.constant(String[].class, var10_16);
                    return new ConstantCallSite(var11_18);
                }
                while (true) {
                    v1 = 611139032 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block62;
                    throw null;
                }
lbl113:
                // 1 sources

                while (true) {
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl116:
                // 1 sources

                while (true) {
                    var9_22[var12_23] = var3_13[var5_15 + var12_23];
                    ++var12_23;
                    ** continue;
                    break;
                }
lbl120:
                // 1 sources

                while (true) {
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl123:
                // 1 sources

                while (true) {
                    v2 = -1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** GOTO lbl95
                    throw null;
                }
lbl127:
                // 1 sources

                while (true) {
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl130:
                // 1 sources

                while (true) {
                    v2 = -1980712222 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl134:
                // 1 sources

                while (true) {
                    var6_19 = var3_13[var5_15++];
                    var7_20 = var3_13[var5_15++];
                    var8_21 = var6_19 << (SurfaceMode.flowTable3[-1980712219 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-1638011225 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) | var7_20;
                    ** continue;
                    break;
                }
lbl139:
                // 1 sources

                throw null;
lbl141:
                // 1 sources

                while (true) {
                    if (var5_15 >= var4_14) ** continue;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl145:
                // 1 sources

                while (true) {
                    var5_15 += var8_21;
                    if (var18_7 == var18_7) ** continue;
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl150:
                // 1 sources

                while (true) {
                    var10_16[var11_17++] = new String(var9_22);
                    Arrays.fill(var9_22, (char)(SurfaceMode.flowTable3[-1980712221 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-2012125666 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)));
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
lbl155:
                // 1 sources

                while (true) {
                    if (var12_23 >= var8_21) ** continue;
                    ** continue;
                    break;
                }
lbl158:
                // 1 sources

                while (true) {
                    if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                    throw null;
                }
            }
            switch (v0 * (909551925 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) ^ (-1932077097 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) {
                case 4: {
                    ** continue;
                }
                case 2: {
                    ** continue;
                }
                case 1: {
                    ** continue;
                }
                case 0: 
                case 3: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v1 * (1480985507 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) ^ (498833884 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) {
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 2: 
            case 5: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ SurfaceMode helper4() {
        if ((opaqueSeed6 ^ opaqueSeed6) != 0) {
        }
        return state2;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper5(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block35: {
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
            }
            var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
            var19_5 = (int)System.nanoTime();
            var14_6 = var0;
            var15_7 = var1_1;
            var16_8 = var2_2;
            var17_9 = var3_3;
            var13_10 = new int[-1980712218 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6];
            var8_11 = System.identityHashCode(var13_10);
            var9_12 = var8_11 + -429990375;
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                throw null;
            }
            if ((SurfaceMode.opaqueSeed6 ^ SurfaceMode.opaqueSeed6) != 0) {
            }
            var10_13 = System.identityHashCode(var13_10) ^ (-141361726 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            var11_14 = var10_13 ^ (-1900454042 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            var12_15 = System.identityHashCode(var13_10) + (1692977152 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            var4_16 = var3_3.toCharArray();
            var5_17 = SurfaceMode.flowTable3[-1980712239 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-622727400 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                throw null;
                while (true) {
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(SurfaceMode.flowTable3[-1980712234 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (1500854211 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ 1101769801) & (-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) != 0) {
                    v0 = -1293983187 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                    break block35;
                }
                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                }
                v0 = -1889183749 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block35;
                throw null;
            }
            while (true) {
                v0 = -289865673 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                break block35;
                break;
            }
            while (true) {
                v0 = -1540856988 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                break block35;
                break;
            }
            while (true) {
                v0 = 353791802 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block35;
                throw null;
            }
            while (true) {
                v0 = 1770284296 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                break block35;
                break;
            }
            while (true) {
                v0 = 1550936351 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                break block35;
                break;
            }
            while (true) {
                v0 = -944087658 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block35;
                throw null;
            }
lbl60:
            // 2 sources

            while (true) {
                if (v1 == 0) ** continue;
                if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                    throw null;
                }
                v0 = 2117825617 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6 ^ var18_4;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block35;
                throw null;
            }
            throw new VerifyError(SurfaceMode.stringPool2[5]);
lbl69:
            // 1 sources

            while (true) {
                v2 = var5_17;
                v3 = (char)((char)((char)(-((char)((char)((char)(var4_16[v2] ^ (SurfaceMode.flowTable3[-1980712240 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (717085093 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6))) + v2) ^ (SurfaceMode.flowTable3[-1980712241 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-882642128 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6))))) ^ v2) - (SurfaceMode.flowTable3[-1980712242 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (740194078 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)));
                v4 = (char)((char)(v3 >>> (SurfaceMode.flowTable3[-1980712243 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (1104454569 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) | v3 << (SurfaceMode.flowTable3[-1980712244 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (678049786 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6))) - v2);
                v5 = (char)((char)(v4 << (SurfaceMode.flowTable3[-1980712245 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-1317672632 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) | v4 >>> (SurfaceMode.flowTable3[-1980712230 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (570850318 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6))) - (SurfaceMode.flowTable3[-1980712231 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ -255494822));
                var4_16[v2] = (char)(v5 >>> (SurfaceMode.flowTable3[-1980712232 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-1598290727 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) | v5 << (SurfaceMode.flowTable3[-1980712233 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6] ^ (-1598071128 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)));
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                throw null;
            }
lbl77:
            // 1 sources

            while (true) {
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                throw null;
            }
lbl80:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                throw null;
            }
lbl84:
            // 1 sources

            while (true) {
                v1 = -1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** GOTO lbl60
                throw null;
            }
lbl88:
            // 1 sources

            while (true) {
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                throw null;
            }
lbl91:
            // 1 sources

            while (true) {
                v1 = -1980712222 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                throw null;
            }
lbl95:
            // 1 sources

            while (true) {
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                throw null;
            }
lbl98:
            // 1 sources

            while (true) {
                ++var5_17;
                if (var13_10 == var13_10) ** continue;
                if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch ((v0 ^ var18_4) * (-615299447 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) ^ (1163376247 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) {
            case 5: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 4: 
            case 6: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ SurfaceMode[] helper6() {
        if ((opaqueSeed7 & 0) != 0) {
        }
        return state4;
    }

    public static /* synthetic */ SurfaceMode helper7() {
        if ((opaqueSeed7 & 0) != 0) {
        }
        return state5;
    }

    /*
     * Unable to fully structure code
     */
    public static SurfaceMode valueOf(String var0) {
        block22: {
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = var0;
            var6_3 = new int[-1980712229 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6];
            var1_4 = System.identityHashCode(var6_3);
            var2_5 = var1_4 + 2122234726;
            var3_6 = System.identityHashCode(var6_3) ^ (418691049 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            var4_7 = var3_6 + (1943388543 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                throw null;
            }
            v0 = var5_8 = System.identityHashCode(var6_3) + (-1595793113 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6);
            if ((v0 & (v0 ^ (272969267 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) ^ (-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) != 0) break block22;
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                throw null;
            }
            if ((SurfaceMode.opaqueSeed6 ^ SurfaceMode.opaqueSeed6) != 0) {
            }
            v1 = 678083748 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
            if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                throw null;
lbl23:
                // 1 sources

                throw new VerifyError(SurfaceMode.stringPool3[-1980712224 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6]);
            }
            ** GOTO lbl50
        }
        if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
        }
        v1 = 1580608998 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
        if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** GOTO lbl50
        throw null;
        {
            block21: {
                if (((var8_1 ^ (1752087677 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) & (-1980712223 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6)) != 0) {
                    v1 = 58471813 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                        throw null;
                    }
                } else {
                    v1 = -1779360216 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                    if ((SurfaceMode.opaqueSeed6 | 1) == 0) {
                        throw null;
                        while (true) {
                            v1 = -976926653 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6;
                            if ((SurfaceMode.opaqueSeed6 | 1) != 0) break block21;
                            throw null;
                        }
lbl45:
                        // 1 sources

                        return Enum.valueOf(SurfaceMode.class, var0);
lbl47:
                        // 1 sources

                        while (true) {
                            if ((SurfaceMode.opaqueSeed6 | 1) != 0) ** continue;
                            throw null;
                        }
                    }
                }
            }
            switch (v1 * (222482113 + SurfaceMode.opaqueSeed7 ^ SurfaceMode.opaqueSeed6) ^ -391384178) {
                case 1: {
                    ** continue;
                }
                case 3: 
                case 4: {
                    ** continue;
                }
                case 2: {
                    continue block7;
                }
                case 0: {
                    ** continue;
                }
            }
        }
        throw null;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public SurfaceMode() {
        void var2_-1;
        void var1_-1;
        if ((opaqueSeed6 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed6 | 1) == 0) {
            throw null;
        }
    }

    /*
     * Exception decompiling
     */
    public static /* synthetic */ SurfaceMode[] L() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [52[DOLOOP]], but top level block is 120[SIMPLE_IF_TAKEN]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        stringPool10 = SurfaceMode.initStringPool18();
        stringPool9 = SurfaceMode.initStringPool17();
        stringPool8 = SurfaceMode.initStringPool16();
        stringPool7 = SurfaceMode.initStringPool15();
        stringPool6 = SurfaceMode.initStringPool14();
        stringPool5 = SurfaceMode.initStringPool13();
        stringPool4 = SurfaceMode.initStringPool12();
        stringPool3 = SurfaceMode.initStringPool11();
        stringPool2 = SurfaceMode.initStringPool10();
        stringPool1 = SurfaceMode.initStringPool9();
        opaqueSeed7 = -1293612171;
        opaqueSeed6 = 1020642903;
        SurfaceMode.helper2();
        state1 = new SurfaceMode(stringPool9[flowTable3[-1980712228 + opaqueSeed7 ^ opaqueSeed6] ^ (1033017458 + opaqueSeed7 ^ opaqueSeed6)], flowTable3[-1980712229 + opaqueSeed7 ^ opaqueSeed6] ^ (735224935 + opaqueSeed7 ^ opaqueSeed6));
        state2 = new SurfaceMode(stringPool8[flowTable3[-1980712226 + opaqueSeed7 ^ opaqueSeed6] ^ (1234858326 + opaqueSeed7 ^ opaqueSeed6)], flowTable3[-1980712227 + opaqueSeed7 ^ opaqueSeed6] ^ (-593523737 + opaqueSeed7 ^ opaqueSeed6));
        state5 = new SurfaceMode(stringPool10[flowTable3[-1980712214 + opaqueSeed7 ^ opaqueSeed6] ^ (-1977916784 + opaqueSeed7 ^ opaqueSeed6)], flowTable3[-1980712215 + opaqueSeed7 ^ opaqueSeed6] ^ (1375268246 + opaqueSeed7 ^ opaqueSeed6));
        state4 = SurfaceMode.L();
    }

    public static /* synthetic */ SurfaceMode helper8() {
        if ((opaqueSeed6 | 1) == 0) {
        }
        return state1;
    }

    private static /* synthetic */ int $jc1862a0(int n) {
        return (n ^ 0xFB5190C3) + 78153720;
    }

    private static /* synthetic */ String[] initStringPool9() {
        return new String[]{"Inconsistent flow at 27089", "Inconsistent flow at 27558", "Inconsistent flow at 14245", "Inconsistent flow at 386", "Inconsistent flow at 14759", "Inconsistent flow at 38453", "Inconsistent flow at 56148"};
    }

    private static /* synthetic */ String[] initStringPool10() {
        return new String[]{"Inconsistent flow at 27089", "Inconsistent flow at 27558", "Inconsistent flow at 14245", "Inconsistent flow at 386", "Inconsistent flow at 14759", "Inconsistent flow at 38453", "Inconsistent flow at 56148"};
    }

    private static /* synthetic */ String[] initStringPool11() {
        return new String[]{"Inconsistent flow at 27089", "Inconsistent flow at 27558", "Inconsistent flow at 14245", "Inconsistent flow at 386", "Inconsistent flow at 14759", "Inconsistent flow at 38453", "Inconsistent flow at 56148"};
    }

    private static /* synthetic */ String[] initStringPool12() {
        return new String[]{"Inconsistent flow at 27089", "Inconsistent flow at 27558", "Inconsistent flow at 14245", "Inconsistent flow at 386", "Inconsistent flow at 14759", "Inconsistent flow at 38453", "Inconsistent flow at 56148"};
    }

    private static /* synthetic */ String[] initStringPool13() {
        return new String[]{"Inconsistent flow at 27089", "Inconsistent flow at 27558", "Inconsistent flow at 14245", "Inconsistent flow at 386", "Inconsistent flow at 14759", "Inconsistent flow at 38453", "Inconsistent flow at 56148"};
    }

    private static /* synthetic */ String[] initStringPool14() {
        return new String[]{"Inconsistent flow at 27089", "Inconsistent flow at 27558", "Inconsistent flow at 14245", "Inconsistent flow at 386", "Inconsistent flow at 14759", "Inconsistent flow at 38453", "Inconsistent flow at 56148"};
    }

    private static /* synthetic */ String[] initStringPool15() {
        return new String[]{"Inconsistent flow at 27089", "Inconsistent flow at 27558", "Inconsistent flow at 14245", "Inconsistent flow at 386", "Inconsistent flow at 14759", "Inconsistent flow at 38453", "Inconsistent flow at 56148"};
    }

    private static /* synthetic */ String[] initStringPool16() {
        return new String[]{"Light", "Surface", "Both"};
    }

    private static /* synthetic */ String[] initStringPool17() {
        return new String[]{"Light", "Surface", "Both"};
    }

    private static /* synthetic */ String[] initStringPool18() {
        return new String[]{"Light", "Surface", "Both"};
    }
}
