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
import leakestan.ChunkEventQueue;
import leakestan.RecordData001;

/*
 * Exception performing whole class analysis ignored.
 */
public class ClusterDetector {
    public double state1;
    public double state2;
    public static int[] flowTable3;
    public double state4;
    public double state5;
    public double state6;
    public double state7;
    public static /* synthetic */ int state8;
    public double state9;
    public double state10;
    public double state11;
    public double state12;
    private static final /* synthetic */ int opaqueSeed13;
    private static final /* synthetic */ int opaqueSeed14;
    private static /* synthetic */ long opaqueSeed15;
    private static /* synthetic */ String[] stringPool1;
    private static /* synthetic */ String[] stringPool2;
    private static /* synthetic */ String[] stringPool3;
    private static /* synthetic */ String[] stringPool4;
    private static /* synthetic */ String[] stringPool5;
    private static /* synthetic */ String[] stringPool6;
    private static /* synthetic */ String[] stringPool7;
    private static /* synthetic */ String[] stringPool8;

    public static /* synthetic */ void helper1(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed13 ^ opaqueSeed13) != 0) {
        }
        clusterDetector.state7 = d;
    }

    public static /* synthetic */ void helper2(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed14 & 0) != 0) {
        }
        clusterDetector.state11 = d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        stringPool8 = ClusterDetector.initStringPool32();
        stringPool7 = ClusterDetector.initStringPool31();
        stringPool6 = ClusterDetector.initStringPool30();
        stringPool5 = ClusterDetector.initStringPool29();
        stringPool4 = ClusterDetector.initStringPool28();
        stringPool3 = ClusterDetector.initStringPool27();
        stringPool2 = ClusterDetector.initStringPool26();
        stringPool1 = ClusterDetector.initStringPool25();
        opaqueSeed14 = 67106443;
        opaqueSeed13 = -433862637;
        ClusterDetector.helper21();
        state8 = ChunkEventQueue.opaqueSeedJ * (flowTable3[-500969082 + opaqueSeed14 ^ opaqueSeed13] ^ (-1554831101 + opaqueSeed14 ^ opaqueSeed13)) ^ (flowTable3[-500969080 + opaqueSeed14 ^ opaqueSeed13] ^ (2061251307 + opaqueSeed14 ^ opaqueSeed13)) - (RecordData001.state2 ^ (flowTable3[-500969081 + opaqueSeed14 ^ opaqueSeed13] ^ (1309383859 + opaqueSeed14 ^ opaqueSeed13))) - (flowTable3[-500969083 + opaqueSeed14 ^ opaqueSeed13] ^ (-1417664861 + opaqueSeed14 ^ opaqueSeed13));
    }

    public static /* synthetic */ void helper3(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed13 ^ opaqueSeed13) != 0) {
        }
        clusterDetector.state4 = d;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ void S() {
        block77: {
            block76: {
                if ((ClusterDetector.opaqueSeed14 & 0) != 0) {
                }
                var6 = (int)System.nanoTime();
                var5_1 = new int[-500969096 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13];
                var0_2 = System.identityHashCode(var5_1);
                var1_3 = var0_2 + (621896529 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                var2_4 = System.identityHashCode(var5_1) ^ (1013857721 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                var3_5 = var2_4 ^ (-1583175996 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                    throw null;
                }
                if ((ClusterDetector.opaqueSeed14 & 0) != 0) {
                }
                if (((var4_6 = System.identityHashCode(var5_1) + (1768507460 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) ^ (594542068 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) + ((var4_6 & (594542068 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) << (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) - (var4_6 + (594542068 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) == 0) break block76;
                if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                    throw null;
                }
                if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                }
                v0 = -1728911439 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                ** GOTO lbl124
            }
            if (((var6 ^ (1124983330 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) & 1) == 0) break block77;
            v0 = -1918803344 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl124
        }
        v0 = -1722174066 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
        throw null;
        while (true) {
            v0 = ((var6 ^ (-327526565 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) & (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0 ? -1718541131 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 : -1766366759 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
            ** GOTO lbl124
            while (true) {
                var7_7 = -(ClusterDetector.flowTable3[-500969077 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-1191366341 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) ^ (ClusterDetector.flowTable3[-500969078 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ 419473834) ^ (ClusterDetector.flowTable3[7] ^ (525777875 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13));
                if (((var6 ^ (271365259 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) & (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) {
                    v1 = 680395668 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                        throw null;
                    }
                } else {
                    v1 = 1269840160 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                }
                ** GOTO lbl200
                break;
            }
            break;
        }
        while (true) {
            v0 = -1919364713 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
            throw null;
            while (true) {
                v0 = -1721612729 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
                throw null;
            }
            break;
        }
        while (true) {
            v0 = -1687827304 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
            throw null;
        }
        while (true) {
            v0 = -1681089907 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
            throw null;
            while (true) {
                v1 = 1476578918 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl200
                throw null;
                while (true) {
                    v1 = -478025269;
                    ** GOTO lbl200
                    break;
                }
                while (true) {
                    v0 = -1714908156 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    ** GOTO lbl124
                    break;
                }
                break;
            }
            while (true) {
                block78: {
                    if (((var6 ^ (38700963 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) & (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) == 0) break block78;
                    v2 = -1127942187;
                    ** GOTO lbl228
                }
                v2 = 1551387940 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl228
                throw null;
            }
            while (true) {
                v0 = -1684722874 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
                throw null;
                while (true) {
                    v2 = 366275238 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl228
                    throw null;
                }
                break;
            }
            while (true) {
                v0 = -1778351253 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
                throw null;
                while (true) {
                    v0 = -1725278496 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
                    throw null;
                    while (true) {
                        v0 = -1688355873 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
                        throw null;
                    }
                    while (true) {
                        v0 = -1710743483 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
                        throw null;
                        while (true) {
                            var8_8 = ClusterDetector.stringPool4[ClusterDetector.flowTable3[4] ^ (1051239694 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)];
                            v2 = 732855951 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl228
                            throw null;
                        }
                        break;
                    }
                    break;
                }
                break;
            }
            break;
        }
        while (true) {
            v0 = -1740371709 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl124
            throw null;
        }
        {
            block75: {
                v0 = -1732544406 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                    throw null;
                    while (true) {
                        v0 = -1691460247 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        break block75;
                        break;
                    }
                    while (true) {
                        v2 = -425971782 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                            throw null;
                        } else {
                            ** GOTO lbl123
                        }
                        break;
                    }
                }
                break block75;
lbl123:
                // 2 sources

                ** GOTO lbl228
            }
            block59: while (true) {
                switch (v0 * (79725663 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (-832859363 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) {
                    case 8: {
                        if (var1_3 - var0_2 - (621896529 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) == 0) ** continue;
                        var7_7 = (ClusterDetector.flowTable3[-500969072 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (1638767431 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) + (ClusterDetector.flowTable3[-500969073 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-837402250 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) + (ClusterDetector.flowTable3[-500969074 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (351921990 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) ^ (ClusterDetector.flowTable3[-500969075 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-601863974 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13));
                        v1 = 1408875475 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                            throw null;
                        }
                        ** GOTO lbl200
                    }
                    case 5: {
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) throw new VerifyError(ClusterDetector.stringPool2[-500969082 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13]);
                        throw null;
                    }
                    case 20: {
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 10: {
                        ClusterDetector.v1 ^= 366756193 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        throw null;
                    }
                    case 14: {
                        v0 = -1744565828 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) continue block59;
                        throw null;
                    }
                    case 11: {
                        if ((var3_5 ^ var2_4 ^ (-1583175996 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) ** continue;
                        v1 = 541352153 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        ** break;
                    }
                    case 13: {
                        v3 = ClusterDetector.flowTable3[-500969070 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-983538397 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (ClusterDetector.flowTable3[-500969071 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (987347454 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13));
                        var7_7 = (v3 >>> (ClusterDetector.flowTable3[-500969096 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (1909614242 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) | v3 << (ClusterDetector.flowTable3[-500969097 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-1131103540 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13))) ^ (ClusterDetector.flowTable3[-500969098 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (2045406968 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13));
                        v1 = 819402279 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                            throw null;
                        }
                        ** GOTO lbl200
                    }
                    case 3: {
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 17: {
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 15: {
                        ClusterDetector.v2 ^= 366756193 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        throw null;
                    }
                    case 18: {
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 6: {
                        v0 = -1695093246 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        continue block59;
                    }
                    case 12: {
                        if ((ClusterDetector.opaqueSeed14 & 0) != 0) {
                        }
                        v0 = -1915703074 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) continue block59;
                        throw null;
                    }
                    case 1: 
                    case 19: {
                        v4 = var4_6;
                        if ((v4 ^ v4) == 0) ** continue;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 7: {
                        if ((var3_5 ^ var2_4 ^ 1132549468) == 0) ** continue;
                        var8_8 = ClusterDetector.stringPool5[ClusterDetector.flowTable3[-500969068 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (482437122 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)];
                        v2 = 1896325720 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                            throw null;
                        }
                        ** GOTO lbl228
                    }
                    case 9: {
                        v5 = var4_6;
                        if ((v5 ^ v5 ^ (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) ** continue;
                        var8_8 = ClusterDetector.stringPool6[ClusterDetector.flowTable3[-500969069 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-65321358 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)];
                        v2 = -1593140239 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        ** GOTO lbl228
                    }
                    default: {
                        throw null;
                    }
lbl200:
                    // 7 sources

                    switch (v1 * (-909678045 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (1744905279 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) {
                        case 6: {
                            if (((var4_6 | -810960309 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (var4_6 & (-810960309 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) - (var4_6 + (-810960309 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) ^ (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) ** continue;
                            v0 = -1769999694 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                            continue block59;
                        }
                        case 2: {
                            v6 = var7_7;
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) throw new VerifyError(ClusterDetector.stringPool1[-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13]);
                            throw null;
                        }
                        case 0: {
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 3: {
                            v7 = var7_7;
                            ClusterDetector.v3 ^= 366756193 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                            throw null;
                        }
                        case 4: {
                            v8 = var4_6;
                            if ((v8 ^ v8) == 0) ** continue;
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 1: 
                        case 5: {
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                            throw null;
                        }
                    }
                    throw null;
lbl228:
                    // 7 sources

                    switch (v2 * -465334149 ^ 248111958) {
                        case 1: 
                        case 2: {
                            v9 = var8_8;
                            ClusterDetector.v4 ^= 366756193 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                            throw null;
                        }
                        case 3: {
                            v10 = var8_8;
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) throw new VerifyError(ClusterDetector.stringPool3[-500969080 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13]);
                            throw null;
                        }
                        case 6: {
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 0: {
                            v11 = var4_6;
                            if (((v11 | v11 ^ (366756193 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) + (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) ** continue;
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 5: {
                            v12 = var4_6;
                            if (v12 - v12 == 0) ** continue;
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 4: {
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) continue block56;
                            throw null;
                        }
                    }
                    throw null;
                    case 16: {
                        return;
                    }
                    case 2: {
                        throw null;
                    }
                    case 0: 
                    case 4: {
                        throw null;
                    }
                    case 21: 
                }
                break;
            }
        }
        throw null;
    }

    private static /* synthetic */ CallSite helper4(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        int n;
        if ((opaqueSeed14 & 0) != 0) {
        }
        char[] cArray = "\u0000\u0019Inconsistent flow at 3204\u0000\u0019Inconsistent flow at 9283\u0000\u001aInconsistent flow at 20281\u0000\u001aInconsistent flow at 25552\u0000\u001aInconsistent flow at 60758".toCharArray();
        int n2 = cArray.length;
        String[] stringArray = new String[-500969077 + opaqueSeed14 ^ opaqueSeed13];
        int n3 = -500969080 + opaqueSeed14 ^ opaqueSeed13;
        for (int i = -500969080 + opaqueSeed14 ^ opaqueSeed13; i < n2; i += n) {
            char[] cArray2;
            block4: {
                char c = cArray[i++];
                char c2 = cArray[i++];
                n = c << (-500969096 + opaqueSeed14 ^ opaqueSeed13) | c2;
                cArray2 = new char[n];
                int n4 = -500969080 + opaqueSeed14 ^ opaqueSeed13;
                do {
                    if ((opaqueSeed13 | 1) == 0) {
                    }
                    if (n4 >= n) break block4;
                    cArray2[n4] = cArray[i + n4];
                    ++n4;
                } while ((opaqueSeed13 | 1) != 0);
                throw null;
            }
            stringArray[n3++] = new String(cArray2);
            Arrays.fill(cArray2, (char)(-500969080 + opaqueSeed14 ^ opaqueSeed13));
            if ((opaqueSeed13 | 1) != 0) continue;
            throw null;
        }
        Arrays.fill(cArray, (char)(-500969080 + opaqueSeed14 ^ opaqueSeed13));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper5(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block27: {
            if ((ClusterDetector.opaqueSeed14 & 0) != 0) {
            }
            var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
            var19_5 = (int)System.nanoTime();
            var14_6 = var0;
            var15_7 = var1_1;
            var16_8 = var2_2;
            var17_9 = var3_3;
            var13_10 = new int[-500969091 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13];
            var8_11 = System.identityHashCode(var13_10);
            var9_12 = var8_11 + (2100411139 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                throw null;
            }
            var10_13 = System.identityHashCode(var13_10) ^ (768805491 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
            var11_14 = var10_13 + (26184060 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
            var12_15 = System.identityHashCode(var13_10) + (-2138375387 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
            var4_16 = var3_3.toCharArray();
            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                throw null;
            }
            var5_17 = ClusterDetector.flowTable3[-500969090 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ -1568264550;
            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                throw null;
                while (true) {
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(ClusterDetector.flowTable3[-500969044 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (1883468845 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ (-374845602 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) & (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) {
                    v0 = 527109275 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ var18_4;
                    if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                        throw null;
                    }
                    break block27;
                }
                v0 = 1973481130 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ var18_4;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block27;
                throw null;
            }
            while (true) {
                v0 = 1549747057 ^ var18_4;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block27;
                throw null;
            }
            while (true) {
                v0 = 153987788 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ var18_4;
                break block27;
                break;
            }
lbl45:
            // 1 sources

            while (true) {
                v0 = -860195098 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ var18_4;
                break block27;
                break;
            }
            while (true) {
                v0 = -218638155 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ var18_4;
                break block27;
                break;
            }
            while (true) {
                v0 = -1684123527 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ var18_4;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block27;
                throw null;
            }
lbl55:
            // 1 sources

            while (true) {
                ++var5_17;
                if (var9_12 - var8_11 - (2100411139 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) == 0) ** continue;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                throw null;
            }
lbl60:
            // 1 sources

            throw null;
lbl62:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                throw null;
            }
lbl66:
            // 1 sources

            while (true) {
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                throw null;
            }
lbl69:
            // 1 sources

            while (true) {
                if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                throw null;
            }
lbl72:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = (char)((char)((char)((char)((char)((char)((char)((char)(var4_16[v1] + (ClusterDetector.flowTable3[-500969091 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-499241732 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13))) - (ClusterDetector.flowTable3[-500969084 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (644974907 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13))) ^ v1) - v1) ^ (ClusterDetector.flowTable3[-500969085 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (1032762958 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13))) ^ (ClusterDetector.flowTable3[30] ^ (1953934152 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13))) ^ (ClusterDetector.flowTable3[-500969087 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-130835822 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13))) ^ (ClusterDetector.flowTable3[-500969048 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-2000266026 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)));
                var4_16[v1] = (char)((char)(-((char)(v2 << (ClusterDetector.flowTable3[-500969049 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-1658207028 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) | v2 >>> (ClusterDetector.flowTable3[-500969050 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (1877763114 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13))))) ^ (ClusterDetector.flowTable3[-500969051 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-2125426651 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)));
                ** continue;
                break;
            }
        }
        switch ((v0 ^ var18_4) * (-1106530185 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (874167049 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) {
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
            case 4: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ double helper6(ClusterDetector clusterDetector) {
        if ((opaqueSeed13 | 1) == 0) {
        }
        return clusterDetector.state4;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper7(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        block62: {
            block61: {
                block63: {
                    if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                    }
                    var22_3 = (int)System.nanoTime();
                    var19_4 = var0;
                    var20_5 = var1_1;
                    var21_6 = var2_2;
                    var18_7 = new int[-500969097 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13];
                    var13_8 = System.identityHashCode(var18_7);
                    var14_9 = var13_8 + (68303393 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                        throw null;
                    }
                    if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                    }
                    var15_10 = System.identityHashCode(var18_7) ^ (1970221561 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    var16_11 = var15_10 ^ (415670660 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    var17_12 = System.identityHashCode(var18_7) + (-96668231 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    var3_13 = "".toCharArray();
                    if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                        throw null;
                    }
                    var4_14 = var3_13.length;
                    var5_15 = ClusterDetector.flowTable3[19] ^ (729364480 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    var10_16 = new String[ClusterDetector.flowTable3[-500969092 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (354205353 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)];
                    if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                        throw null;
                    }
                    var11_17 = ClusterDetector.flowTable3[-500969093 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-512813503 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    break block63;
lbl29:
                    // 1 sources

                    while (true) {
                        if (((var22_3 ^ (-1755767539 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) & (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) {
                            v0 = 1237494778 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                                throw null;
                            }
                            break block61;
                        }
                        v0 = 959860629 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                        throw null;
                    }
lbl38:
                    // 1 sources

                    while (true) {
                        var9_22 = new char[var8_21];
                        var12_23 = ClusterDetector.flowTable3[23] ^ (210257774 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                        if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                            throw null;
                        }
                        while (true) {
                            if (((var22_3 ^ (1805830835 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) & (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) {
                                v1 = -205650119 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                                if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                                    throw null;
                                }
                                break block62;
                            }
                            v1 = -44772832 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                            if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block62;
                            throw null;
                        }
                        break;
                    }
                    while (true) {
                        v1 = -1960660291 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block62;
                        throw null;
                    }
                    while (true) {
                        v1 = 2144301435 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block62;
                        throw null;
                    }
                    while (true) {
                        v1 = -29228842 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        break block62;
                        break;
                    }
                    while (true) {
                        v1 = -639194022 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block62;
                        throw null;
                    }
lbl67:
                    // 1 sources

                    while (true) {
                        v1 = -721818204 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block62;
                        throw null;
                    }
                    while (true) {
                        v1 = 1478020021 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        break block62;
                        break;
                    }
lbl74:
                    // 2 sources

                    while (true) {
                        if ((v2 ^ (-500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) != 0) ** continue;
                        v1 = 1466699007 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block62;
                        throw null;
                    }
                    throw new VerifyError(ClusterDetector.stringPool7[-500969083 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13]);
                    while (true) {
                        v1 = 1915758236 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block62;
                        throw null;
                    }
                    while (true) {
                        v1 = -458570249 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        break block62;
                        break;
                    }
                    while (true) {
                        v1 = 1896572894 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                        break block62;
                        break;
                    }
                    throw new VerifyError(ClusterDetector.stringPool8[-500969076 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13]);
                    while (true) {
                        Arrays.fill(var3_13, (char)(ClusterDetector.flowTable3[-500969089 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-851531304 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)));
                        var11_18 = MethodHandles.constant(String[].class, var10_16);
                        return new ConstantCallSite(var11_18);
                    }
                }
                while (true) {
                    v0 = -194559711 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl102:
                // 1 sources

                while (true) {
                    v0 = -395672776 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    v0 = -1769039777 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    break block61;
                    break;
                }
lbl109:
                // 1 sources

                while (true) {
                    if (var12_23 >= var8_21) ** continue;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl113:
                // 1 sources

                while (true) {
                    var10_16[var11_17++] = new String(var9_22);
                    Arrays.fill(var9_22, (char)(ClusterDetector.flowTable3[-500969088 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ 229081745));
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl118:
                // 1 sources

                while (true) {
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl121:
                // 1 sources

                while (true) {
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl124:
                // 1 sources

                while (true) {
                    v2 = -500969081 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** GOTO lbl74
                    throw null;
                }
lbl128:
                // 1 sources

                while (true) {
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl131:
                // 1 sources

                while (true) {
                    v2 = -500969080 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl135:
                // 1 sources

                while (true) {
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl138:
                // 1 sources

                while (true) {
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl141:
                // 1 sources

                while (true) {
                    var6_19 = var3_13[var5_15++];
                    var7_20 = var3_13[var5_15++];
                    var8_21 = var6_19 << (ClusterDetector.flowTable3[-500969094 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13] ^ (-1896741494 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) | var7_20;
                    ** continue;
                    break;
                }
lbl146:
                // 1 sources

                while (true) {
                    if (var5_15 >= var4_14) ** continue;
                    ** continue;
                    break;
                }
lbl149:
                // 1 sources

                while (true) {
                    var5_15 += var8_21;
                    if ((var16_11 ^ var15_10 ^ (415670660 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ 1) != 0) ** continue;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl154:
                // 1 sources

                while (true) {
                    var9_22[var12_23] = var3_13[var5_15 + var12_23];
                    ++var12_23;
                    if (var18_7 == var18_7) ** continue;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
            }
            switch (v0 * (-915515699 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (1521219927 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) {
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
                case 4: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v1 * (-1677338559 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (803094996 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) {
            case 4: 
            case 5: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 8: {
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
            case 3: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ void helper8(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed13 | 1) == 0) {
        }
        clusterDetector.state9 = d;
    }

    public static /* synthetic */ double helper9(ClusterDetector clusterDetector) {
        if ((opaqueSeed13 | 1) == 0) {
        }
        return clusterDetector.state10;
    }

    public static /* synthetic */ double helper10(ClusterDetector clusterDetector) {
        if ((opaqueSeed13 | 1) == 0) {
        }
        return clusterDetector.state5;
    }

    public static /* synthetic */ double helper11(ClusterDetector clusterDetector) {
        if ((opaqueSeed14 & 0) != 0) {
        }
        return clusterDetector.state12;
    }

    public static /* synthetic */ void helper12(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed14 & 0) != 0) {
        }
        clusterDetector.state10 = d;
    }

    public static /* synthetic */ void helper13(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed13 ^ opaqueSeed13) != 0) {
        }
        clusterDetector.state5 = d;
    }

    public static /* synthetic */ double helper14(ClusterDetector clusterDetector) {
        if ((opaqueSeed14 & 0) != 0) {
        }
        return clusterDetector.state9;
    }

    public static /* synthetic */ void helper15(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed13 | 1) == 0) {
        }
        clusterDetector.state2 = d;
    }

    public static /* synthetic */ double helper16(ClusterDetector clusterDetector) {
        if ((opaqueSeed13 ^ opaqueSeed13) != 0) {
        }
        return clusterDetector.state1;
    }

    public static /* synthetic */ void helper17(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed13 | 1) == 0) {
        }
        clusterDetector.state6 = d;
    }

    public static /* synthetic */ double helper18(ClusterDetector clusterDetector) {
        if ((opaqueSeed13 ^ opaqueSeed13) != 0) {
        }
        return clusterDetector.state11;
    }

    public ClusterDetector() {
        if ((opaqueSeed13 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed13 | 1) == 0) {
            throw null;
        }
    }

    public static /* synthetic */ double helper19(ClusterDetector clusterDetector) {
        if ((opaqueSeed13 ^ opaqueSeed13) != 0) {
        }
        return clusterDetector.state6;
    }

    public static /* synthetic */ double helper20(ClusterDetector clusterDetector) {
        if ((opaqueSeed14 & 0) != 0) {
        }
        return clusterDetector.state2;
    }

    /*
     * Unable to fully structure code
     */
    public static void helper21() {
        block61: {
            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
            }
            ClusterDetector.flowTable3 = new int[(1263544225 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (-1397757078 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)];
            ClusterDetector.flowTable3[(-1039188375 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - 539819232] = (1098135006 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * -1637961903;
            ClusterDetector.flowTable3[(-1132792137 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (1453822613 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1516099699 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (103658865 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                throw null;
            }
            v0 = -1456004350 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
            if ((ClusterDetector.opaqueSeed13 | 1) == 0) {
                throw null;
                while (true) {
                    v0 = 1207732307;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    if ((ClusterDetector.opaqueSeed14 & 0) != 0) {
                    }
                    v0 = 2064825713 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    break block61;
                    break;
                }
                while (true) {
                    v0 = 216294937 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    v0 = 1898130111 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    v0 = 1967247371 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl34:
                // 1 sources

                while (true) {
                    v0 = -258538975;
                    break block61;
                    break;
                }
                while (true) {
                    v0 = 1986664094 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl41:
                // 1 sources

                while (true) {
                    v0 = -1631059824 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl45:
                // 1 sources

                while (true) {
                    if ((ClusterDetector.opaqueSeed13 ^ ClusterDetector.opaqueSeed13) != 0) {
                    }
                    v0 = 123566650 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    if ((ClusterDetector.opaqueSeed13 ^ ClusterDetector.opaqueSeed13) != 0) {
                    }
                    v0 = -1386854322 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl59:
                // 1 sources

                while (true) {
                    v0 = 1239483671 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl63:
                // 1 sources

                while (true) {
                    v0 = 1079617848 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    v0 = 138785037 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
                while (true) {
                    v0 = 1051962482;
                    break block61;
                    break;
                }
                while (true) {
                    v0 = -1545058525 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    break block61;
                    break;
                }
                while (true) {
                    v0 = 294423796 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl81:
                // 1 sources

                while (true) {
                    v0 = 1815807020 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) break block61;
                    throw null;
                }
lbl85:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(-1022405589 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (-1022405613 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (319929691 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-2013669325 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(-159438802 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (991717229 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1724114631 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-782092033 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl90:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(-528858672 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (394645839 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-299289524 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (124824279 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(-1899511128 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (1765298289 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1077013425 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (-483125718 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ** continue;
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[595135861 + (916800525 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (192333902 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (-1229198038 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    return;
                }
lbl97:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[684995766 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (684995786 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -151672541 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (30075903 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[1481245874 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1481245862 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-41606437 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (890771113 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl102:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(784686311 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-800683481 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1441168827 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (-507558511 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(-190774411 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (1716558835 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (1898436922 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-1487243775 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl107:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(-1809260440 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-684840375 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -1976811846 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (389438269 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(-841587689 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (1345971933 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = 1048628287 ^ (-405777401 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl112:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[1014730335 + (564642583 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -826598682 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1028296123 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(42248597 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (42248570 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-175897519 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (-627987990 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ** continue;
                    break;
                }
lbl116:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(-1949923302 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (-1949923324 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (308048060 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (1344651466 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[1017060966 - (-692265010 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1360833456 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - -2006087017;
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl121:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(762137654 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (129614631 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -709264346 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1441956150 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[-967861308 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (-967861313 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = 536585298 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1150990661 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl126:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(742065910 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (1611753615 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -544962849 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1917581622 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(1983784102 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (-2117996950 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -1222514725 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (165619423 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl131:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(2030213011 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (1054026159 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-947547246 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (797266999 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[1511503323 ^ (-1204517056 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1874676440 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (-895594516 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ** continue;
                    break;
                }
lbl135:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[-1978751692 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (-1978751705 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1299606404 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (1873642302 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(1717771789 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (1557562623 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (1855690392 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (696164352 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl140:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[-1030902440 - (548302494 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (2027884229 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (479070820 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[-750722536 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (-750722534 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -1529885896 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1244700939 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ** continue;
                    break;
                }
lbl144:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[(-2048714774 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (1914501922 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = 1314819115 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (-1136776814 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(-81391466 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (-81391464 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = 1381631810 - (-2008593386 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl149:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[-17868225 - (348953501 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -1404808455 * (495782181 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[627604168 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (627604175 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1668243747 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (1597342652 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
lbl154:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[-189371353 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (-189371347 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-454798505 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (-439440028 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(1995542761 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-1081311565 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (1992803046 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-1050310701 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ** continue;
                    break;
                }
lbl158:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[1100377528 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1100377546 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (-1479403306 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (993813700 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(505026536 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) - (505026505 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = -604590058 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (-454305722 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ** continue;
                    break;
                }
lbl162:
                // 1 sources

                while (true) {
                    ClusterDetector.flowTable3[1336928408 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (1336928433 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = 1988193689 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13 ^ (-1687237558 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    ClusterDetector.flowTable3[(-940680535 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) + (806467678 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)] = (133602383 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) * (-371480815 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13);
                    if ((ClusterDetector.opaqueSeed13 | 1) != 0) ** continue;
                    throw null;
                }
            }
        }
        switch (v0 * (1946806329 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13) ^ (575168794 + ClusterDetector.opaqueSeed14 ^ ClusterDetector.opaqueSeed13)) {
            case 3: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ double helper22(ClusterDetector clusterDetector) {
        if ((opaqueSeed14 & 0) != 0) {
        }
        return clusterDetector.state7;
    }

    public static /* synthetic */ void helper23(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed14 & 0) != 0) {
        }
        clusterDetector.state1 = d;
    }

    public static /* synthetic */ void helper24(ClusterDetector clusterDetector, double d) {
        if ((opaqueSeed13 ^ opaqueSeed13) != 0) {
        }
        clusterDetector.state12 = d;
    }

    private static /* synthetic */ int $jd0a2f9f0(int n) {
        return (n ^ 0x2FDE65EF) + -203141540;
    }

    private static /* synthetic */ int $jbc4f1ac6(int n) {
        return (n ^ 0xFD13F745) + -1724874570;
    }

    private static /* synthetic */ String[] initStringPool25() {
        return new String[]{"Inconsistent flow at 3204", "Inconsistent flow at 9283", "Inconsistent flow at 20281", "Inconsistent flow at 25552", "Inconsistent flow at 60758"};
    }

    private static /* synthetic */ String[] initStringPool26() {
        return new String[]{"Inconsistent flow at 3204", "Inconsistent flow at 9283", "Inconsistent flow at 20281", "Inconsistent flow at 25552", "Inconsistent flow at 60758"};
    }

    private static /* synthetic */ String[] initStringPool27() {
        return new String[]{"Inconsistent flow at 3204", "Inconsistent flow at 9283", "Inconsistent flow at 20281", "Inconsistent flow at 25552", "Inconsistent flow at 60758"};
    }

    private static /* synthetic */ String[] initStringPool28() {
        return new String[]{"scanRadius", "susScore", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool29() {
        return new String[]{"scanRadius", "susScore", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool30() {
        return new String[]{"scanRadius", "susScore", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool31() {
        return new String[]{"Inconsistent flow at 3204", "Inconsistent flow at 9283", "Inconsistent flow at 20281", "Inconsistent flow at 25552", "Inconsistent flow at 60758"};
    }

    private static /* synthetic */ String[] initStringPool32() {
        return new String[]{"Inconsistent flow at 3204", "Inconsistent flow at 9283", "Inconsistent flow at 20281", "Inconsistent flow at 25552", "Inconsistent flow at 60758"};
    }
}
