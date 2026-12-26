/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  meteordevelopment.meteorclient.addons.MeteorAddon
 *  meteordevelopment.meteorclient.systems.modules.Category
 *  meteordevelopment.meteorclient.systems.modules.Modules
 */
package leakestan;

import java.util.Random;
import leakestan.MarkerTextRenderer;
import leakestan.TeleportMarkerRenderer;
import leakestan.internal.PoolBootstrap;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

/*
 * Exception performing whole class analysis ignored.
 */
public class LeakestanAddon
extends MeteorAddon {
    public static Category CATEGORY;
    public static Category ESP;
    public static /* synthetic */ int opaqueSeedJ;
    public static /* synthetic */ int opaqueSeedK;
    public static int state1;
    public transient int opaqueStateX = 1899153048;
    private static String g;

    /*
     * Unable to fully structure code
     */
    public LeakestanAddon() {
        block7: {
            block8: {
                var1_1 = TeleportMarkerRenderer.slotsArray1();
                break block8;
lbl3:
                // 1 sources

                while (true) {
                    if (PoolBootstrap.check() != null) {
                        TeleportMarkerRenderer.registerSlots17(new PoolBootstrap[4]);
                    }
                    return;
                }
                while (true) {
                    v0 = 1913238440 ^ (1939355416 ^ Integer.parseInt("135119292"));
                    break block7;
                    break;
                }
lbl10:
                // 1 sources

                block2: while (true) {
                    var4_2 = LeakestanAddon.flowGate(v1, 998588922);
                    if (var1_1 == null) ** continue;
lbl13:
                    // 2 sources

                    while (true) {
                        v2 = 1899153048;
                        if (var1_1 != null) lbl-1000:
                        // 2 sources

                        {
                            while (true) {
                                continue;
                                break;
                            }
                        }
                        v2 = v2 ^ LeakestanAddon.state1;
                        ** continue;
                        this.opaqueStateX = v2;
                        v1 = LeakestanAddon.flowGate(var4_2, 1452227016);
                        if (var1_1 != null) continue block2;
                        var4_2 = v1;
                        ** continue;
                        break;
                    }
                    break;
                }
            }
            var4_2 = 1004207699 ^ 163838629;
            super();
            v1 = var4_2;
            if (var1_1 != null) ** break;
            ** while (true)
        }
        var4_2 = v1;
        ** while (true)
    }

    /*
     * Exception decompiling
     */
    public void onInitialize() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [24[UNCONDITIONALDOLOOP]], but top level block is 25[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    public void onRegisterCategories() {
        block6: {
            block7: {
                block5: {
                    var1_1 = TeleportMarkerRenderer.slotsArray1();
                    ** GOTO lbl14
                    while (true) {
                        var4_2 = v0 ^ var4_2;
                        ** GOTO lbl11
                        break;
                    }
                    while (true) {
                        break block5;
                        break;
                    }
lbl8:
                    // 2 sources

                    while (true) {
                        block8: {
                            var4_2 = v0 ^ v1;
                            if (var1_1 == null) break block8;
lbl11:
                            // 2 sources

                            Modules.registerCategory((Category)LeakestanAddon.CATEGORY);
                            if (var1_1 == null) break block6;
lbl14:
                            // 2 sources

                            v0 = 448159736;
                            break block7;
                        }
                        v0 = 1278635701;
                        if (var1_1 == null) ** continue;
                        break block7;
                        break;
                    }
                }
                var4_2 = v0;
                return;
            }
            v1 = 247340329 ^ 754137614;
            ** GOTO lbl8
        }
        v0 = 1520958282;
        if (true) ** GOTO lbl32
        do {
            v0 = v0 ^ v1;
            if (var1_1 == null) ** continue;
lbl32:
            // 2 sources

            v1 = var4_2;
        } while (var1_1 == null);
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    public String getPackage() {
        int n;
        PoolBootstrap[] poolBootstrapArray = TeleportMarkerRenderer.slotsArray1();
        int n2 = 1571006844;
        do {
            n = n2 ^ (0x5B72960F ^ 0x2CF33A0E);
            n2 = 0x50AB9442 ^ n;
        } while (poolBootstrapArray != null);
        n = n2;
        return "leakestan";
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        if (LeakestanAddon.Z() == null) {
            LeakestanAddon.K("E6uRK");
        }
        state1 = 0;
        int n = 0x7FBAA3B7 ^ (0x3EE92815 ^ Integer.parseInt("135119292"));
        int n2 = new Random(-2062678425091180131L).nextInt();
        state1 = 0x24883684 ^ n2;
        n = 0x734F96DE ^ n;
        opaqueSeedK = LeakestanAddon.opaqueGate();
        opaqueSeedJ = 1429751397 + MarkerTextRenderer.state7 ^ 1053787167 * MarkerTextRenderer.state7;
        n = 0x725C1D48 ^ n;
        Category category = new Category("Leakestan Addon V7");
        CATEGORY = category;
        ESP = category;
        n = 0x1B187A8B ^ n;
    }

    /*
     * Exception decompiling
     */
    public static /* synthetic */ int opaqueGate() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [66[CATCHBLOCK]], but top level block is 13[SWITCH]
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

    public static int flowGate(int n, int n2) {
        return n ^ n2;
    }

    public static void K(String string) {
        g = string;
    }

    public static String Z() {
        return g;
    }
}
