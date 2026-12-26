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
import leakestan.MarkerRenderData;
import leakestan.SusScoreRenderer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 * Exception performing whole class analysis ignored.
 */
public class ClusterRingRenderer
extends Record {
    public static /* synthetic */ int state1;
    public double state3;
    public static /* synthetic */ int state3;
    public static ThreadLocal threadState4;
    public double state5;
    public double state6;
    private static int[] flowTable7;
    public double state8;
    private static final /* synthetic */ int opaqueSeed9;
    private static final /* synthetic */ int opaqueSeed10;
    private static final /* synthetic */ long opaqueSeed11;
    private static /* synthetic */ long opaqueSeed12;
    private static /* synthetic */ int opaqueSeed13;
    private static /* synthetic */ String[] stringPool1;
    private static /* synthetic */ String[] stringPool2;
    private static /* synthetic */ String[] stringPool3;
    private static /* synthetic */ String[] stringPool4;
    private static /* synthetic */ String[] stringPool5;
    private static /* synthetic */ String[] stringPool6;
    private static /* synthetic */ String[] stringPool7;
    private static /* synthetic */ String[] stringPool8;

    public static /* synthetic */ double helper1(ClusterRingRenderer clusterRingRenderer) {
        if ((opaqueSeed10 & 0) != 0) {
        }
        return clusterRingRenderer.state6;
    }

    public static /* synthetic */ double helper2(ClusterRingRenderer clusterRingRenderer) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        return clusterRingRenderer.state5;
    }

    /*
     * Unable to fully structure code
     */
    public void f() {
        block30: {
            if ((ClusterRingRenderer.opaqueSeed10 & 0) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[1741879612 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 + (1287204834 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            var4_5 = System.identityHashCode(var7_2) ^ (-1391066991 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            var5_6 = var4_5 ^ (-499732108 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            v0 = var6_7 = System.identityHashCode(var7_2) + (1165647143 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            if (v0 - v0 != 0) {
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                v1 = -312459574 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                    while (true) {
                        if (((var8_1 ^ (-413213694 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) & (1741879605 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) != 0) {
                            v1 = 495371059 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
                            break block30;
                        }
                        v1 = -20878207 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block30;
                        throw null;
                    }
                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed10 & 0) != 0) {
                        }
                        v1 = 1011099621 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        break block30;
                        break;
                    }
                    return;
                }
            } else {
                v1 = 753068078 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                    while (true) {
                        v1 = 203789692 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block30;
                        throw null;
                    }
lbl44:
                    // 1 sources

                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
                        }
                        v1 = -828187624 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        break block30;
                        break;
                    }
lbl50:
                    // 1 sources

                    throw new VerifyError(ClusterRingRenderer.stringPool1[1741879599 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9]);
lbl52:
                    // 1 sources

                    while (true) {
                        var1_8 = ClusterRingRenderer.helper2(this);
                        ((Object[])SusScoreRenderer.helper5((int)(ClusterRingRenderer.flowTable7[1741879601 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (2068287270 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)), null, null, (int)(ClusterRingRenderer.flowTable7[1741879600 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-1836028520 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))))[ClusterRingRenderer.flowTable7[1741879599 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-368295338 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (ClusterRingRenderer.flowTable7[8] ^ (-1846595382 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) ^ (ClusterRingRenderer.flowTable7[1741879597 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (755827991 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))] = var1_8;
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl57:
                    // 1 sources

                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl60:
                    // 1 sources

                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl63:
                    // 1 sources

                    while (true) {
                        ClusterRingRenderer.v1 ^= 773506839 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        throw null;
                    }
lbl66:
                    // 1 sources

                    while (true) {
                        v2 = var6_7;
                        if (v2 - v2 == 0) ** continue;
                        ** continue;
                        break;
                    }
                }
            }
        }
        switch (v1 * (476094397 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (1051206894 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) {
            case 1: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 3: 
            case 5: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public boolean equals(Object object) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) != 0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ClusterRingRenderer.class, "w;f;k;c", "v2", "v3", "v4", "v5"}, this, object);
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public static Object[] helper3() {
        block13: {
            if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
            }
            if ((var0 = (Object[])ClusterRingRenderer.helper5().get()) == null) {
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
            } else lbl-1000:
            // 2 sources

            {
                while (true) {
                    v0 = 1122241033 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                    if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                        throw null;
                    }
                    break block13;
                    break;
                }
            }
            v0 = -474845186 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
            break block13;
lbl15:
            // 1 sources

            while (true) {
                if ((ClusterRingRenderer.opaqueSeed10 & 0) != 0) {
                }
                var0 = new Object[ClusterRingRenderer.flowTable7[68] ^ -900494723];
                ClusterRingRenderer.helper5().set(var0);
                ** continue;
                break;
            }
lbl22:
            // 1 sources

            return var0;
        }
        switch (v0 * (-1382589351 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (570757277 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) {
            case 1: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static {
        stringPool8 = ClusterRingRenderer.initStringPool16();
        stringPool7 = ClusterRingRenderer.initStringPool15();
        stringPool6 = ClusterRingRenderer.initStringPool14();
        stringPool5 = ClusterRingRenderer.initStringPool13();
        stringPool4 = ClusterRingRenderer.initStringPool12();
        stringPool3 = ClusterRingRenderer.initStringPool11();
        stringPool2 = ClusterRingRenderer.initStringPool10();
        stringPool1 = ClusterRingRenderer.initStringPool9();
        opaqueSeed11 = 6476515989750235239L;
        opaqueSeed10 = -1257693223;
        opaqueSeed9 = 484186383;
        ClusterRingRenderer.helper7();
        threadState4 = new ThreadLocal<T>();
        ClusterRingRenderer.N();
        state3 = (Integer)ClusterRingRenderer.helper3()[flowTable7[1741879618 + opaqueSeed10 ^ opaqueSeed9] ^ (1974611959 + opaqueSeed10 ^ opaqueSeed9) ^ (flowTable7[1741879617 + opaqueSeed10 ^ opaqueSeed9] ^ (-1149821356 + opaqueSeed10 ^ opaqueSeed9)) ^ (flowTable7[1741879616 + opaqueSeed10 ^ opaqueSeed9] ^ (766393268 + opaqueSeed10 ^ opaqueSeed9))];
        state1 = (flowTable7[1741879615 + opaqueSeed10 ^ opaqueSeed9] ^ (141201824 + opaqueSeed10 ^ opaqueSeed9)) + MarkerRenderData.state6 ^ (flowTable7[1741879614 + opaqueSeed10 ^ opaqueSeed9] ^ 0x17DBE60B) * MarkerRenderData.state6;
    }

    private static /* synthetic */ CallSite helper4(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        char[] cArray = "\u0000\u001aInconsistent flow at 49108\u0000\u001aInconsistent flow at 26375\u0000\u001aInconsistent flow at 59409\u0000\u001aInconsistent flow at 31656\u0000\u0019Inconsistent flow at 3700\u0000\u0019Inconsistent flow at 2278\u0000\u001aInconsistent flow at 41014\u0000\u001aInconsistent flow at 14430".toCharArray();
        int n = cArray.length;
        int n2 = 1741879606 + opaqueSeed10 ^ opaqueSeed9;
        String[] stringArray = new String[1741879598 + opaqueSeed10 ^ opaqueSeed9];
        int n3 = 1741879606 + opaqueSeed10 ^ opaqueSeed9;
        while (true) {
            if ((opaqueSeed10 & 0) != 0) {
            }
            if (n2 >= n) break;
            char c = cArray[n2++];
            char c2 = cArray[n2++];
            int n4 = c << (1741879622 + opaqueSeed10 ^ opaqueSeed9) | c2;
            char[] cArray2 = new char[n4];
            for (int i = 0; i < n4; ++i) {
                cArray2[i] = cArray[n2 + i];
                if ((opaqueSeed9 | 1) != 0) continue;
                throw null;
            }
            stringArray[n3++] = new String(cArray2);
            Arrays.fill(cArray2, (char)(1741879606 + opaqueSeed10 ^ opaqueSeed9));
            n2 += n4;
        }
        Arrays.fill(cArray, (char)(1741879606 + opaqueSeed10 ^ opaqueSeed9));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    /*
     * Exception decompiling
     */
    public static /* synthetic */ void N() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [3 : 3041->3055)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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
    @Override
    public String toString() {
        if ((opaqueSeed10 & 0) != 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) != 0) {
            if ((opaqueSeed10 & 0) == 0) return ObjectMethods.bootstrap("toString", new MethodHandle[]{ClusterRingRenderer.class, "w;f;k;c", "v2", "v3", "v4", "v5"}, this);
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{ClusterRingRenderer.class, "w;f;k;c", "v2", "v3", "v4", "v5"}, this);
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int hashCode() {
        if ((opaqueSeed10 & 0) != 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) != 0) {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ClusterRingRenderer.class, "w;f;k;c", "v2", "v3", "v4", "v5"}, this);
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void w() {
        block27: {
            if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[1741879601 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 + (396736335 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            var4_5 = System.identityHashCode(var7_2) ^ (-64092669 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            var5_6 = var4_5 + (1020193183 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            v0 = var6_7 = System.identityHashCode(var7_2) + (1842052440 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            if ((v0 ^ v0 ^ 1) != 0) break block27;
            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            if ((ClusterRingRenderer.opaqueSeed10 & 0) != 0) {
            }
            v1 = 644054507 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
            ** GOTO lbl61
        }
        v1 = -725139092 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** GOTO lbl61
        throw null;
        while (true) {
            block28: {
                if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
                }
                if (((var8_1 ^ (1225920502 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) & 1) == 0) break block28;
                v1 = -1677865911 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl61
            }
            v1 = 1701595974 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** GOTO lbl61
            throw null;
        }
        while (true) {
            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
            }
            v1 = 570930911 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** GOTO lbl61
            throw null;
            while (true) {
                v1 = -547197264 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                ** GOTO lbl61
                break;
            }
            while (true) {
                v1 = -1604742283 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** GOTO lbl61
                throw null;
            }
            break;
        }
lbl-1000:
        // 2 sources

        {
            if ((v2 ^ (1741879605 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) != 0) ** continue;
            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            v1 = -1782156751 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
            if (true) ** GOTO lbl61
            block16: while (true) {
                v1 = 1628472858 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
lbl61:
                // 10 sources

                block17: while (true) {
                    switch (v1 * (-187671645 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (-977591200 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) {
                        case 1: 
                        case 6: {
                            var1_8 = ClusterRingRenderer.helper6(this);
                            ((Object[])SusScoreRenderer.helper5((int)(ClusterRingRenderer.flowTable7[1741879606 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (1679373287 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)), null, null, (int)(ClusterRingRenderer.flowTable7[1741879605 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-1266431258 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))))[ClusterRingRenderer.flowTable7[2] ^ (-1012490745 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (ClusterRingRenderer.flowTable7[1741879603 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-663232422 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) ^ (ClusterRingRenderer.flowTable7[1741879602 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-1207246784 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))] = var1_8;
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) return;
                            throw null;
                        }
                        case 3: {
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 2: {
                            throw null;
                        }
                        case 0: {
                            if (var7_2 == var7_2) ** continue;
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 9: {
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) continue block16;
                            throw null;
                        }
                        case 5: {
                            v2 = 1741879606 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                            ** continue;
                        }
                        case 7: {
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) throw new VerifyError(ClusterRingRenderer.stringPool5[1741879602 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9]);
                            throw null;
                        }
                        case 8: {
                            v1 = -620307548 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) continue block17;
                            throw null;
                        }
                        case 4: {
                            v2 = 1;
                            continue block15;
                        }
                    }
                    break;
                }
                break;
            }
        }
        throw null;
    }

    public static /* synthetic */ ThreadLocal helper5() {
        if ((opaqueSeed9 | 1) == 0) {
        }
        return threadState4;
    }

    public static /* synthetic */ double helper6(ClusterRingRenderer clusterRingRenderer) {
        if ((opaqueSeed10 & 0) != 0) {
        }
        return clusterRingRenderer.state3;
    }

    /*
     * Unable to fully structure code
     */
    public void k() {
        block25: {
            block26: {
                if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
                }
                var8_1 = (int)System.nanoTime();
                var7_2 = new int[1741879615 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9];
                var2_3 = System.identityHashCode(var7_2);
                var3_4 = var2_3 + 1420937710;
                var4_5 = System.identityHashCode(var7_2) ^ (-183997458 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                var5_6 = var4_5 + (-1237565777 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                var6_7 = System.identityHashCode(var7_2) + (225323577 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if (var5_6 - var4_5 - (-1237565777 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) == 0) break block26;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                v0 = 1586174019 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block25;
lbl16:
                // 1 sources

                while (true) {
                    if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    }
                    throw new VerifyError(ClusterRingRenderer.stringPool6[1741879601 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9]);
                }
            }
            if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
            }
            if (((var8_1 ^ (-1064018846 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) & 1) != 0) {
                v0 = 565988311 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
            } else {
                if ((ClusterRingRenderer.opaqueSeed10 & 0) != 0) {
                }
                v0 = 313517954 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
lbl34:
                    // 1 sources

                    while (true) {
                        v0 = -2025409074 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block25;
                        throw null;
                    }
                    throw new VerifyError(ClusterRingRenderer.stringPool7[1741879606 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9]);
                    while (true) {
                        v0 = 996389133 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block25;
                        throw null;
                    }
                    while (true) {
                        v0 = 739724440 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block25;
                        throw null;
                    }
lbl48:
                    // 1 sources

                    return;
lbl50:
                    // 1 sources

                    while (true) {
                        var1_8 = ClusterRingRenderer.helper1(this);
                        ((Object[])SusScoreRenderer.helper5((int)(ClusterRingRenderer.flowTable7[1741879596 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-1740421930 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)), null, null, (int)(ClusterRingRenderer.flowTable7[1741879595 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (1027889544 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))))[ClusterRingRenderer.flowTable7[1741879594 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (1098477032 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (ClusterRingRenderer.flowTable7[1741879593 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (1193758886 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) ^ (ClusterRingRenderer.flowTable7[1741879592 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-1717143797 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))] = var1_8;
                        ** continue;
                        break;
                    }
lbl54:
                    // 1 sources

                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl57:
                    // 1 sources

                    while (true) {
                        if ((var3_4 - var2_3 - (-1822117624 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (1741879605 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) != 0) ** continue;
                        ** continue;
                        break;
                    }
lbl60:
                    // 1 sources

                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
                }
            }
        }
        switch (v0 * -22824893 ^ (660223773 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) {
            case 3: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 4: 
            case 5: {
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
     */
    public void c() {
        block26: {
            if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[1741879597 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (-242088780 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            var4_5 = System.identityHashCode(var7_2) ^ (1550281275 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            var5_6 = var4_5 + (505299067 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            v0 = var6_7 = System.identityHashCode(var7_2) + (796982699 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            if (v0 - v0 != 0) {
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                if ((ClusterRingRenderer.opaqueSeed10 & 0) != 0) {
                }
                v1 = -285546289 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                        }
                        throw new VerifyError(ClusterRingRenderer.stringPool8[1741879603 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9]);
                    }
lbl27:
                    // 1 sources

                    while (true) {
                        if (((var8_1 ^ (-1381120284 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) & (1741879605 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) != 0) {
                            v1 = 432130661 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
                        } else {
                            v1 = -1264391152;
                            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
                        }
                        break;
                    }
                }
            } else {
                v1 = -322433448 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                    throw null;
                    while (true) {
                        v1 = 680863233 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block26;
                        throw null;
                    }
lbl45:
                    // 1 sources

                    return;
lbl47:
                    // 1 sources

                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl50:
                    // 1 sources

                    while (true) {
                        var1_8 = ClusterRingRenderer.helper8(this);
                        ((Object[])SusScoreRenderer.helper5((int)(ClusterRingRenderer.flowTable7[15] ^ (133311570 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)), null, null, (int)(ClusterRingRenderer.flowTable7[1741879622 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-1647653446 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))))[ClusterRingRenderer.flowTable7[1741879621 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (1246321644 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (ClusterRingRenderer.flowTable7[1741879620 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (-143511180 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) ^ (ClusterRingRenderer.flowTable7[1741879619 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9] ^ (693594724 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9))] = var1_8;
                        ** continue;
                        break;
                    }
lbl54:
                    // 1 sources

                    while (true) {
                        if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
                }
            }
        }
        switch (v1 * (-849177777 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) ^ (-1798344797 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) {
            case 3: 
            case 4: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public ClusterRingRenderer(double d, double d2, double d3, double d4) {
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state3 = d;
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state5 = d2;
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state6 = d3;
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state8 = d4;
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void helper7() {
        block102: {
            if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
            }
            ClusterRingRenderer.flowTable7 = new int[1999528287 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (1999528356 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)];
            ClusterRingRenderer.flowTable7[(1782428517 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (732958510 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1194008508 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (832596422 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            ClusterRingRenderer.flowTable7[(69211576 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-824002693 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (721780237 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-58698621 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
            if ((ClusterRingRenderer.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            v0 = 2029375132 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
            break block102;
lbl11:
            // 1 sources

            while (true) {
                if ((ClusterRingRenderer.opaqueSeed10 & 0) != 0) {
                }
                v0 = 74268091 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1194223610 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
            while (true) {
                v0 = -1614863266 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
            while (true) {
                v0 = -517464507 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
lbl27:
            // 1 sources

            while (true) {
                v0 = 1624388171 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
            while (true) {
                v0 = -1978707487 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl34:
            // 1 sources

            while (true) {
                v0 = -420194703 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl38:
            // 1 sources

            while (true) {
                if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
                }
                v0 = -1803551222;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl45:
            // 1 sources

            while (true) {
                v0 = 1437638950 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl49:
            // 1 sources

            while (true) {
                v0 = 845907344 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
            while (true) {
                if ((ClusterRingRenderer.opaqueSeed9 ^ ClusterRingRenderer.opaqueSeed9) != 0) {
                }
                v0 = 2106497100;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl59:
            // 1 sources

            while (true) {
                v0 = 538771512 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1130508238 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 377208595 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -1801071847 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
lbl74:
            // 1 sources

            while (true) {
                v0 = 1032656085 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -1209864017 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -1340745290 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl86:
            // 1 sources

            while (true) {
                v0 = -1864787219 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 2088896200 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 440920383 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl98:
            // 1 sources

            while (true) {
                v0 = 1902163875 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl102:
            // 1 sources

            while (true) {
                v0 = -812741376 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 782191972 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
lbl109:
            // 1 sources

            while (true) {
                v0 = -19406142 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -1573721038 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
            while (true) {
                v0 = 133789159 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                break block102;
                break;
            }
            while (true) {
                v0 = -922467340 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl123:
            // 1 sources

            while (true) {
                v0 = -348220547 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1834254167 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 968940681 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) break block102;
                throw null;
            }
lbl135:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(1576054709 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (1576054646 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1237149644 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-1898290212 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[1942424060 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (1942424053 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-157822191 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (-466519730 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl139:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(13755186 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-1793335473 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-2031704960 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (783804055 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-1699028075 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (2028794069 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -1636695570 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-1357863673 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl144:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[2140293663 + (-408384224 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1887647878 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (1837641462 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-930520594 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - 1632540852] = 522985589 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ -697874404;
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl149:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[848623946 + (481165324 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (937785171 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (728270003 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-110427447 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (-110427465 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1084277291 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-931042173 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl154:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(1935361808 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-2011033777 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 1979252245 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (22457996 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(236706449 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - -537337041] = (-1634069321 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-973220877 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl159:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[533002768 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (533002753 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 1876830618 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-916625035 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[-263241590 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-263241596 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-648802995 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (660082656 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl163:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[-401049709 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-401049750 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -325894522 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-352277255 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[-1365954627 + (-1733449331 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1182337831 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (128508791 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-1416300557 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (549753505 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 1749321279 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-1329076402 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[288937930 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (288937941 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 2105688115 ^ (851171269 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-407128181 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * 1836536435] = (1399189609 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (38721151 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                return;
            }
lbl170:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[-740600239 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-740600275 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -1284717291 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-432453654 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(33589371 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-1813170226 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 1543848639 - (446164801 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl175:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[-1511387808 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-1511387815 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1578632418 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-764792587 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[1243541984 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (1243541941 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (612982472 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1669889015 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl179:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[759593819 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (759593779 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1898661674 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (1411932889 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[1326715932 ^ (-1631654586 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -2067409736 ^ (-431703305 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl183:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(1792288229 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (1792288229 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-803584157 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (369204376 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(51648926 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-1831229744 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1890312446 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1975718941 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl188:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(1480258249 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-917853731 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (698037999 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-889266380 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(1223236805 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (1292149707 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (45651239 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1549102921 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl193:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(430943039 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * -433833337] = (1316964697 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (1419001587 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(1248644159 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (1266741809 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-841200525 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (197025257 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl198:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[360000336 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (360000304 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -1665176394 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-1274989130 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[-132963312 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-132963308 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1265511106 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (2085099914 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl202:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[85537880 - (1690045799 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-861026378 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1005152191 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[-454450922 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-454450924 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 699084455 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-2000955926 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl206:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[1918814332 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (1918814367 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 260062310 * (316498209 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(546392439 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-261098213 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (811099885 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-517758959 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl211:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(505819622 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (648315021 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -1361707320 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-252908197 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[1253954113 + (-191556351 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1579283248 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (306844065 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl215:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(-86015628 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-1333629857 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1517440556 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-1644908032 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(1355445998 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (28637549 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -2002563649 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (883172101 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl220:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(1914441439 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-557621305 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1044874159 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + 1985179509;
                ClusterRingRenderer.flowTable7[(1958669835 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (556716633 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1921735955 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1628534621 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl225:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(-1687690473 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-91890370 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 1859640472 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (1347900011 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(43901928 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-1823482755 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1214313984 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (673892669 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl229:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[961457889 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (961457957 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-541685784 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (-305984128 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(122542406 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-1545721035 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -1002922204 + (-2091981620 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl234:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(941322909 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-722739951 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-985591612 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (709152612 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(2056107653 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (2056107607 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (895596173 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - -346431047;
                ** continue;
                break;
            }
lbl238:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[-1882840640 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-1882840631 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (1908491736 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1012807377 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[-609226099 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-609226117 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 768264779 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (1523668311 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl243:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(9283047 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (9283044 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (972849581 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (-1927093914 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-2017499303 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (237918480 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1708526395 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (395244556 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl248:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(-946032025 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (-946032086 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1052870841 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (2072260325 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-1154630759 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-624950031 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-925770167 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (1646067208 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl252:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[-1012419913 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-1012419849 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1821147447 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1962352997 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(472635387 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (1284057927 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 2094804109 * (1639836167 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl257:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(991319420 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (1524067018 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -1060855428 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (-627189762 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[1045643424 - (1837513119 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-969865235 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (-936777571 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl261:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(183814013 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (183813943 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 1468457550 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (668971396 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(-1889975059 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-85193113 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -70549196 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (685014241 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl266:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(1586805005 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-1763889619 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-1489432452 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (-1289425074 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[-800436684 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ -1718651075] = (-97362358 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (-1164306986 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl270:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[(1126036757 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (1389349725 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (-899072541 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (2139816695 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(560622033 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) * (-2070298241 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 774168174 * (418016287 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl275:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[519770775 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (519770767 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = (96021633 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) - (544215841 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(775782984 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + 6636769] = 714852387 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9 ^ (764535278 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ** continue;
                break;
            }
lbl279:
            // 1 sources

            while (true) {
                ClusterRingRenderer.flowTable7[650676700 - (-2062847778 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = -400780553 + (-250205365 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                ClusterRingRenderer.flowTable7[(917821390 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9) + (1597565084 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)] = 327996326 - (7548426 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9);
                if ((ClusterRingRenderer.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch (v0 * 1975205927 ^ (696453810 + ClusterRingRenderer.opaqueSeed10 ^ ClusterRingRenderer.opaqueSeed9)) {
            case 23: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 27: {
                ** continue;
            }
            case 24: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 31: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 29: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 21: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 30: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 28: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 26: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 25: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ double helper8(ClusterRingRenderer clusterRingRenderer) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        return clusterRingRenderer.state8;
    }

    private static /* synthetic */ int $j98ea9b24(int n) {
        return (n ^ 0xDAD5F142) + -1988459864;
    }

    private static /* synthetic */ int $j480776bc(int n) {
        return (n ^ 0xED69E71) + -752237599;
    }

    private static /* synthetic */ String[] initStringPool9() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }

    private static /* synthetic */ String[] initStringPool10() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }

    private static /* synthetic */ String[] initStringPool11() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }

    private static /* synthetic */ String[] initStringPool12() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }

    private static /* synthetic */ String[] initStringPool13() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }

    private static /* synthetic */ String[] initStringPool14() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }

    private static /* synthetic */ String[] initStringPool15() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }

    private static /* synthetic */ String[] initStringPool16() {
        return new String[]{"Inconsistent flow at 49108", "Inconsistent flow at 26375", "Inconsistent flow at 59409", "Inconsistent flow at 31656", "Inconsistent flow at 3700", "Inconsistent flow at 2278", "Inconsistent flow at 41014", "Inconsistent flow at 14430"};
    }
}
