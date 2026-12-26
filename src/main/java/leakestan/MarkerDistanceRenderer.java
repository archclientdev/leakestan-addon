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
import leakestan.SusScoreRenderer;

/*
 * Exception performing whole class analysis ignored.
 */
public class MarkerDistanceRenderer
extends Record {
    public int state1;
    public static ThreadLocal threadState2;
    public int state3;
    public int state4;
    public static /* synthetic */ int state5;
    public int state6;
    private static int[] flowTable7;
    private static final /* synthetic */ int opaqueSeed8;
    private static final /* synthetic */ int opaqueSeed9;
    private static /* synthetic */ long opaqueSeed10;
    private static /* synthetic */ String[] stringPool1;

    /*
     * Unable to fully structure code
     */
    public void L() {
        block24: {
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-1093490349 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (-1726532513 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            var4_5 = System.identityHashCode(var7_2) ^ (1186252749 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            var5_6 = var4_5 + (-2038251605 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            if ((MarkerDistanceRenderer.opaqueSeed9 & 0) != 0) {
            }
            v0 = var6_7 = System.identityHashCode(var7_2) + (-1208160356 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            if (v0 - v0 != 0) {
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    throw null;
                }
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                }
                v1 = 1654879501 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    throw null;
lbl23:
                    // 1 sources

                    throw new VerifyError(MarkerDistanceRenderer.stringPool1[-1093490358 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8]);
                    while (true) {
                        if (((var8_1 ^ (1723316330 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) & (-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) != 0) {
                            v1 = 122218561 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                                throw null;
                            }
                        } else {
                            v1 = -797824073 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                                throw null;
                            }
                        }
                        break block24;
                        break;
                    }
                }
            } else {
                v1 = -1011150150 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            }
            break block24;
            while (true) {
                v1 = 965333348 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block24;
                throw null;
            }
            return;
lbl44:
            // 1 sources

            while (true) {
                var1_8 = MarkerDistanceRenderer.helper7(this);
                ((Object[])SusScoreRenderer.helper5((int)(MarkerDistanceRenderer.flowTable7[-1093490345 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (866370965 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)), null, null, (int)(MarkerDistanceRenderer.flowTable7[-1093490374 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (2108004142 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))))[MarkerDistanceRenderer.flowTable7[-1093490375 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-2139796332 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (MarkerDistanceRenderer.flowTable7[18] ^ (684603666 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) ^ (MarkerDistanceRenderer.flowTable7[-1093490373 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (2108843179 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))] = var1_8;
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                throw null;
            }
lbl49:
            // 1 sources

            while (true) {
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                throw null;
            }
lbl52:
            // 1 sources

            while (true) {
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch (v1 * (1718784197 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (114307833 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) {
            case 3: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 2: 
            case 4: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public String toString() {
        if ((opaqueSeed8 ^ opaqueSeed8) != 0) {
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 ^ opaqueSeed8) != 0) {
        }
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{MarkerDistanceRenderer.class, "s;m;d;l", "v1", "v2", "v3", "v4"}, this);
    }

    private static /* synthetic */ CallSite helper1(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        String[] stringArray;
        char[] cArray;
        block5: {
            if ((opaqueSeed8 ^ opaqueSeed8) != 0) {
            }
            cArray = "\u0000\u001aInconsistent flow at 26642".toCharArray();
            int n = cArray.length;
            int n2 = -1093490358 + opaqueSeed9 ^ opaqueSeed8;
            stringArray = new String[-1093490359 + opaqueSeed9 ^ opaqueSeed8];
            int n3 = -1093490358 + opaqueSeed9 ^ opaqueSeed8;
            do {
                if ((opaqueSeed8 | 1) == 0) {
                }
                if (n2 >= n) break block5;
                char c = cArray[n2++];
                char c2 = cArray[n2++];
                int n4 = c << (-1093490374 + opaqueSeed9 ^ opaqueSeed8) | c2;
                char[] cArray2 = new char[n4];
                for (int i = -1093490358 + opaqueSeed9 ^ opaqueSeed8; i < n4; ++i) {
                    cArray2[i] = cArray[n2 + i];
                    if ((opaqueSeed8 | 1) != 0) continue;
                    throw null;
                }
                stringArray[n3++] = new String(cArray2);
                Arrays.fill(cArray2, (char)(-1093490358 + opaqueSeed9 ^ opaqueSeed8));
                n2 += n4;
            } while ((opaqueSeed8 | 1) != 0);
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
        }
        Arrays.fill(cArray, (char)(-1093490358 + opaqueSeed9 ^ opaqueSeed8));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public boolean equals(Object object) {
        if ((opaqueSeed9 & 0) != 0) {
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 & 0) == 0) return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{MarkerDistanceRenderer.class, "s;m;d;l", "v1", "v2", "v3", "v4"}, this, object);
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{MarkerDistanceRenderer.class, "s;m;d;l", "v1", "v2", "v3", "v4"}, this, object);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void m() {
        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
        }
        var8_1 = (int)System.nanoTime();
        var7_2 = new int[-1093490353 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8];
        var2_3 = System.identityHashCode(var7_2);
        var3_4 = var2_3 + (2062184728 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
        var4_5 = System.identityHashCode(var7_2) ^ (1632302980 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
        var5_6 = var4_5 + (266839120 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
        if ((MarkerDistanceRenderer.opaqueSeed9 & 0) != 0) {
        }
        if ((((var6_7 = System.identityHashCode(var7_2) + (-1690346257 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) | 216906855 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (var6_7 & (216906855 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) - (var6_7 + (216906855 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) ^ (-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) == 0) {
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
            }
            if ((MarkerDistanceRenderer.opaqueSeed9 & 0) != 0) {
            }
            v0 = -901399281 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
        } else {
            v0 = -10532487 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
        }
        ** GOTO lbl38
        while (true) {
            v0 = 1031869443 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl38
            throw null;
        }
        while (true) {
            v0 = 577777856 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl38
            throw null;
        }
        while (true) {
            v0 = -1355622964 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl38
            throw null;
        }
        {
            v0 = 400986033 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
            }
lbl38:
            // 7 sources

            block14: while (true) lbl-1000:
            // 4 sources

            {
                switch (v0 * (-154709675 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (2122908613 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) {
                    case 4: {
                        if (((var8_1 ^ (511065075 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) & (-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) == 0) ** continue;
                        v0 = -447831978 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl-1000
                        throw null;
                    }
                    case 5: {
                        var1_8 = MarkerDistanceRenderer.helper8(this);
                        ((Object[])SusScoreRenderer.helper5((int)(MarkerDistanceRenderer.flowTable7[-1093490355 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (1128629685 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)), null, null, (int)(MarkerDistanceRenderer.flowTable7[-1093490352 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-1013854092 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))))[MarkerDistanceRenderer.flowTable7[-1093490353 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-408455941 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (MarkerDistanceRenderer.flowTable7[-1093490350 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (91456344 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) ^ (MarkerDistanceRenderer.flowTable7[-1093490351 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-1987863026 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))] = var1_8;
                        return;
                    }
                    case 0: {
                        if ((var5_6 - var4_5 - -672317690 ^ (-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) != 0) ** continue;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 8: {
                        MarkerDistanceRenderer.v13 ^= -136780953 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        throw null;
                    }
                    case 3: {
                        v0 = 1897481058 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl-1000
                        throw null;
                    }
                    case 7: {
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) continue block13;
                        throw null;
                    }
                    case 6: {
                        v0 = -1943934299 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) continue block14;
                        throw null;
                    }
                    case 1: 
                    case 2: {
                        throw null;
                    }
                }
                break;
            }
        }
        throw null;
    }

    public static /* synthetic */ int helper2(MarkerDistanceRenderer markerDistanceRenderer) {
        if ((opaqueSeed9 & 0) != 0) {
        }
        return markerDistanceRenderer.state1;
    }

    public static /* synthetic */ ThreadLocal helper3() {
        if ((opaqueSeed8 | 1) == 0) {
        }
        return threadState2;
    }

    /*
     * Unable to fully structure code
     */
    private static void helper4() {
        block40: {
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
            }
            MarkerDistanceRenderer.flowTable7 = new int[(1708461668 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * -1237614041];
            MarkerDistanceRenderer.flowTable7[(1075279947 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - -2017635592] = (484018469 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (1042459855 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            MarkerDistanceRenderer.flowTable7[(-70904781 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (-1159366525 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = -158961613 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ (-241574818 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
            }
            if ((MarkerDistanceRenderer.opaqueSeed8 ^ MarkerDistanceRenderer.opaqueSeed8) != 0) {
            }
            v0 = -822710001 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
                while (true) {
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    }
                    v0 = 1359633790 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    break block40;
                    break;
                }
                while (true) {
                    v0 = 1265678002 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
                while (true) {
                    v0 = 1310575164 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
                while (true) {
                    v0 = 1216636272 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
                while (true) {
                    v0 = 1322587110 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
                while (true) {
                    v0 = -773257647 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
                while (true) {
                    v0 = -916795837 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
                while (true) {
                    if ((MarkerDistanceRenderer.opaqueSeed8 ^ MarkerDistanceRenderer.opaqueSeed8) != 0) {
                    }
                    v0 = -850959995 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
                while (true) {
                    v0 = -944915815 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    break block40;
                    break;
                }
lbl55:
                // 1 sources

                while (true) {
                    v0 = -761786405 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block40;
                    throw null;
                }
lbl59:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(-1004036325 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (1571453027 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = -1065735748 + (-1004093995 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[(278046639 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (-119831283 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (-844797437 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (-807337021 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl64:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[-542436630 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ (-542436628 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (1741159417 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (1310695637 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[(-1968135530 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (364846051 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = -1838547838 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ 1608202252;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl69:
                // 1 sources

                return;
lbl71:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(-1688561878 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (458290521 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = -1743368721 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ (982285415 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[(-1169897068 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (-1169897076 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (254098217 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (1262342281 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl76:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(1895770612 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (1895770626 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = -48257850 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ (1741465052 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[(111842734 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (111842775 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (-1448895603 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (309544431 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl81:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(244463833 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (-17664161 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (320283456 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (-785247204 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[(-288146378 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (-288146363 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = 1905510808 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ (-1450472461 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl86:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(-73078433 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * 874106367] = -1740759587 * (1315232819 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[(505225653 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (-1735496982 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (-317438995 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - 1631839033;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl91:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(-995853587 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (-995853565 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = -2091920781 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ -870425;
                    MarkerDistanceRenderer.flowTable7[(1147682596 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (1917013377 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (408645727 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (-952151032 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl96:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(1813791555 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (1813791573 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (2015612964 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (-774155335 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[(976614730 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (2088082750 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (-1726718436 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + (-1511147565 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl101:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(-1566404837 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (-1566404837 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = 1230974211 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ -103317663;
                    MarkerDistanceRenderer.flowTable7[(863814438 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) * (1523616533 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = (-571839698 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) - (1392958750 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl106:
                // 1 sources

                while (true) {
                    MarkerDistanceRenderer.flowTable7[(2023788955 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) + -2117478830] = 623598967 + (-1774810520 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    MarkerDistanceRenderer.flowTable7[-1850625015 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ (-1850625031 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)] = -1010969857 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8 ^ (1172138464 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
                    ** continue;
                    break;
                }
            }
        }
        switch (v0 * (-1404315579 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (-620806571 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) {
            case 2: {
                ** continue;
            }
            case 4: {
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
            case 8: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ int helper5(MarkerDistanceRenderer markerDistanceRenderer) {
        if ((opaqueSeed9 & 0) != 0) {
        }
        return markerDistanceRenderer.state4;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void D() {
        block22: {
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-1093490364 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (593046676 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            var4_5 = System.identityHashCode(var7_2) ^ (1477266186 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            var5_6 = var4_5 ^ (2056325787 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
            }
            v0 = var6_7 = System.identityHashCode(var7_2) + (-1720692576 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            if ((v0 ^ v0 ^ (-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) != 0) break block22;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
            }
            v1 = 198937744 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl47
        }
        v1 = 1616965353 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl47
        throw null;
        while (true) {
            if ((MarkerDistanceRenderer.opaqueSeed8 ^ MarkerDistanceRenderer.opaqueSeed8) != 0) {
            }
            v1 = 2114931790 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl47
            throw null;
            while (true) {
                if ((MarkerDistanceRenderer.opaqueSeed9 & 0) != 0) {
                }
                v1 = -148033237 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl47
                throw null;
            }
            while (true) {
                v1 = -641357905 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** GOTO lbl47
                throw null;
            }
            while (true) {
                v1 = -646524982 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                if (true) ** GOTO lbl47
                break;
            }
            break;
        }
        block13: while (true) {
            v1 = 675484172 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
lbl47:
            // 7 sources

            block14: while (true) {
                switch (v1 * (1747766825 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ -1689986174) {
                    case 0: {
                        throw null;
                    }
                    case 5: {
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 3: {
                        v2 = var6_7;
                        if ((v2 ^ v2) == 0) ** continue;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 6: 
                    case 7: {
                        throw null;
                    }
                    case 1: {
                        var1_8 = MarkerDistanceRenderer.helper5(this);
                        ((Object[])SusScoreRenderer.helper5((int)(MarkerDistanceRenderer.flowTable7[-1093490348 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (873059053 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)), null, null, (int)(MarkerDistanceRenderer.flowTable7[-1093490349 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-1440608768 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))))[MarkerDistanceRenderer.flowTable7[-1093490346 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-508000197 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (MarkerDistanceRenderer.flowTable7[-1093490347 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-2030706471 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) ^ (MarkerDistanceRenderer.flowTable7[-1093490344 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-1027900434 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))] = var1_8;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) return;
                        throw null;
                    }
                    case 4: {
                        if ((MarkerDistanceRenderer.opaqueSeed8 ^ MarkerDistanceRenderer.opaqueSeed8) != 0) {
                        }
                        if (((var8_1 ^ (493407271 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) & (-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) == 0) ** continue;
                        v1 = 1157197165 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        continue block14;
                    }
                    case 2: {
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) continue block13;
                        throw null;
                    }
                }
                break;
            }
            break;
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public static Object[] helper6() {
        block16: {
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
            }
            if ((var0 = (Object[])MarkerDistanceRenderer.helper3().get()) == null) {
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    throw null;
                }
            } else {
                while (true) {
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    }
                    v0 = 1650805649 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                        throw null;
                    }
                    break block16;
                    break;
                }
            }
            v0 = 1768142312 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
lbl19:
                // 1 sources

                while (true) {
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    }
                    var0 = new Object[MarkerDistanceRenderer.flowTable7[21] ^ (-1102840270 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)];
                    MarkerDistanceRenderer.helper3().set(var0);
                    if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                    throw null;
                }
lbl27:
                // 1 sources

                return var0;
            }
        }
        if ((MarkerDistanceRenderer.opaqueSeed8 ^ MarkerDistanceRenderer.opaqueSeed8) != 0) {
        }
        switch (v0 * (341492715 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (476864932 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) {
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public MarkerDistanceRenderer(int n, int n2, int n3, int n4) {
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        this.state1 = n;
        this.state6 = n2;
        if ((opaqueSeed8 | 1) != 0) {
            if ((opaqueSeed8 | 1) == 0) {
                throw null;
            }
        } else {
            throw null;
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        this.state4 = n3;
        if ((opaqueSeed8 | 1) != 0) {
            this.state3 = n4;
            if ((opaqueSeed8 | 1) != 0) {
                return;
            }
            throw null;
        }
        throw null;
    }

    public static /* synthetic */ int helper7(MarkerDistanceRenderer markerDistanceRenderer) {
        if ((opaqueSeed9 & 0) != 0) {
        }
        return markerDistanceRenderer.state3;
    }

    public static /* synthetic */ int helper8(MarkerDistanceRenderer markerDistanceRenderer) {
        if ((opaqueSeed9 & 0) != 0) {
        }
        return markerDistanceRenderer.state6;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        stringPool1 = MarkerDistanceRenderer.initStringPool9();
        opaqueSeed9 = 615135655;
        opaqueSeed8 = -478354703;
        MarkerDistanceRenderer.helper4();
        threadState2 = new ThreadLocal<T>();
        state5 = flowTable7[-1093490370 + opaqueSeed9 ^ opaqueSeed8] ^ (1425143631 + opaqueSeed9 ^ opaqueSeed8);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int hashCode() {
        if ((opaqueSeed8 | 1) == 0) {
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 ^ opaqueSeed8) != 0) {
        }
        if ((opaqueSeed8 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed8 | 1) != 0) {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{MarkerDistanceRenderer.class, "s;m;d;l", "v1", "v2", "v3", "v4"}, this);
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public void s() {
        block28: {
            if ((MarkerDistanceRenderer.opaqueSeed9 & 0) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-1093490364 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (-986411508 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            var4_5 = System.identityHashCode(var7_2) ^ (-58447880 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            var5_6 = var4_5 ^ (-1017698453 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                throw null;
            }
            var6_7 = System.identityHashCode(var7_2) + (-195429504 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8);
            if ((var5_6 ^ var4_5 ^ (-1017698453 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) != 0) {
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    throw null;
                }
                if ((MarkerDistanceRenderer.opaqueSeed9 & 0) != 0) {
                }
                v0 = -1615853914 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    throw null;
lbl22:
                    // 1 sources

                    while (true) {
                        if (((var8_1 ^ (1598330821 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) & (-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) != 0) {
                            v0 = -1087319184 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                            if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                                throw null;
                            }
                        } else {
                            if ((MarkerDistanceRenderer.opaqueSeed8 ^ MarkerDistanceRenderer.opaqueSeed8) != 0) {
                            }
                            v0 = 1274114553 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        }
                        break;
                    }
                }
            } else {
                v0 = 1768569571 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                    throw null;
                    while (true) {
                        v0 = 879682863 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) break block28;
                        throw null;
                    }
                    while (true) {
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) == 0) {
                        }
                        v0 = -1976599108 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8;
                        break block28;
                        break;
                    }
                    return;
lbl49:
                    // 1 sources

                    while (true) {
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                        throw null;
                    }
lbl52:
                    // 1 sources

                    while (true) {
                        var1_8 = MarkerDistanceRenderer.helper2(this);
                        ((Object[])SusScoreRenderer.helper5((int)(MarkerDistanceRenderer.flowTable7[-1093490358 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (-244962668 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)), null, null, (int)(MarkerDistanceRenderer.flowTable7[-1093490359 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (1995965342 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))))[MarkerDistanceRenderer.flowTable7[2] ^ (1520068770 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (MarkerDistanceRenderer.flowTable7[-1093490357 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (1501394068 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) ^ (MarkerDistanceRenderer.flowTable7[-1093490354 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8] ^ (1519129060 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8))] = var1_8;
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                        throw null;
                    }
lbl57:
                    // 1 sources

                    while (true) {
                        if ((MarkerDistanceRenderer.opaqueSeed8 | 1) != 0) ** continue;
                        throw null;
                    }
lbl60:
                    // 1 sources

                    throw null;
                }
            }
        }
        switch (v0 * (-1063986011 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8) ^ (905936023 + MarkerDistanceRenderer.opaqueSeed9 ^ MarkerDistanceRenderer.opaqueSeed8)) {
            case 4: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 1: 
            case 2: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
        }
        throw null;
    }

    private static /* synthetic */ int $jb8a01119(int n) {
        return (n ^ 0x6DFF6F08) + -259230648;
    }

    private static /* synthetic */ int $j81add9fe(int n) {
        return (n ^ 0x611EA1FE) + -428477736;
    }

    private static /* synthetic */ String[] initStringPool9() {
        return new String[]{"Inconsistent flow at 26642"};
    }
}
