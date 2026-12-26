/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  meteordevelopment.meteorclient.events.render.Render3DEvent
 *  meteordevelopment.meteorclient.renderer.Renderer3D
 *  meteordevelopment.meteorclient.renderer.ShapeMode
 *  meteordevelopment.meteorclient.renderer.text.TextRenderer
 *  meteordevelopment.meteorclient.utils.render.NametagUtils
 *  meteordevelopment.meteorclient.utils.render.color.Color
 *  meteordevelopment.meteorclient.utils.render.color.SettingColor
 *  net.minecraft.class_1923
 *  org.joml.Vector3d
 */
package leakestan;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import leakestan.BaseFinderModule;
import leakestan.BaseSiteDetector;
import leakestan.BlockEntityDetector;
import leakestan.ChunkAlertRegistry;
import leakestan.ModuleHelper001;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.renderer.Renderer3D;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.utils.render.NametagUtils;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.class_1923;
import org.joml.Vector3d;

/*
 * Exception performing whole class analysis ignored.
 */
public class DetectHelper001 {
    public static double state1;
    public static int state2;
    public static int[] flowTable3;
    public static List state4;
    public static List state5;
    public static Random state6;
    public static List state7;
    public static /* synthetic */ int state8;
    public static double state9;
    public static char[] state10;
    public static double state11;
    public static double state12;
    public static double state13;
    public static double state14;
    public static double state15;
    private static final /* synthetic */ int opaqueSeed16;
    private static final /* synthetic */ int opaqueSeed17;
    private static final /* synthetic */ long opaqueSeed18;
    private static /* synthetic */ int opaqueSeed19;
    private static /* synthetic */ long opaqueSeed20;

    public static /* synthetic */ char[] helper1() {
        if ((opaqueSeed17 & 0) != 0) {
        }
        return state10;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        opaqueSeed18 = 9087143519331402625L;
        opaqueSeed17 = -1321126989;
        opaqueSeed16 = -492006847;
        DetectHelper001.helper3();
        state12 = 2.0;
        state9 = 5.0;
        state13 = 14.0;
        state2 = flowTable3[829120267 + opaqueSeed17 ^ opaqueSeed16] ^ (-1015086840 + opaqueSeed17 ^ opaqueSeed16);
        state15 = 60.0;
        state8 = BaseFinderModule.state60 * (flowTable3[829120237 + opaqueSeed17 ^ opaqueSeed16] ^ (-663464615 + opaqueSeed17 ^ opaqueSeed16)) ^ ModuleHelper001.state4 + (flowTable3[829120249 + opaqueSeed17 ^ opaqueSeed16] ^ (915527476 + opaqueSeed17 ^ opaqueSeed16));
        char[] cArray = new char[flowTable3[829120402 + opaqueSeed17 ^ opaqueSeed16] ^ (-862870211 + opaqueSeed17 ^ opaqueSeed16)];
        long l = (long)(flowTable3[829120401 + opaqueSeed17 ^ opaqueSeed16] ^ (-1850790552 + opaqueSeed17 ^ opaqueSeed16) ^ state8) & (0x7E1C04E26B423C7EL ^ opaqueSeed18) ^ (0xE02B7D5BEBF7BF94L ^ opaqueSeed18);
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[829120262 + opaqueSeed17 ^ opaqueSeed16] ^ (1654358820 + opaqueSeed17 ^ opaqueSeed16)) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[829120234 + opaqueSeed17 ^ opaqueSeed16] ^ (1953348219 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120400 + opaqueSeed17 ^ opaqueSeed16] ^ (-29040284 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120230 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1005986764 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120263 + opaqueSeed17 ^ opaqueSeed16] ^ (1366956088 + opaqueSeed17 ^ opaqueSeed16) ^ (int)l & (flowTable3[829120252 + opaqueSeed17 ^ opaqueSeed16] ^ (162343303 + opaqueSeed17 ^ opaqueSeed16)));
        l = l * -3372029247567499371L + ((long)(flowTable3[829120239 + opaqueSeed17 ^ opaqueSeed16] ^ (-1944157186 + opaqueSeed17 ^ opaqueSeed16)) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[829120228 + opaqueSeed17 ^ opaqueSeed16] ^ (1609611306 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120266 + opaqueSeed17 ^ opaqueSeed16] ^ (1676342672 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120260 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (243516209 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120226 + opaqueSeed17 ^ opaqueSeed16] ^ 0x80957B02 ^ (int)l & (flowTable3[829120232 + opaqueSeed17 ^ opaqueSeed16] ^ 0x222DDC13));
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[829120223 + opaqueSeed17 ^ opaqueSeed16] ^ (-679351645 + opaqueSeed17 ^ opaqueSeed16)) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[829120258 + opaqueSeed17 ^ opaqueSeed16] ^ (2035058199 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120257 + opaqueSeed17 ^ opaqueSeed16] ^ (-1024270846 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120225 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (683946777 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120242 + opaqueSeed17 ^ opaqueSeed16] ^ (-1354366089 + opaqueSeed17 ^ opaqueSeed16) ^ (int)l & (flowTable3[829120251 + opaqueSeed17 ^ opaqueSeed16] ^ (-1152834687 + opaqueSeed17 ^ opaqueSeed16)));
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[829120404 + opaqueSeed17 ^ opaqueSeed16] ^ 0x9B32FA0D) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[250] ^ (-1363755272 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120229 + opaqueSeed17 ^ opaqueSeed16] ^ (1794189895 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120221 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (777997478 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120217 + opaqueSeed17 ^ opaqueSeed16] ^ (-465674586 + opaqueSeed17 ^ opaqueSeed16) ^ (int)l & (flowTable3[829120398 + opaqueSeed17 ^ opaqueSeed16] ^ (-133257924 + opaqueSeed17 ^ opaqueSeed16)));
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[829120227 + opaqueSeed17 ^ opaqueSeed16] ^ 0xD4515DAF) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[829120397 + opaqueSeed17 ^ opaqueSeed16] ^ (1009729175 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120243 + opaqueSeed17 ^ opaqueSeed16] ^ (187724611 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120219 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-10352685 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120268 + opaqueSeed17 ^ opaqueSeed16] ^ 0x2F2D158C ^ (int)l & (flowTable3[204] ^ (-26884057 + opaqueSeed17 ^ opaqueSeed16)));
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[223] ^ (-151979792 + opaqueSeed17 ^ opaqueSeed16)) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[829120250 + opaqueSeed17 ^ opaqueSeed16] ^ (216825107 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120256 + opaqueSeed17 ^ opaqueSeed16] ^ (723232254 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120238 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (962451244 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120233 + opaqueSeed17 ^ opaqueSeed16] ^ (365711414 + opaqueSeed17 ^ opaqueSeed16) ^ (int)l & (flowTable3[829120241 + opaqueSeed17 ^ opaqueSeed16] ^ (380948673 + opaqueSeed17 ^ opaqueSeed16)));
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[829120222 + opaqueSeed17 ^ opaqueSeed16] ^ (-711287836 + opaqueSeed17 ^ opaqueSeed16)) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[829120253 + opaqueSeed17 ^ opaqueSeed16] ^ (-521228462 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120248 + opaqueSeed17 ^ opaqueSeed16] ^ (1913297304 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120265 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-167483342 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120246 + opaqueSeed17 ^ opaqueSeed16] ^ (-42376725 + opaqueSeed17 ^ opaqueSeed16) ^ (int)l & (flowTable3[829120245 + opaqueSeed17 ^ opaqueSeed16] ^ (-1654080844 + opaqueSeed17 ^ opaqueSeed16)));
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[829120231 + opaqueSeed17 ^ opaqueSeed16] ^ (812817891 + opaqueSeed17 ^ opaqueSeed16)) & (0x7E1C04E26B423C7EL ^ opaqueSeed18)) + (long)(flowTable3[235] ^ (1901008934 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120261 + opaqueSeed17 ^ opaqueSeed16] ^ (-213625410 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[829120224 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (473346489 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120259 + opaqueSeed17 ^ opaqueSeed16] ^ (-1866611745 + opaqueSeed17 ^ opaqueSeed16) ^ (int)l & (flowTable3[829120254 + opaqueSeed17 ^ opaqueSeed16] ^ (807417882 + opaqueSeed17 ^ opaqueSeed16)));
        l = l * (0xAF2821A14A3F2C14L ^ opaqueSeed18) + ((long)(flowTable3[243] ^ (-1806336734 + opaqueSeed17 ^ opaqueSeed16)) & 0xFFFFFFFFL) + (long)(flowTable3[829120220 + opaqueSeed17 ^ opaqueSeed16] ^ (922480468 + opaqueSeed17 ^ opaqueSeed16));
        l ^= l >>> (flowTable3[829120244 + opaqueSeed17 ^ opaqueSeed16] ^ (1538324189 + opaqueSeed17 ^ opaqueSeed16));
        cArray[DetectHelper001.flowTable3[226] ^ (146332999 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (char)(flowTable3[829120236 + opaqueSeed17 ^ opaqueSeed16] ^ (-629421805 + opaqueSeed17 ^ opaqueSeed16) ^ (int)l & (flowTable3[829120399 + opaqueSeed17 ^ opaqueSeed16] ^ (-1147646245 + opaqueSeed17 ^ opaqueSeed16)));
        state10 = new String(cArray).toCharArray();
        state6 = new Random();
        state7 = new ArrayList<E>();
        state5 = new ArrayList<E>();
        state4 = new ArrayList<E>();
        state1 = 0.0;
        state14 = 0.0;
        state11 = 0.0;
    }

    /*
     * Exception decompiling
     */
    public static void P(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [127[UNCONDITIONALDOLOOP]], but top level block is 243[SIMPLE_IF_TAKEN]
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

    public static /* synthetic */ List helper2() {
        if ((opaqueSeed16 | 1) == 0) {
        }
        return state7;
    }

    /*
     * Unable to fully structure code
     */
    public static void helper3() {
        block103: {
            if ((DetectHelper001.opaqueSeed16 ^ DetectHelper001.opaqueSeed16) != 0) {
            }
            DetectHelper001.flowTable3 = new int[-201941118 - (1612240979 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
            DetectHelper001.flowTable3[(1754250912 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (888012586 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1536241597 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-228438052 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
            DetectHelper001.flowTable3[(-985313593 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-985306653 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1662540031 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (621652203 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                throw null;
            }
            v0 = -639000890;
            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                throw null;
lbl12:
                // 1 sources

                while (true) {
                    v0 = 1427826659 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -2094117754 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 1378106389 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -1966166073 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = -586142956;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1681526327 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl34:
                // 1 sources

                while (true) {
                    if ((DetectHelper001.opaqueSeed16 ^ DetectHelper001.opaqueSeed16) != 0) {
                    }
                    v0 = 1364783472 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1618042820 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl45:
                // 1 sources

                while (true) {
                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                    }
                    v0 = -612571923;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 2064444993 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -1984325845 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 2137300623 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -268995352;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 1787189216 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl71:
                // 1 sources

                while (true) {
                    if ((DetectHelper001.opaqueSeed17 & 0) != 0) {
                    }
                    v0 = 2124598300 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 1564165928 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl81:
                // 1 sources

                while (true) {
                    v0 = 1671883794 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl85:
                // 1 sources

                while (true) {
                    v0 = 1692180841 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 2010087795 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 2146361528 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 2000895822 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 1506122330 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1481636991 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -83992583;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl112:
                // 1 sources

                while (true) {
                    v0 = 1642395035 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1501188273 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1391340044 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl124:
                // 1 sources

                while (true) {
                    v0 = 1353752126 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -718287791;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl132:
                // 1 sources

                while (true) {
                    v0 = 1535609037 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block103;
                    throw null;
                }
lbl136:
                // 1 sources

                while (true) {
                    v0 = -2120730646 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                    break block103;
                    break;
                }
lbl139:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[728906745 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 1042283813] = (-192467239 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (885556213 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1988248823 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1742477319 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 439998992 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-516482819 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl144:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-2035727021 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-2035727024 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1838848849 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1818637903 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1613756209 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -203573185] = (-16601236 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1983463597 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl149:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1974496155 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (667757927 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (2038335350 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * -1676777351;
                    DetectHelper001.flowTable3[-394254118 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-394254129 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1539397399 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1217327103 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl153:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[128021325 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (128021360 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (833713901 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-288078133 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1105596742 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -1913147356] = 196718365 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 1550464947;
                    ** continue;
                    break;
                }
lbl157:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1606688333 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1035575086 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1874408173 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1216125157 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[73067036 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (73067054 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1458989902 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1415583838 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl162:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1121425634 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1121425710 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-720651668 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (965771113 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(48313927 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-335316603 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -555515350 * (-1925795041 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl167:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-101422613 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 1826199481] = (-81648036 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1498709248 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1468838073 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -362711402] = (-1910368938 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1835025311 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl172:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(260846263 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (260844997 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (164638450 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1193280257 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1385592681 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1385592439 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-400936996 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (227479495 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl176:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1963661062 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1963660897 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-820024354 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (705606649 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1243787188 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1243786875 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1506775903 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-824839175 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl181:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(75955473 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1728669566 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1119907017 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1066601497 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(481098341 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1453627091 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-136338408 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-692537826 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl186:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(105914762 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1758627779 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -2031081933 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1331126832 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[767525344 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (767525085 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (502019518 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1228504525 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl191:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-769094379 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1227804513 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (980512626 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-869497135 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-628122467 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-640721055 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (163738652 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (2062325262 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl195:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-1060973983 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-591738180 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1813168606 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1042604389 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1434245179 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1208008940 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1059315019 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 1238701305;
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl200:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(761946703 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1880307181 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -553108883 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-789226333 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1845053823 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1845053762 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1272717336 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1466694806 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-512397561 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 1880764468] = 1507223399 * (2102278993 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1812187565 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1812187676 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1934613934 * (1120580433 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(2010026623 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (2010026624 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1097427189 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (349829114 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-490002438 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-490002559 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-383978034 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1067523433 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(2009636093 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (632618017 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1570426220 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1148780123 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1590221394 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1590221740 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1966969759 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -419465473;
                    DetectHelper001.flowTable3[2022773796 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (2022773520 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (762633694 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-622133409 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1057948482 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1057947747 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1003199855 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * -115197217;
                    DetectHelper001.flowTable3[(1601882325 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1040371699 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1554719952 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (458507886 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-311951278 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (2084750043 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1798297458 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-13808727 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1087396515 - (-1404959964 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-296043437 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1495617331 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(162485637 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 1482431173] = -293047237 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (655297962 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1893162357 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-2024732365 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (281056950 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1910722166 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1032955240 * (1860062075 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (476376707 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1651615891 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[661094384 ^ (344635934 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1923637247 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (2066253915 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(913759815 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 1425617887] = (-987039516 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1071137029 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[2034862123 + (-1294354739 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-312230204 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-634474529 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(285169286 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1787116173 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1847060785 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1476934497 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1646179121 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1646179089 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -428959513 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-392372611 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1695033709 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (42321584 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-796628578 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1761040083 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[417875236 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (417875522 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (931087579 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1300053288 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2025449252 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (372735987 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-168528785 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 1799689273;
                    DetectHelper001.flowTable3[(298143892 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (298144489 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (821743917 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1730475452 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2059562869 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-2059562861 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -86755340 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (357338575 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1821592570 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-618596475 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1820290111 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1998365617 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-853345100 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1943591671 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (717989997 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1352934972 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(896823342 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (2102380271 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 457086408 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (319495725 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-474583362 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + -1985687472] = (-1256887594 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (384417274 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-672794513 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-672794268 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (2045686357 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-711151193 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(796266588 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (796267466 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 258315121 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -1151794198;
                    DetectHelper001.flowTable3[-1340831417 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1340831651 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 571337383 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1634143644 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-380553642 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-380554901 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1588585319 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1747591130 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1987760445 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1987753550 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1197409481 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-2077071410 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(558177764 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (558177806 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (987208909 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -594757726;
                    DetectHelper001.flowTable3[-124475211 ^ (1761019522 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-651957151 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1811807503 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1889146497 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (753108664 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1064489724 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1078253611 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1198058307 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1198058332 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1918360187 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (2046062549 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-615651877 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 1847823153] = (-1930157180 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (579821401 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(316288875 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1969001912 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1355632532 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1315581609 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-631101100 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1021612030 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1748369907 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1429540880 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1912049970 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1912042987 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1338807194 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-375746887 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(463777156 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (463777190 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1461765776 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1935174889 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1546352528 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1546352612 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -142628431 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1997828260 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(573926912 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-867043463 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1972983789 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (19574088 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2130332276 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-2130332394 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1374225062 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-467732705 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1954629993 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (687623947 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (57907699 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (140705879 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1322810105 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1322810283 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1471340187 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-572995221 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1420366989 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1596123191 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1765448161 + (-46425748 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-334454301 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-334454281 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -723508635 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1134203859 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[941111992 + (1946821693 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -986208708 ^ (96191306 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(763547028 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (763546878 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (924617544 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-178340621 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-688558179 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1971792045 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-101195281 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-534042271 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1240235346 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1240235352 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1023708928 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-985318074 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2112066967 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (38772773 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 261427718 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1856649788 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(931569409 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (931569343 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1645731225 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (991474625 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(930334385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (930333106 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-374007921 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-644860158 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1489276912 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1489276821 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1805259551 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-732248744 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(655011316 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1987242581 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 695533383 ^ (-140015948 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(896541559 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + -69059677] = -966353363 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1293916197 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1999792098 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1999792202 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1355158239 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1008506961 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(505565867 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 768545757] = (-2045263477 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1815017757 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(2061804020 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -829863964] = 1161251282 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1583126105 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1466788944 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-185924344 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1568209602 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (786507071 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1952324672 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1952324424 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1239460233 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-934959465 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1964132661 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -989860222] = (1641241365 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 298165571;
                    DetectHelper001.flowTable3[(104187375 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (104187405 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1776970624 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-366708085 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[396903181 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (396903061 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-987792773 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 572994772;
                    DetectHelper001.flowTable3[(2007882623 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (634371307 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-932602155 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1491548576 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-560891091 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-560891236 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 526782810 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (887401441 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1250392545 * (-529855013 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-865882382 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-926049555 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(800427164 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * -1540382011] = (527032932 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (550472700 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-658293086 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 1755897623] = (426579584 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (432171877 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1373029253 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1373029098 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 789748259 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (223200715 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1552016100 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (245659095 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1561541463 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-689874279 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1289361570 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + -481811981] = (1007156385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1026129011 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-438223458 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-438223783 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1084506035 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1830788043 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-156159577 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1496553524 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-148551055 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (40757619 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1665293531 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1312594719 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (243994802 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (2041295353 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(975810423 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-617690905 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1481255516 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (390966551 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-759603714 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1241934915 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1273354963 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1193283133 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1114949118 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1114949043 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-353580136 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1277494459 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(12580090 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-573394729 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1262000227 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (124678195 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(504987697 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (2137266458 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -715312051 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-2131513258 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1597125691 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1076815341 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1693930211 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-935326820 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[286358609 * (-1488045591 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1566876107 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-754295259 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1370091634 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1370091472 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1825392743 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1236552030 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[226294290 + (1592680856 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1999298911 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (731059052 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-54430499 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-54430490 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (960104847 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1327324651 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1391475058 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1391475169 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (481334928 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -907370523;
                    DetectHelper001.flowTable3[(1827973988 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -57062076] = (1585164945 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (823547758 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1696720105 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1696720028 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (326638641 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 466610211;
                    DetectHelper001.flowTable3[(-1966792242 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-197112085 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-313584029 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1742842974 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(989682716 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (989682475 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1577557006 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (198278404 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1039805184 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1602448817 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1570684837 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-483980796 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2060609500 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-2060609663 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (2132234363 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (646605943 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-563000395 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1089712925 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (456657881 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1047258866 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[222872860 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 1545956235] = (-1768658646 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-96013948 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1299330232 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1299330483 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-828719699 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1098722301 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(2078419399 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (2078419093 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1489051811 * (-248848319 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1708030790 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1708030583 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1105652859 - (-1906441144 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1614110273 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-446595587 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-2136562692 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (797906136 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1049160884 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-603552300 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-194078651 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (592855767 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1234636478 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1407610676 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 32848846 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1888886167 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[198467460 + (1699086170 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-754674767 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-828495444 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(633867295 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1586828017 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-392951987 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1496664905 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1088022470 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-564690736 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-524755988 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (719639167 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(946059501 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1789313993 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (189180367 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-339487030 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1651031200 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (991221960 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -614285101 - (0x2B1BBB + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-445583382 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-445583422 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1058665787 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1930205585 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(21566517 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (21566178 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1378371309 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-417812330 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-127930963 + (868961535 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (311673914 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (2068467879 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(653317717 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1988936157 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1340078972 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (2050781012 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1126770058 - (-1388768081 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-976145772 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1005839277 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[27537749 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (27537894 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-697513843 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (736075864 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1566022094 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1566022236 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-418705297 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (209978793 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[129888130 ^ (869288491 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (341143248 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (730036090 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1241851761 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1241850853 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (528580963 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-500602273 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-885270976 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-701067911 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 516009537 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (788169799 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1925373321 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1925374589 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1749176945 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-144717727 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1274299463 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1274299110 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-891993379 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1962154374 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1303938385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1664241387 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -272876891 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 1259902859;
                    DetectHelper001.flowTable3[-2127804287 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-2127804186 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1911164535 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1991318337 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-603188748 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-603188905 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1648938766 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (715382138 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-379789919 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-379790177 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-931565391 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-33158934 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-536499954 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-536499950 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1386277571 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1525262871 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(603141432 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (2039112694 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1789513247 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -63276344;
                    DetectHelper001.flowTable3[(175717731 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (175717604 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1547510548 * (989351099 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[407358458 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (407358464 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (861637957 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (97770971 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1945317602 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1337498613 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1692685253 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1668285655 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[733924967 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (733925054 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-901368743 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (876580080 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(822801369 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-712180559 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (8067009 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-485477212 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[820497227 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (820497038 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (655225416 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1513736834 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-699268870 - (-2084741305 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (803125099 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 386727609;
                    DetectHelper001.flowTable3[(-205723848 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1446989286 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1507377817 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-305676272 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1789642381 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 1539703239] = (-1963855332 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1146489353 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(218224737 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (218225686 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1238661217 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1040157608 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(81481732 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (81481630 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1456232608 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (882265371 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1158865171 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1158874550 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-2132950432 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1670286173 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(616470055 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 928209655] = 41118001 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 1211602265;
                    DetectHelper001.flowTable3[(1189315831 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1452937369 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1535077897 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1772977397 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-718096795 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-934616606 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (320694880 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1059280206 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-921117492 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-921117245 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 936300991 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (260351651 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1372379047 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (878464981 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1665541294 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ 761289274;
                    DetectHelper001.flowTable3[(1793204730 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1232695911 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1776510417 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-458279411 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1451234858 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-201478535 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-981655918 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (2073336997 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(888341855 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (888341954 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (808707323 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (633734437 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1496580860 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * -769045103] = (2100054560 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -1037025724;
                    DetectHelper001.flowTable3[(136472091 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1789185256 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1991931953 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1636830860 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[357293350 + -357293194] = (-128512136 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1478042159 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1490393764 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1490392330 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-770947912 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (138986072 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1056521956 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (654981445 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1797845739 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1761298140 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(730223610 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (730223350 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (235776172 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 1100741786;
                    DetectHelper001.flowTable3[(-1266077309 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-386635754 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1280994169 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1546645857 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-291294709 * (-2090187707 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (940399293 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1472104226 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1080018645 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1080018544 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-788313091 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1640035115 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1510543841 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1510544073 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (382715370 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-226009179 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1720714279 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -176315085] = -287119913 + (-820472333 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[355850590 - (1180178378 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 2014105883 + (1203754996 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1896178095 + (-1156261363 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -359841521 - (1912042720 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1955956963 ^ (-1199197864 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -648895417 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (704761148 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1207959266 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1434294656 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1756635949 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (402628267 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1477433954 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1477433945 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (811952463 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1383313885 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1142923126 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1142923032 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1826708191 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1064286652 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1721927387 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1721926677 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -369328691 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (2053006058 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1430134530 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-637415661 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1686444967 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-826726943 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[213647514 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (213647801 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1937574703 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 66842771;
                    DetectHelper001.flowTable3[(201691000 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 1609191691] = 838787767 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (654522849 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2033345475 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - -626893404] = 886285838 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1044938555 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1506385574 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1135877951 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1859525775 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (708898512 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(424575331 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + -673392172] = (820283380 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (208450326 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-353303305 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-353302548 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-957713498 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-345211297 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[78514590 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (78514321 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 816898014 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1041634542 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1971167484 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1892793583 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 256871815 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (291755947 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1770171006 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-427320717 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-720863062 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 331627966;
                    DetectHelper001.flowTable3[(-976704324 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-976703419 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1893011545 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1993525651 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1174170853 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1174172139 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -705903172 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-889960636 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1111812135 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1111811817 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1675365709 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (191257314 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(141791831 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1794504012 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -718498922 ^ (-1533088311 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1098529589 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1098529658 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1835814607 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1286163065 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-487215319 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1165504830 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 24184793 * (-126966881 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(356016410 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (356016234 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1516412549 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -750109321;
                    DetectHelper001.flowTable3[-525659218 * (1827755721 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1664080589 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1264297832 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1587501262 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1587501268 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1375098476 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1458669213 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-943989424 ^ (1943411631 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 248923322 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (387607860 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1735370147 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (198658677 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 855867721 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -568244756;
                    DetectHelper001.flowTable3[(2029186171 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (613066834 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (525935923 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1854559505 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1471035574 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1471035789 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (2047693883 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-893484257 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(56938270 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 1660848669] = (928564246 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1905375021 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(952134771 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1690118430 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1843307303 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1845052295 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1981572003 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1981571932 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1957966882 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1326475956 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1444262346 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-208450714 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (2014095898 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-334506809 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1544565424 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1544565366 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1746453773 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (692029207 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1460638565 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1460638463 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 415772648 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-971976769 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1446063730 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-823228709 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (605623951 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1134165382 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1907488751 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1907488744 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1930770889 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1109079091 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-166084082 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-166084208 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (2107298726 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 1734126849;
                    DetectHelper001.flowTable3[(734499830 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (906531861 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1036110371 - (634759881 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-921230252 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-921229987 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1792084903 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-877386694 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1382161446 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1382161470 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -485086115 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1170269101 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-876708439 + 876708707] = (-1925069839 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (208189269 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1092320106 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1092320201 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (795426369 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1003304885 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[748758244 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (748758111 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (738777489 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-309500847 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1244404139 - (-1505868827 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1822141533 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-882600729 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(2023365657 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-384110385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1616476490 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1457262327 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[107900925 + (1778110207 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1755641862 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1760164375 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(111580320 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (111581254 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1401156665 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-58584223 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1331003560 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1168596759 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1856798703 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1061988560 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1068735763 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-583977481 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1010549296 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 1027223234;
                    DetectHelper001.flowTable3[(2141384240 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (500869852 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1901251941 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (944864812 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-992430755 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-992430925 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 590574734 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-353465690 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(337815097 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (520937427 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 796395138 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (881482136 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-876831951 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1795388003 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1296156791 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1413439293 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1304055242 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-348657863 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-12029205 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (968948017 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2064440828 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (411727661 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (210486231 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1244879107 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1896130846 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1457379219 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (850818543 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-221563357 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1070267401 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1070267450 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 997198966 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1286041021 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1889742801 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-101636851 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-823455582 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (532021710 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1799153727 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1799153943 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (370949750 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1981916338 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-2042656853 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-2042656792 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (780834343 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 1229167473;
                    DetectHelper001.flowTable3[(1434741545 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * -211113741] = (-2130702558 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (472885343 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1818220442 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1818220392 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1685944292 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-771335347 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1851875095 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1686079249 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1542012714 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (551148903 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1519269887 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1519269858 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 286005451 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-726653937 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(317989830 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1970703130 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1843996743 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1723816451 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1874399684 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1807139805 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1055182909 + (-322776290 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1427633044 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1427632874 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-236849355 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (747096640 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1461058311 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1347953935 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 162252656 ^ (101929834 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1874713708 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1874713984 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1160948136 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1497281811 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(2070600712 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1165222669 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1645620736 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-72135033 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-186405242 * (-1396647727 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (329554104 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-550127357 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[250142792 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (250142577 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (2012152413 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1861608728 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(958770329 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1683482947 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1288431536 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 1500790698;
                    DetectHelper001.flowTable3[(-147666153 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1505047044 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-611590348 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-332935423 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-536848389 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1275161401 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1498184765 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-320934541 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1415188496 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1415188539 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1814317362 + (1420608953 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1637711388 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1006109533 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-957494696 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-160009229 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[678130585 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (678130750 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (999292800 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-2142296628 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-73913984 ^ (1744013252 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1077735804 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 94294817;
                    DetectHelper001.flowTable3[(-1745002748 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-650540565 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1732999165 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-235112357 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(526714763 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (743259003 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1303043239 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1517552612 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1974062813 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (386911863 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1158883753 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (958766385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-877409464 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-877409524 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (44697117 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (127873457 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-423369802 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1625100363 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -1239593174 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1216080848 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(6432267 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (326901143 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -757769883 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1632426816 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-752897409 - (-2140016781 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-676945747 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (21722233 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1994121171 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (648132971 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1683224639 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1399752452 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-1117383091 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1117382921 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -231703202 * (865256971 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(605277562 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (605277506 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1896299573 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1959503389 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(340413364 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (340413326 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-759843862 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 363659259;
                    return;
                }
lbl453:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-1122809038 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1122809149 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1861554165 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (852385481 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1701449602 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1701449538 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -594598700 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1497659045 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl458:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1398782832 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1002576333 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1926451492 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-610778976 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1542531732 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-110181433 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (869634204 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1226506019 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl463:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-17126965 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1531222821 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1244869012 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1817889233 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[791837362 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (791837366 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1768622246 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (932870586 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl467:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[1521964776 - (114987088 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = -852967648 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (925424046 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-2110799435 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * -1630677259] = (1238909019 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (214637344 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl471:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1774109687 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-2082027667 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (146190308 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-329240635 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(622132527 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (2020121557 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-125733032 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-626382518 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl476:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-317567885 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1335145468 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 1543001947 * (-1961337967 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-266744423 - (1635003409 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1935121005 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-878718385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl480:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[-1102930937 ^ (-1414735135 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-297294004 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1717560087 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1498404732 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1143849308 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (838761188 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1308977186 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl485:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(531814394 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 844667059] = 1705361677 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1227317990 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(96810101 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1479902935 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1573025795 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1965957451 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl490:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(752304069 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1889950045 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1257779410 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-692600804 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1541439242 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (37979839 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (513557886 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1787237050 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl495:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1013984585 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1733772347 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (88120027 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-811390219 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-478495194 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-478495316 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (790375738 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1200982965 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl500:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[767648866 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (767648999 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1274678601 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + 292525589;
                    DetectHelper001.flowTable3[-2026887319 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ -622999185] = (-926588863 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (2078228512 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl505:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(-868518988 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-784194135 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = 88484674 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (-1593220219 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(1081207867 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1081207832 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-841138777 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1394814391 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl509:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1238283304 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1403970987 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (916811775 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1156363934 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-123609045 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (505687211 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (698176685 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1625602789 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl514:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(2096731713 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1717654491 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1591307038 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-2129142851 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-1416651651 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * -1010020673] = 860904567 * (-773988449 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl519:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(349218698 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (349218572 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (1188173100 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (-1452255100 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-812800710 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * 2034190369] = (-92191591 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (1182867741 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl524:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1090880799 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - 283781471] = (962014549 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1823097401 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[-761365344 * (-714932383 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1683030540 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-1815409605 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                    throw null;
                }
lbl529:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(267328261 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-160587683 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-914106803 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (43518839 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[1061710001 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ (1061709948 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (945351801 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (1838683223 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
lbl533:
                // 1 sources

                while (true) {
                    DetectHelper001.flowTable3[(1067050783 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (572412151 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (-1467023976 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - (-149655594 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    DetectHelper001.flowTable3[(-256868042 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (-1590845315 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = (216623626 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (1325958544 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                    ** continue;
                    break;
                }
            }
        }
        switch (v0 * (-54122461 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (2094226132 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
            case 21: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 25: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 31: {
                ** continue;
            }
            case 30: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 29: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 27: {
                ** continue;
            }
            case 24: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 28: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 23: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 26: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public static void e(Object[] var0) {
        block474: {
            block473: {
                block467: {
                    block465: {
                        block464: {
                            block463: {
                                block462: {
                                    block461: {
                                        block460: {
                                            block459: {
                                                block458: {
                                                    block457: {
                                                        block456: {
                                                            block455: {
                                                                block454: {
                                                                    block452: {
                                                                        block451: {
                                                                            block450: {
                                                                                block449: {
                                                                                    block448: {
                                                                                        block447: {
                                                                                            block446: {
                                                                                                block484: {
                                                                                                    block480: {
                                                                                                        block479: {
                                                                                                            block475: {
                                                                                                                block482: {
                                                                                                                    block483: {
                                                                                                                        block466: {
                                                                                                                            block471: {
                                                                                                                                block481: {
                                                                                                                                    block478: {
                                                                                                                                        block468: {
                                                                                                                                            block445: {
                                                                                                                                                block470: {
                                                                                                                                                    block469: {
                                                                                                                                                        block477: {
                                                                                                                                                            block472: {
                                                                                                                                                                block453: {
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                    }
                                                                                                                                                                    var57_1 = (int)System.nanoTime();
                                                                                                                                                                    var56_2 = var0;
                                                                                                                                                                    var55_3 = new int[829120143 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16];
                                                                                                                                                                    var50_4 = System.identityHashCode(var55_3);
                                                                                                                                                                    var51_5 = var50_4 + -1292175228;
                                                                                                                                                                    var52_6 = System.identityHashCode(var55_3) ^ (-1955302011 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    var53_7 = var52_6 ^ (-2000593182 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    var54_8 = System.identityHashCode(var55_3) + (780689337 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    var35_9 = var0;
                                                                                                                                                                    var0 = (Render3DEvent)var35_9[DetectHelper001.flowTable3[829120142 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (305627893 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 ^ DetectHelper001.opaqueSeed16) != 0) {
                                                                                                                                                                    }
                                                                                                                                                                    var1_10 = (SettingColor)var35_9[DetectHelper001.flowTable3[829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (618394002 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    var2_11 = (Boolean)var35_9[DetectHelper001.flowTable3[829120144 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1796260119 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    var3_12 = (Double)var35_9[DetectHelper001.flowTable3[829120143 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-2128493133 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    var5_13 = (Boolean)var35_9[DetectHelper001.flowTable3[829120146 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (499035756 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed17 & 0) != 0) {
                                                                                                                                                                    }
                                                                                                                                                                    var6_14 = (Boolean)var35_9[DetectHelper001.flowTable3[829120145 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1895814533 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    break block477;
lbl32:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block445;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        v0 = ((var57_1 ^ (1819465033 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0 ? 127854234 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 : -545344300 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block446;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var60_53 = DetectHelper001.flowTable3[829120154 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1603915714 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                        var59_52 = var87_77;
                                                                                                                                                                        var58_51 = var86_76;
                                                                                                                                                                        if (((var57_1 ^ (-1506751364 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v1 = -1520092595 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            v1 = -217884527 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        }
                                                                                                                                                                        break block447;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var64_57 = var29_32;
                                                                                                                                                                        var63_56 = var60_53;
                                                                                                                                                                        var62_55 = var59_52;
                                                                                                                                                                        var61_54 = var58_51;
                                                                                                                                                                        v2 = -1289224419 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block448;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        if (((var57_1 ^ (1109430598 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v2 = -1604410685 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            v2 = -854610830 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        }
                                                                                                                                                                        break block448;
                                                                                                                                                                        break;
                                                                                                                                                                    }
lbl64:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        var66_59 = var75_68;
                                                                                                                                                                        var65_58 = var75_68;
                                                                                                                                                                        if (((var57_1 ^ (1174033217 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v3 = -2073798056 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block449;
                                                                                                                                                                        }
                                                                                                                                                                        v3 = 1730946766 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block449;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
lbl75:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        if (((var57_1 ^ (2023382181 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v4 = -1039043808 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            v4 = 1581481077 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        }
                                                                                                                                                                        break block450;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        v4 = 381270980 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block450;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        v4 = -903049377;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block450;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        v4 = -1463737368 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block450;
                                                                                                                                                                        break;
                                                                                                                                                                    }
lbl94:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        var69_62 = DetectHelper001.flowTable3[829120151 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1400472346 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                        var68_61 = var66_59;
                                                                                                                                                                        var67_60 = var65_58;
                                                                                                                                                                        v5 = ((var57_1 ^ (2049018162 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0 ? -1766040724 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 : 253660285 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block451;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var60_53 = DetectHelper001.flowTable3[829120155 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ 1374746630;
                                                                                                                                                                        var59_52 = var87_77;
                                                                                                                                                                        var58_51 = var86_76;
                                                                                                                                                                        v1 = -919755968 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block447;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var70_63 = var71_64;
                                                                                                                                                                        if (((var57_1 ^ -686098619) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v6 = -473949492 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            v6 = -1712592430 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        }
                                                                                                                                                                        break block452;
                                                                                                                                                                        break;
                                                                                                                                                                    }
lbl116:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block453;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
lbl119:
                                                                                                                                                                    // 2 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        v4 = -1326725735 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block450;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        if (((var57_1 ^ (-1942627002 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v7 = 2141516772 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block454;
                                                                                                                                                                        }
                                                                                                                                                                        v7 = -755470709 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block454;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var74_67 = var64_57.g;
                                                                                                                                                                        var73_66 = var63_56;
                                                                                                                                                                        var72_65 = var62_55;
                                                                                                                                                                        var71_64 = var61_54;
                                                                                                                                                                        if (((var57_1 ^ (1377631607 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v8 = -1209413909 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            break block455;
                                                                                                                                                                        }
                                                                                                                                                                        v8 = 1551176512;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block455;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var66_59 = var75_68;
                                                                                                                                                                        var65_58 = var75_68;
                                                                                                                                                                        v3 = 1983848603 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block449;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        v7 = -1744610974;
                                                                                                                                                                        break block454;
                                                                                                                                                                        break;
                                                                                                                                                                    }
lbl150:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        var75_68 = var88_78;
                                                                                                                                                                        if (((var57_1 ^ (-1829162796 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v9 = -2084688901 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block456;
                                                                                                                                                                        }
                                                                                                                                                                        v9 = 1551823046 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block456;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var75_68 = var88_78;
                                                                                                                                                                        v9 = -351299748 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block456;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var74_67 = var64_57.a;
                                                                                                                                                                        var73_66 = var63_56;
                                                                                                                                                                        var72_65 = var62_55;
                                                                                                                                                                        var71_64 = var61_54;
                                                                                                                                                                        v8 = 892176401 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block455;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        v7 = 1731331510 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block454;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var78_70 = var31_35;
                                                                                                                                                                        var76_69 = var80_71;
                                                                                                                                                                        v10 = ((var57_1 ^ -1983349552) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0 ? 615914004 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 : -1852827382 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block457;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var80_71 = var76_69 * var78_70;
                                                                                                                                                                        v11 = 846194361 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block458;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    throw new VerifyError((String)false[829120160 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var64_57 = var29_32;
                                                                                                                                                                        var63_56 = var60_53;
                                                                                                                                                                        var62_55 = var59_52;
                                                                                                                                                                        var61_54 = var58_51;
                                                                                                                                                                        v2 = 1143024408;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block448;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        if (((var57_1 ^ (1439387841 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v11 = 1553805692 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            break block458;
                                                                                                                                                                        }
                                                                                                                                                                        v11 = 594572408 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block458;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
lbl203:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        var74_67 = var64_57.r;
                                                                                                                                                                        var73_66 = var63_56;
                                                                                                                                                                        var72_65 = var62_55;
                                                                                                                                                                        var71_64 = var61_54;
                                                                                                                                                                        v8 = 2034703296 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block455;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var64_57 = var29_32;
                                                                                                                                                                        var63_56 = var60_53;
                                                                                                                                                                        var62_55 = var59_52;
                                                                                                                                                                        var61_54 = var58_51;
                                                                                                                                                                        v2 = -522114740 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block448;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var70_63 = var71_64;
                                                                                                                                                                        v6 = -276379629 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block452;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var64_57 = var29_32;
                                                                                                                                                                        var63_56 = var60_53;
                                                                                                                                                                        var62_55 = var59_52;
                                                                                                                                                                        var61_54 = var58_51;
                                                                                                                                                                        v2 = 1515715819;
                                                                                                                                                                        break block448;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var85_75 = var34_37;
                                                                                                                                                                        var84_74 = var69_62;
                                                                                                                                                                        var83_73 = var68_61;
                                                                                                                                                                        var82_72 = var67_60;
                                                                                                                                                                        if (((var57_1 ^ -50739107) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v12 = 1583663163 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block459;
                                                                                                                                                                        }
                                                                                                                                                                        v12 = -1341775454;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block459;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var70_63 = new int[DetectHelper001.flowTable3[829120149 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1180450420 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                        v6 = -1960354681 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block452;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var80_71 = DetectHelper001.helper7();
                                                                                                                                                                        v11 = -1910259397 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block458;
                                                                                                                                                                        break;
                                                                                                                                                                    }
lbl252:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        var78_70 = 1.0;
                                                                                                                                                                        var76_69 = var80_71;
                                                                                                                                                                        v10 = -1356523049 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block457;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var87_77 = var70_63;
                                                                                                                                                                        var86_76 = var70_63;
                                                                                                                                                                        if (((var57_1 ^ (978140173 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                            v13 = 410766249 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            break block460;
                                                                                                                                                                        }
                                                                                                                                                                        v13 = 1945999636 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block460;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var75_68 = var88_78;
                                                                                                                                                                        v9 = -1537809969 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block456;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
lbl271:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        var85_75 = var34_37;
                                                                                                                                                                        var84_74 = var69_62;
                                                                                                                                                                        var83_73 = var68_61;
                                                                                                                                                                        var82_72 = var67_60;
                                                                                                                                                                        v12 = 392097866 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block459;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    while (true) {
                                                                                                                                                                        var91_81 = var85_75.getRed();
                                                                                                                                                                        var90_80 = var84_74;
                                                                                                                                                                        var89_79 = var83_73;
                                                                                                                                                                        var88_78 = var82_72;
                                                                                                                                                                        if (((var57_1 ^ (1376440287 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & 1) != 0) {
                                                                                                                                                                            v14 = -2128374822 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            v14 = 464904559 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        break block461;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                var75_68 = new int[DetectHelper001.flowTable3[829120147 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1606682013 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                v9 = -215513883 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                break block456;
                                                                                                                                                                while (true) {
                                                                                                                                                                    var66_59 = var75_68;
                                                                                                                                                                    var65_58 = var75_68;
                                                                                                                                                                    v3 = 1493740817 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block449;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl302:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var87_77 = var70_63;
                                                                                                                                                                    var86_76 = var70_63;
                                                                                                                                                                    v13 = 821665638 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block460;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var69_62 = DetectHelper001.flowTable3[829120148 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1729646174 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    var68_61 = var66_59;
                                                                                                                                                                    var67_60 = var65_58;
                                                                                                                                                                    v5 = 1264188195 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block451;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl314:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var91_81 = var85_75.getGreen();
                                                                                                                                                                    var90_80 = var84_74;
                                                                                                                                                                    var89_79 = var83_73;
                                                                                                                                                                    var88_78 = var82_72;
                                                                                                                                                                    v14 = -157223371 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block461;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl322:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var69_62 = DetectHelper001.flowTable3[829120150 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (793747887 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    var68_61 = var66_59;
                                                                                                                                                                    var67_60 = var65_58;
                                                                                                                                                                    v5 = -936103880 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block451;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var60_53 = DetectHelper001.flowTable3[829120156 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-919737258 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    var59_52 = var87_77;
                                                                                                                                                                    var58_51 = var86_76;
                                                                                                                                                                    v1 = 2092821982 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block447;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var70_63 = var71_64;
                                                                                                                                                                    v6 = -2001167016 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block452;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var75_68 = var88_78;
                                                                                                                                                                    v9 = 988166770 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block456;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v7 = -1859196161 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block454;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var66_59 = var75_68;
                                                                                                                                                                    var65_58 = var75_68;
                                                                                                                                                                    v3 = -1141236372 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block449;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var69_62 = DetectHelper001.flowTable3[829120153 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (972080571 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    var68_61 = var66_59;
                                                                                                                                                                    var67_60 = var65_58;
                                                                                                                                                                    v5 = -1862802926 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block451;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl362:
                                                                                                                                                                // 1 sources

                                                                                                                                                                throw new VerifyError((String)false[829120151 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                                                                                while (true) {
                                                                                                                                                                    var92_82 += 1.0f;
                                                                                                                                                                    if (((var57_1 ^ (-807603789 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                        v15 = 622720227 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block462;
                                                                                                                                                                    }
                                                                                                                                                                    v15 = -538330044 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block462;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl372:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    v4 = 590848327 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block450;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v4 = -2017093902 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block450;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v4 = -596836330 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block450;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl383:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var92_82 = var33_36;
                                                                                                                                                                    v15 = -1619747039 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block462;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl388:
                                                                                                                                                                // 1 sources

                                                                                                                                                                throw new VerifyError((String)false[829120166 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                                                                                while (true) {
                                                                                                                                                                    v7 = -915307963;
                                                                                                                                                                    break block454;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v7 = 642409002 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block454;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v7 = 802363717 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block454;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v7 = 278331016 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block454;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var87_77 = var70_63;
                                                                                                                                                                    var86_76 = var70_63;
                                                                                                                                                                    v13 = -1436352123 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block460;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl410:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var80_71 = var76_69 % var78_70;
                                                                                                                                                                    v11 = 1059280634 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block458;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var74_67 = var64_57.b;
                                                                                                                                                                    var73_66 = var63_56;
                                                                                                                                                                    var72_65 = var62_55;
                                                                                                                                                                    var71_64 = var61_54;
                                                                                                                                                                    v8 = 1323975820;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block455;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v2 = 2055557272 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block448;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var91_81 = var85_75.getBlue();
                                                                                                                                                                    var90_80 = var84_74;
                                                                                                                                                                    var89_79 = var83_73;
                                                                                                                                                                    var88_78 = var82_72;
                                                                                                                                                                    v14 = -1895019698 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block461;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl433:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var87_77 = var70_63;
                                                                                                                                                                    var86_76 = var70_63;
                                                                                                                                                                    v13 = 1679052783;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block460;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var85_75 = var34_37;
                                                                                                                                                                    var84_74 = var69_62;
                                                                                                                                                                    var83_73 = var68_61;
                                                                                                                                                                    var82_72 = var67_60;
                                                                                                                                                                    v12 = -529721311 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block459;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v15 = 1623154050 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block462;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var70_63 = var71_64;
                                                                                                                                                                    v6 = -447587431 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block452;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v5 = 1250918729 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block451;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl459:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var60_53 = DetectHelper001.flowTable3[829120152 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1179774756 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                    var59_52 = var87_77;
                                                                                                                                                                    var58_51 = var86_76;
                                                                                                                                                                    v1 = -292295761 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block447;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var91_81 = var29_32.a;
                                                                                                                                                                    var90_80 = var69_62;
                                                                                                                                                                    var89_79 = var68_61;
                                                                                                                                                                    var88_78 = var67_60;
                                                                                                                                                                    v14 = -1439137772 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block461;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl473:
                                                                                                                                                                // 2 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var70_63 = v16;
                                                                                                                                                                    v6 = 1090121869 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block452;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl478:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                break block478;
                                                                                                                                                                while (true) {
                                                                                                                                                                    if (((var57_1 ^ (-711388618 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                        v17 = 1390996224 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block463;
                                                                                                                                                                    }
                                                                                                                                                                    v17 = 1708171114 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block463;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    if (((var57_1 ^ (-642502199 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & 1) != 0) {
                                                                                                                                                                        v18 = 1379462303 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        v18 = -921955584 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    }
                                                                                                                                                                    break block464;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl496:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    v18 = -67161635 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block464;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v18 = 2045267350 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block464;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v18 = -1325698061 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block464;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var93_83 += var7_15;
                                                                                                                                                                    if (((var57_1 ^ (-1739206459 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                        v19 = 548171088 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        break block465;
                                                                                                                                                                    }
                                                                                                                                                                    v19 = 1953020889 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block465;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var45_47 = var25_28;
                                                                                                                                                                    var44_46 = var13_20;
                                                                                                                                                                    var43_45 = var12_19;
                                                                                                                                                                    var42_44 = var11_18;
                                                                                                                                                                    var41_43 = var10_17;
                                                                                                                                                                    var39_40 = var19_25;
                                                                                                                                                                    var37_39 = var17_24;
                                                                                                                                                                    var36_38 = var14_21;
                                                                                                                                                                    v20 = new Object[DetectHelper001.flowTable3[17] ^ (864637591 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    v20[DetectHelper001.flowTable3[829120160 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1533406065 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var36_38;
                                                                                                                                                                    v20[DetectHelper001.flowTable3[829120159 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-227771839 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var37_39;
                                                                                                                                                                    v20[DetectHelper001.flowTable3[829120162 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-722718924 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var39_40;
                                                                                                                                                                    v20[DetectHelper001.flowTable3[829120161 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1023686480 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var41_43;
                                                                                                                                                                    v20[DetectHelper001.flowTable3[829120164 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1340151328 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var42_44;
                                                                                                                                                                    v20[DetectHelper001.flowTable3[829120163 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-799846504 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var43_45;
                                                                                                                                                                    v20[DetectHelper001.flowTable3[24] ^ (1101052573 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var44_46;
                                                                                                                                                                    v20[DetectHelper001.flowTable3[829120165 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (642074602 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var45_47;
                                                                                                                                                                    var47_48 = v20;
                                                                                                                                                                    BlockEntityDetector.helper2(DetectHelper001.flowTable3[829120168 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (2032947508 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16), null, var47_48, DetectHelper001.flowTable3[829120167 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1006209952 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block466;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    if (((var57_1 ^ (1698334922 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                        v21 = -432636544 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        v21 = 366417911 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    }
                                                                                                                                                                    break block467;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl548:
                                                                                                                                                                // 2 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    if (((var57_1 ^ (372882396 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                        v21 = -2048864654 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        break block467;
                                                                                                                                                                    }
                                                                                                                                                                    v21 = -988232618 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl555:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    v21 = 1604810968 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl559:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    v21 = -804994525 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block467;
lbl562:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while (true) {
                                                                                                                                                                        v21 = 1936509701 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                        throw null;
                                                                                                                                                                        while (true) {
                                                                                                                                                                            DetectHelper001.helper9().add(var16_23);
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block468;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl571:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (var51_5 - var50_4 - (-1625999598 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) != 0) {
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    DetectHelper001.v1 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                break block479;
lbl577:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var19_25 = var16_23.field_9180 << (DetectHelper001.flowTable3[829120088 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1560659536 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block469;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v21 = 894973233 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v21 = -1796412353 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v21 = -1520308308 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block467;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl592:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    v21 = 1128919310 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block467;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl595:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                break block480;
                                                                                                                                                                while (true) {
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block470;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var14_21 = var0.renderer;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block471;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl605:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                break block481;
lbl608:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var14_21.box(var17_24, Double.longBitsToDouble(778334628590604554L ^ DetectHelper001.opaqueSeed18 ^ (5369191498741403914L ^ DetectHelper001.opaqueSeed18)), var19_25, var17_24 + Double.longBitsToDouble(2784399964488006399L ^ DetectHelper001.opaqueSeed18 ^ (7391582383288023807L ^ DetectHelper001.opaqueSeed18)), Double.longBitsToDouble(-8998825204732301899L ^ (-4805407408943902852L ^ DetectHelper001.opaqueSeed18)), var19_25 + Double.longBitsToDouble(5409921268588002565L ^ DetectHelper001.opaqueSeed18 ^ (802738849787985157L ^ DetectHelper001.opaqueSeed18)), var27_29, var28_30, ShapeMode.Both, DetectHelper001.flowTable3[829120170 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ -1361715203);
                                                                                                                                                                    break block472;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    var13_20 = var9_16[DetectHelper001.flowTable3[829120169 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1497117025 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                while (true) {
                                                                                                                                                                    v18 = 603363028 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    break block464;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                            }
lbl619:
                                                                                                                                                            // 2 sources

                                                                                                                                                            while (true) {
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl548
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v18 = -1570853367 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block464;
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                var95_84 = var0.frameTime;
                                                                                                                                                                if (((var57_1 ^ (-1443891644 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                                    v22 = 407893326 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    v22 = 560595743 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                }
                                                                                                                                                                break block473;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v21 = -1888472241 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v21 = -451169329;
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v21 = -190261446;
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v21 = -1232887575 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                throw null;
                                                                                                                                                            }
lbl651:
                                                                                                                                                            // 1 sources

                                                                                                                                                            while (true) {
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                                                throw null;
                                                                                                                                                            }
lbl654:
                                                                                                                                                            // 3 sources

                                                                                                                                                            while (true) {
                                                                                                                                                                v21 = -182288691 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block467;
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v23 = -1954451167 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                break block474;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v21 = 648821604 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                break block467;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                v23 = -869704570 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                                break block474;
                                                                                                                                                                break;
                                                                                                                                                            }
lbl667:
                                                                                                                                                            // 1 sources

                                                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            break block482;
                                                                                                                                                        }
                                                                                                                                                        v18 = -649015062 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        break block464;
                                                                                                                                                    }
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl605
                                                                                                                                                    throw null;
                                                                                                                                                    while (true) {
                                                                                                                                                        var23_27 = var19_25 + Double.longBitsToDouble(-5508019937769739269L ^ DetectHelper001.opaqueSeed18 ^ (-887326720087610373L ^ DetectHelper001.opaqueSeed18));
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block475;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v24 = var54_8;
                                                                                                                                                if (v24 - v24 != 0) {
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    DetectHelper001.v2 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break block483;
                                                                                                                                            }
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl667
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl478
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    var17_24 = var16_23.field_9181 << (DetectHelper001.flowTable3[829120158 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ -1514924632);
                                                                                                                                    ** GOTO lbl571
lbl698:
                                                                                                                                    // 1 sources

                                                                                                                                    while (true) {
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                var21_26 = var17_24 + Double.longBitsToDouble(-7841071017512009893L ^ DetectHelper001.opaqueSeed18 ^ -5975450325456765734L);
                                                                                                                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl704:
                                                                                                                                // 1 sources

                                                                                                                                throw null;
                                                                                                                                while (true) {
                                                                                                                                    var12_19 = var9_16[DetectHelper001.flowTable3[829120182 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (747009290 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                while (true) {
                                                                                                                                    var95_84 = Math.min(var95_84, Double.longBitsToDouble(-5506611144062007503L ^ DetectHelper001.opaqueSeed18 ^ (-8345997151097872725L ^ DetectHelper001.opaqueSeed18)));
                                                                                                                                    v22 = -1354371523 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    break block473;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v17 = 184970569 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
lbl719:
                                                                                                                                // 1 sources

                                                                                                                                while (true) {
                                                                                                                                    v21 = 95396538 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                    break block467;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                while (true) {
                                                                                                                                    v0 = 2113336355;
                                                                                                                                    break block446;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            break block463;
                                                                                                                        }
                                                                                                                        var45_47 = var25_28;
                                                                                                                        var44_46 = var13_20;
                                                                                                                        var43_45 = var12_19;
                                                                                                                        var42_44 = var11_18;
                                                                                                                        var41_43 = var10_17;
                                                                                                                        var39_40 = var23_27;
                                                                                                                        var37_39 = var21_26;
                                                                                                                        var36_38 = var14_21;
                                                                                                                        v25 = new Object[DetectHelper001.flowTable3[41] ^ (-684249011 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                        v25[DetectHelper001.flowTable3[829120184 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (793159427 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var36_38;
                                                                                                                        v25[DetectHelper001.flowTable3[829120183 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1835737832 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var37_39;
                                                                                                                        v25[DetectHelper001.flowTable3[829120186 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (813750635 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var39_40;
                                                                                                                        v25[DetectHelper001.flowTable3[829120185 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1546742143 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var41_43;
                                                                                                                        v25[DetectHelper001.flowTable3[829120188 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ 743277608] = var42_44;
                                                                                                                        v25[DetectHelper001.flowTable3[829120187 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-799338126 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var43_45;
                                                                                                                        v25[DetectHelper001.flowTable3[829120190 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (665369494 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var44_46;
                                                                                                                        v25[DetectHelper001.flowTable3[829120189 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1530598756 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var45_47;
                                                                                                                        var47_48 = v25;
                                                                                                                        BlockEntityDetector.helper2(DetectHelper001.flowTable3[829120192 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1132000567 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16), null, var47_48, DetectHelper001.flowTable3[829120191 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (592548421 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                                        ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl748:
                                                                                                                        // 1 sources

                                                                                                                        throw null;
                                                                                                                        while (true) {
                                                                                                                            var11_18 = var9_16[DetectHelper001.flowTable3[829120194 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (748071603 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl595
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
lbl761:
                                                                                                                    // 1 sources

                                                                                                                    while (true) {
                                                                                                                        if (((var57_1 ^ (973394673 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                            v23 = 1218856948;
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            v23 = -447118396 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                        }
                                                                                                                        break block474;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                                break block484;
                                                                                                            }
                                                                                                            ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl772:
                                                                                                            // 1 sources

                                                                                                            throw null;
                                                                                                            while (true) {
                                                                                                                block486: {
                                                                                                                    block488: {
                                                                                                                        block487: {
                                                                                                                            block485: {
                                                                                                                                v26 = DetectHelper001.flowTable3[829120193 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1259236220 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                var49_50 = (v26 >>> (DetectHelper001.flowTable3[829120196 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-579052248 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v26 << (DetectHelper001.flowTable3[829120195 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1787299207 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) ^ (DetectHelper001.flowTable3[56] ^ (-490266285 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (DetectHelper001.flowTable3[829120197 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ -2080598294);
                                                                                                                                var48_49 = var13_20;
                                                                                                                                var29_33 = (var48_49 | var49_50) + (var48_49 & var49_50);
                                                                                                                                break block485;
lbl779:
                                                                                                                                // 1 sources

                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                break block486;
                                                                                                                            }
                                                                                                                            if ((var53_7 ^ var52_6 ^ (-2000593182 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) == 0) break block487;
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            DetectHelper001.v3 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                            throw null;
lbl788:
                                                                                                                            // 1 sources

                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ** GOTO lbl779
                                                                                                                        }
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block488;
                                                                                                                        throw null;
lbl794:
                                                                                                                        // 1 sources

                                                                                                                        while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ** GOTO lbl788
                                                                                                                    }
                                                                                                                    v27 = -(DetectHelper001.flowTable3[829120199 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (820936858 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl794
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                var28_30 = new meteordevelopment.meteorclient.utils.render.color.Color(var10_17, var11_18, var12_19, Math.max(DetectHelper001.flowTable3[829120200 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ -907474746, Math.min((v27 >>> (DetectHelper001.flowTable3[829120202 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-552284133 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v27 << (DetectHelper001.flowTable3[829120201 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1367840704 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) ^ (DetectHelper001.flowTable3[829120204 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1498229935 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)), var29_33)));
                                                                                                                v28 = var54_8;
                                                                                                                if (((v28 | v28 ^ (1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) + (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                                throw new VerifyError((String)false[829120161 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                            }
lbl806:
                                                                                                            // 1 sources

                                                                                                            while (true) {
                                                                                                                block476: {
                                                                                                                    block490: {
                                                                                                                        block489: {
                                                                                                                            var29_33 = Math.min(var13_20, -(-(DetectHelper001.flowTable3[829120203 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (285911408 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) * (DetectHelper001.flowTable3[829120078 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1329479504 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (DetectHelper001.flowTable3[829120077 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (2095895895 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)));
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                                while (true) {
                                                                                                                                    v29 = var54_8;
                                                                                                                                    if ((v29 ^ v29) != 0) {
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        DetectHelper001.v4 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    break block476;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block489;
                                                                                                                            throw null;
                                                                                                                            while (true) {
                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                throw null;
                                                                                                                            }
lbl823:
                                                                                                                            // 1 sources

                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            break block490;
                                                                                                                        }
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl823
                                                                                                                        throw null;
                                                                                                                        while (true) {
                                                                                                                            v30 = var54_8;
                                                                                                                            if ((v30 - v30 ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            throw new VerifyError((String)false[829120165 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v31 = DetectHelper001.flowTable3[829120079 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ -2064431536;
                                                                                                                    v32 = (v31 >>> (DetectHelper001.flowTable3[68] ^ (-1745420991 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v31 << (DetectHelper001.flowTable3[829120081 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-568099365 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) ^ (DetectHelper001.flowTable3[829120084 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1999358585 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                var27_29 = new meteordevelopment.meteorclient.utils.render.color.Color(var10_17, var11_18, var12_19, Math.max(DetectHelper001.flowTable3[829120080 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (864894715 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16), Math.min((v32 >>> (DetectHelper001.flowTable3[71] ^ (-413908578 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v32 << (DetectHelper001.flowTable3[829120086 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1115016142 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) ^ (DetectHelper001.flowTable3[829120085 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1342608359 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)), var29_33)));
                                                                                                                if ((var53_7 ^ var52_6 ^ (-2000593182 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) == 0) ** continue;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                throw new VerifyError((String)false[829120148 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                            }
                                                                                                            while (true) {
                                                                                                                var93_83 = DetectHelper001.helper7();
                                                                                                                v19 = 936564922 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                break block465;
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl854:
                                                                                                        // 1 sources

                                                                                                        throw null;
lbl855:
                                                                                                        // 1 sources

                                                                                                        while (true) {
                                                                                                            var10_17 = var9_16[DetectHelper001.flowTable3[829120087 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (992679600 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            v18 = 1285814343 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block464;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            v23 = 974212579 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block474;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            BlockEntityDetector.helper2(DetectHelper001.flowTable3[829120095 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-2134289929 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16), null, var47_48, DetectHelper001.flowTable3[84] ^ (-1493577827 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl654
                                                                                                            throw null;
                                                                                                        }
                                                                                                    }
                                                                                                    ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl874:
                                                                                                    // 1 sources

                                                                                                    throw null;
                                                                                                }
                                                                                                var25_28 = (double)var16_23.field_9181 * Double.longBitsToDouble(911914528756773303L ^ DetectHelper001.opaqueSeed18 ^ (3693412427773695953L ^ DetectHelper001.opaqueSeed18)) + (double)var16_23.field_9180 * Double.longBitsToDouble(-9020465721071113955L ^ DetectHelper001.opaqueSeed18 ^ (-4817704858604067376L ^ DetectHelper001.opaqueSeed18));
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                    throw null;
                                                                                                }
                                                                                                ** while (!var5_13)
lbl880:
                                                                                                // 1 sources

                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                    throw null;
                                                                                                }
                                                                                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl883:
                                                                                                // 1 sources

                                                                                                throw null;
lbl884:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl887:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl890:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl893:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v33 = var92_82;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl896:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl899:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((var51_5 - var50_4 - (-1625999598 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl902:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var9_16 = var70_63;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl905:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v34 = var80_71;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl909:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl912:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl915:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    BlockEntityDetector.helper2(DetectHelper001.flowTable3[829120180 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-660785016 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16), null, var47_48, DetectHelper001.flowTable3[829120179 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ 1930333367);
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl920:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl923:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if (!var15_22.hasNext()) ** continue;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl926:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v16 = var75_68;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl473
                                                                                                    throw null;
                                                                                                }
lbl930:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl933:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    DetectHelper001.helper8(var93_83);
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl937:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl940:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl943:
                                                                                                // 1 sources

                                                                                                return;
lbl945:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl948:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl951:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if (!var30_34) ** continue;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl955:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl958:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var31_35 = var3_12;
                                                                                                    var30_34 = var2_11;
                                                                                                    var29_32 = var1_10;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl964:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    DetectHelper001.helper9().clear();
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl968:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl971:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl974:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl977:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl980:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var15_22 = ChunkAlertRegistry.alertedChunkIterator();
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl984:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl987:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl990:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if (DetectHelper001.helper2().isEmpty()) ** GOTO lbl654
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl994:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var42_44 = var13_20;
                                                                                                    var41_43 = var12_19;
                                                                                                    var40_42 = var11_18;
                                                                                                    var39_41 = var10_17;
                                                                                                    var37_39 = var7_15;
                                                                                                    var36_38 = var14_21;
                                                                                                    v35 = new Object[DetectHelper001.flowTable3[829120090 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1278460368 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                    v35[DetectHelper001.flowTable3[829120089 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1359530967 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var36_38;
                                                                                                    v35[DetectHelper001.flowTable3[829120092 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1777486691 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var37_39;
                                                                                                    v35[DetectHelper001.flowTable3[79] ^ (942542307 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var39_41;
                                                                                                    v35[DetectHelper001.flowTable3[829120094 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1414828634 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var40_42;
                                                                                                    v35[DetectHelper001.flowTable3[829120093 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1119108969 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var41_43;
                                                                                                    v35[DetectHelper001.flowTable3[829120096 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1367021184 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var42_44;
                                                                                                    var47_48 = v35;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1011:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1014:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1017:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var37_39 = var7_15;
                                                                                                    var36_38 = DetectHelper001.helper9();
                                                                                                    v36 = new Object[DetectHelper001.flowTable3[829120172 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1583798026 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                    v36[DetectHelper001.flowTable3[829120171 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (703099926 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var36_38;
                                                                                                    v36[DetectHelper001.flowTable3[32] ^ (1000085815 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var37_39;
                                                                                                    var47_48 = v36;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1026:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if (!(var33_36 < 0.0f)) ** GOTO lbl119
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1030:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1033:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1036:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if (ChunkAlertRegistry.hasAlertedChunks()) ** continue;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl1039:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1042:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1045:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var34_37 = Color.getHSBColor(var33_36, 1.0f, 1.0f);
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl1048:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var72_65[var73_66] = var74_67;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1052:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1055:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if (!var6_14) ** continue;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1059:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1062:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v16 = var70_63;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1066:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v37 = var61_54;
                                                                                                    v38 = var62_55;
                                                                                                    v39 = var63_56;
                                                                                                    v40 = var64_57;
                                                                                                    DetectHelper001.v5 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                    throw null;
                                                                                                }
lbl1073:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1076:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1079:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var7_15 = var95_84;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1083:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1086:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1089:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1092:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    BlockEntityDetector.helper2(DetectHelper001.flowTable3[829120173 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1488727255 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16), null, var47_48, DetectHelper001.flowTable3[829120176 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1400485176 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl1096:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var89_79[var90_80] = var91_81;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl1099:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var72_65[var73_66] = var74_67;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1103:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1106:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1109:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var16_23 = new class_1923(var15_22.nextLong());
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1113:
                                                                                                // 1 sources

                                                                                                return;
lbl1115:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1118:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var89_79[var90_80] = var91_81;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1122:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1125:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v41 = var67_60;
                                                                                                    v42 = var68_61;
                                                                                                    v43 = var69_62;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl1130:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1133:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1136:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if (((var54_8 ^ (1345984687 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) + ((var54_8 & -472392157) << (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) - (var54_8 + -472392157) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1140:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1143:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1146:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1149:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var89_79[var90_80] = var91_81;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1153:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v44 = var54_8;
                                                                                                    if ((v44 ^ v44 ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1158:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var72_65[var73_66] = var74_67;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1162:
                                                                                                // 1 sources

                                                                                                throw null;
lbl1164:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1167:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    DetectHelper001.helper2().clear();
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) ** break;
                                                                                                    ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1172:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1175:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1178:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var33_36 = var92_82;
                                                                                                    v45 = var54_8;
                                                                                                    if (v45 - v45 != 0) ** break;
                                                                                                    ** continue;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl1184:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var33_36 = (float)var80_71;
                                                                                                    ** continue;
                                                                                                    break;
                                                                                                }
lbl1187:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var72_65[var73_66] = var74_67;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1191:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1194:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var89_79[var90_80] = var91_81;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1198:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1201:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v46 = var54_8;
                                                                                                    if (((v46 | ~v46) + (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1206:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1209:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
lbl1212:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    var37_39 = var7_15;
                                                                                                    var36_38 = DetectHelper001.helper9();
                                                                                                    v47 = new Object[DetectHelper001.flowTable3[35] ^ (-994623127 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                    v47[DetectHelper001.flowTable3[829120178 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ 310378102] = var36_38;
                                                                                                    v47[DetectHelper001.flowTable3[829120177 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1642147332 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var37_39;
                                                                                                    var47_48 = v47;
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                    throw null;
                                                                                                }
                                                                                            }
                                                                                            switch (v0 * (1122696449 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (1421354380 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                                                case 1: {
                                                                                                    ** continue;
                                                                                                }
                                                                                                case 0: 
                                                                                                case 2: {
                                                                                                    ** continue;
                                                                                                }
                                                                                            }
                                                                                            throw null;
                                                                                        }
                                                                                        switch (v1 * (1619441437 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ 1117935825) {
                                                                                            case 2: {
                                                                                                ** continue;
                                                                                            }
                                                                                            case 3: {
                                                                                                ** continue;
                                                                                            }
                                                                                            case 1: {
                                                                                                ** continue;
                                                                                            }
                                                                                            case 0: 
                                                                                            case 4: {
                                                                                                ** continue;
                                                                                            }
                                                                                        }
                                                                                        throw null;
                                                                                    }
                                                                                    switch (v2 * (1059915879 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ 457482632) {
                                                                                        case 0: {
                                                                                            ** continue;
                                                                                        }
                                                                                        case 3: {
                                                                                            ** continue;
                                                                                        }
                                                                                        case 6: {
                                                                                            ** continue;
                                                                                        }
                                                                                        case 4: 
                                                                                        case 5: {
                                                                                            ** continue;
                                                                                        }
                                                                                        case 2: {
                                                                                            ** continue;
                                                                                        }
                                                                                        case 1: {
                                                                                            ** continue;
                                                                                        }
                                                                                    }
                                                                                    throw null;
                                                                                }
                                                                                switch (v3 * (648825753 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-2003095600 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                                    case 0: 
                                                                                    case 2: {
                                                                                        ** continue;
                                                                                    }
                                                                                    case 1: {
                                                                                        ** continue;
                                                                                    }
                                                                                    case 3: {
                                                                                        ** continue;
                                                                                    }
                                                                                    case 4: {
                                                                                        ** continue;
                                                                                    }
                                                                                }
                                                                                throw null;
                                                                            }
                                                                            switch (v4 * (191992819 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (1495025740 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                                case 6: {
                                                                                    ** continue;
                                                                                }
                                                                                case 0: 
                                                                                case 1: {
                                                                                    ** continue;
                                                                                }
                                                                                case 5: {
                                                                                    ** continue;
                                                                                }
                                                                                case 7: {
                                                                                    ** continue;
                                                                                }
                                                                                case 4: {
                                                                                    ** continue;
                                                                                }
                                                                                case 8: {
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
                                                                        switch (v5 * (-2106844249 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (44660988 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                            case 4: 
                                                                            case 5: {
                                                                                ** continue;
                                                                            }
                                                                            case 0: {
                                                                                ** continue;
                                                                            }
                                                                            case 1: {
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
                                                                    switch (v6 * (-2085060703 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (475031971 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                        case 2: {
                                                                            ** continue;
                                                                        }
                                                                        case 0: {
                                                                            ** continue;
                                                                        }
                                                                        case 4: {
                                                                            ** continue;
                                                                        }
                                                                        case 1: 
                                                                        case 3: {
                                                                            ** continue;
                                                                        }
                                                                        case 5: {
                                                                            ** continue;
                                                                        }
                                                                        case 6: {
                                                                            ** continue;
                                                                        }
                                                                    }
                                                                    throw null;
                                                                }
                                                                switch (v7 * (-1393689151 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-64274088 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                    case 7: {
                                                                        ** continue;
                                                                    }
                                                                    case 5: {
                                                                        ** continue;
                                                                    }
                                                                    case 3: {
                                                                        ** continue;
                                                                    }
                                                                    case 0: {
                                                                        ** continue;
                                                                    }
                                                                    case 1: 
                                                                    case 4: {
                                                                        ** continue;
                                                                    }
                                                                    case 8: {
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
                                                            switch (v8 * (1107104231 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-1774358062 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                case 1: 
                                                                case 4: {
                                                                    ** continue;
                                                                }
                                                                case 3: {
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
                                                        switch (v9 * 1480740387 ^ (1178351669 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                            case 2: {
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
                                                            case 1: 
                                                            case 4: {
                                                                ** continue;
                                                            }
                                                        }
                                                        throw null;
                                                    }
                                                    switch (v10 * (-1273803495 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (340518620 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                        case 1: {
                                                            ** continue;
                                                        }
                                                        case 0: 
                                                        case 2: {
                                                            ** continue;
                                                        }
                                                    }
                                                    throw null;
                                                }
                                                switch (v11 * (-217940275 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (1772070908 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                    case 3: {
                                                        ** continue;
                                                    }
                                                    case 0: 
                                                    case 4: {
                                                        ** continue;
                                                    }
                                                    case 1: {
                                                        ** continue;
                                                    }
                                                    case 2: {
                                                        ** continue;
                                                    }
                                                }
                                                throw null;
                                            }
                                            switch (v12 * (902559687 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (15993955 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                case 3: {
                                                    ** continue;
                                                }
                                                case 1: 
                                                case 2: {
                                                    ** continue;
                                                }
                                                case 0: {
                                                    ** continue;
                                                }
                                            }
                                            throw null;
                                        }
                                        switch (v13 * (1500352435 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ -465515413) {
                                            case 2: {
                                                ** continue;
                                            }
                                            case 0: 
                                            case 1: {
                                                ** continue;
                                            }
                                            case 3: {
                                                ** continue;
                                            }
                                            case 4: {
                                                ** continue;
                                            }
                                        }
                                        throw null;
                                    }
                                    switch (v14 * (1550009367 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-1610002482 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                        case 1: 
                                        case 4: {
                                            ** continue;
                                        }
                                        case 0: {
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
                                switch (v15 * (-1873747731 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-260563197 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                    case 2: {
                                        ** continue;
                                    }
                                    case 3: {
                                        ** continue;
                                    }
                                    case 0: 
                                    case 1: {
                                        ** continue;
                                    }
                                }
                                throw null;
                            }
                            switch (v17 * (1467388399 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (618034980 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                case 1: {
                                    ** continue;
                                }
                                case 0: 
                                case 2: {
                                    ** continue;
                                }
                            }
                            throw null;
                        }
                        switch (v18 * (1527686505 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-1351704581 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                            case 3: {
                                ** continue;
                            }
                            case 2: {
                                ** continue;
                            }
                            case 1: {
                                ** continue;
                            }
                            case 6: {
                                ** continue;
                            }
                            case 7: {
                                ** continue;
                            }
                            case 5: 
                            case 8: {
                                ** continue;
                            }
                            case 0: {
                                ** continue;
                            }
                            case 4: {
                                ** continue;
                            }
                        }
                        throw null;
                    }
                    switch (v19 * (-1894405201 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-517793132 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                        case 0: 
                        case 1: {
                            ** continue;
                        }
                        case 2: {
                            ** continue;
                        }
                    }
                    throw null;
                }
                switch (v21 * (1821707733 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-906746600 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                    case 4: {
                        ** continue;
                    }
                    case 2: 
                    case 14: {
                        ** continue;
                    }
                    case 1: {
                        ** continue;
                    }
                    case 11: {
                        ** continue;
                    }
                    case 15: {
                        ** continue;
                    }
                    case 10: {
                        ** continue;
                    }
                    case 17: {
                        ** continue;
                    }
                    case 3: {
                        ** continue;
                    }
                    case 7: {
                        ** continue;
                    }
                    case 13: {
                        ** continue;
                    }
                    case 6: {
                        ** continue;
                    }
                    case 5: {
                        ** continue;
                    }
                    case 0: {
                        ** continue;
                    }
                    case 8: 
                    case 9: {
                        ** continue;
                    }
                    case 12: {
                        ** continue;
                    }
                    case 16: {
                        ** continue;
                    }
                }
                throw null;
            }
            switch (v22 * (-636410083 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (1915513165 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                case 1: 
                case 2: {
                    ** continue;
                }
                case 0: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v23 * (1700455723 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (2084271894 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 2: 
            case 4: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Exception decompiling
     */
    public static /* synthetic */ void i() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [66[DOLOOP]], but top level block is 142[SIMPLE_IF_TAKEN]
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
     * Exception decompiling
     */
    public static void n(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [50[DOLOOP]], but top level block is 165[SIMPLE_IF_TAKEN]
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
     * Exception decompiling
     */
    private static /* synthetic */ CallSite helper4(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[DOLOOP]], but top level block is 38[SIMPLE_IF_TAKEN]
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

    public static /* synthetic */ double helper5() {
        if ((opaqueSeed17 & 0) != 0) {
        }
        return state11;
    }

    public static /* synthetic */ List helper6() {
        if ((opaqueSeed16 | 1) == 0) {
        }
        return state5;
    }

    /*
     * Unable to fully structure code
     */
    public static void L(Object[] var0) {
        block310: {
            block309: {
                block308: {
                    block307: {
                        block306: {
                            block303: {
                                block302: {
                                    block301: {
                                        block300: {
                                            block298: {
                                                block297: {
                                                    block295: {
                                                        block293: {
                                                            block292: {
                                                                block290: {
                                                                    block304: {
                                                                        block320: {
                                                                            block317: {
                                                                                block311: {
                                                                                    block323: {
                                                                                        block324: {
                                                                                            block316: {
                                                                                                block322: {
                                                                                                    block296: {
                                                                                                        block305: {
                                                                                                            block319: {
                                                                                                                block321: {
                                                                                                                    block294: {
                                                                                                                        block299: {
                                                                                                                            block318: {
                                                                                                                                block312: {
                                                                                                                                    block314: {
                                                                                                                                        block313: {
                                                                                                                                            block315: {
                                                                                                                                                block291: {
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 ^ DetectHelper001.opaqueSeed16) != 0) {
                                                                                                                                                    }
                                                                                                                                                    var30_1 = (int)System.nanoTime();
                                                                                                                                                    var29_2 = var0;
                                                                                                                                                    var28_3 = new int[829120167 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16];
                                                                                                                                                    var23_4 = System.identityHashCode(var28_3);
                                                                                                                                                    var24_5 = var23_4 + (-1136662720 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                    var25_6 = System.identityHashCode(var28_3) ^ (877943837 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                    var26_7 = var25_6 ^ (-1437923628 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                    var27_8 = System.identityHashCode(var28_3) + (983292024 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                    var22_9 = var0;
                                                                                                                                                    var0 = (Renderer3D)var22_9[DetectHelper001.flowTable3[156] ^ (206661587 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                    var1_10 = (Double)var22_9[DetectHelper001.flowTable3[829120297 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1908981236 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                    var3_11 = (Double)var22_9[DetectHelper001.flowTable3[829120300 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (3174487 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    var5_12 = (Integer)var22_9[DetectHelper001.flowTable3[829120299 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1830819036 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                    var6_13 = (Integer)var22_9[DetectHelper001.flowTable3[160] ^ -979140320];
                                                                                                                                                    var7_14 = (Integer)var22_9[DetectHelper001.flowTable3[829120301 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (2002849116 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                    var8_15 = (Integer)var22_9[DetectHelper001.flowTable3[829120304 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1159206841 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    var9_16 = (Double)var22_9[DetectHelper001.flowTable3[829120303 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-859709880 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block312;
                                                                                                                                                    throw null;
                                                                                                                                                    while (true) {
                                                                                                                                                        var31_25 = var45_32 + var47_33;
                                                                                                                                                        if (((var30_1 ^ (-1608444397 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                            v0 = 1552239423 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            break block290;
                                                                                                                                                        }
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 ^ DetectHelper001.opaqueSeed16) != 0) {
                                                                                                                                                        }
                                                                                                                                                        v0 = -1212418160 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block290;
                                                                                                                                                        throw null;
                                                                                                                                                    }
lbl40:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    break block313;
lbl43:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while (true) {
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block291;
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    while (true) {
                                                                                                                                                        var31_25 = var45_32 * var47_33;
                                                                                                                                                        v0 = 1754599958 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        break block290;
                                                                                                                                                        break;
                                                                                                                                                    }
lbl50:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while (true) {
                                                                                                                                                        var35_27 = Double.longBitsToDouble(-815853052920804306L ^ DetectHelper001.opaqueSeed18 ^ (-3800671723658936093L ^ DetectHelper001.opaqueSeed18));
                                                                                                                                                        var33_26 = var55_37;
                                                                                                                                                        if (((var30_1 ^ (-110867036 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                            v1 = -1026657726 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                            break block292;
                                                                                                                                                        }
                                                                                                                                                        v1 = 2003335713 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block292;
                                                                                                                                                        throw null;
                                                                                                                                                    }
lbl59:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    break block314;
                                                                                                                                                }
                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block315;
                                                                                                                                                throw null;
                                                                                                                                                while (true) {
                                                                                                                                                    if (((var30_1 ^ 647932644) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                        v2 = 2090684533 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block293;
                                                                                                                                                    }
                                                                                                                                                    v2 = 653576531 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block293;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl74:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    v2 = 1631606340 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block293;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    v2 = 2107149690 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block293;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    v2 = 196899357 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block293;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    v2 = -1352451609 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    break block293;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block294;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    var35_27 = 1.0;
                                                                                                                                                    var33_26 = var55_37;
                                                                                                                                                    v1 = -443802708 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block292;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    var35_27 -= var13_19;
                                                                                                                                                    v1 = -1242766219 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    break block292;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    v1 = -1459172264 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    break block292;
                                                                                                                                                    break;
                                                                                                                                                }
lbl105:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    if (((var30_1 ^ (487141327 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                        v3 = -1990576758 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block295;
                                                                                                                                                    }
                                                                                                                                                    v3 = 414367679 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block295;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl114:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    if ((System.identityHashCode(var29_2) ^ System.identityHashCode(var29_2) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) break block296;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl121:
                                                                                                                                                // 1 sources

                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl40
lbl124:
                                                                                                                                                // 1 sources

                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break block316;
                                                                                                                                                while (true) {
                                                                                                                                                    var37_28 = 1.0;
                                                                                                                                                    if (((var30_1 ^ (-2147162683 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                        v4 = -1182632971;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block297;
                                                                                                                                                    }
                                                                                                                                                    v4 = -1253206519;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block297;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    var41_30 = var13_19;
                                                                                                                                                    var39_29 = var37_28;
                                                                                                                                                    v5 = 1860897270 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block298;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                throw new VerifyError((String)false[829120167 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
lbl145:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    var31_25 = var45_32 % var47_33;
                                                                                                                                                    v0 = -789092923 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block290;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl150:
                                                                                                                                                // 1 sources

                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl59
                                                                                                                                                while (true) {
                                                                                                                                                    v6 = var27_8;
                                                                                                                                                    if ((v6 - v6 ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) break block299;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    var43_31 = Double.longBitsToDouble(2395732471701814809L ^ DetectHelper001.opaqueSeed18 ^ (7021486965747577556L ^ DetectHelper001.opaqueSeed18));
                                                                                                                                                    v7 = -1143833281 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block300;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl162:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    if (((var30_1 ^ (457871904 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                        v7 = -1118527638 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block300;
                                                                                                                                                    }
                                                                                                                                                    v7 = 881503010;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block300;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl171:
                                                                                                                                                // 1 sources

                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl121
lbl174:
                                                                                                                                                // 1 sources

                                                                                                                                                while ((var26_7 ^ var25_6 ^ (-1437923628 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    DetectHelper001.v6 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break block317;
lbl180:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    var47_33 = var51_35 * var53_36;
                                                                                                                                                    var45_32 = var49_34;
                                                                                                                                                    if (((var30_1 ^ (-2036483087 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                        v8 = -40407936 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block301;
                                                                                                                                                    }
                                                                                                                                                    v8 = -2125295009 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block301;
                                                                                                                                                    throw null;
                                                                                                                                                    while (true) {
                                                                                                                                                        v0 = -284580271 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        break block290;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    throw new VerifyError((String)false[829120169 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                                                                    while (true) {
                                                                                                                                                        var37_28 = var39_29 + var41_30;
                                                                                                                                                        v4 = 612590347 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block297;
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                while (true) {
                                                                                                                                                    if (((var30_1 ^ (-205183172 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                                        v9 = 913424087 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block302;
                                                                                                                                                    }
                                                                                                                                                    v9 = -1678295950 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block302;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl210:
                                                                                                                                                // 1 sources

                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break block318;
                                                                                                                                            }
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl174
                                                                                                                                            throw null;
lbl216:
                                                                                                                                            // 1 sources

                                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            break block319;
                                                                                                                                        }
                                                                                                                                        var0.line(var1_10 + var15_20, var17_21, var3_11 - var15_20, var1_10 + var15_20, var17_21, var3_11 + var15_20, var20_23);
                                                                                                                                        break block320;
lbl222:
                                                                                                                                        // 1 sources

                                                                                                                                        while (true) {
                                                                                                                                            var53_36 = Double.longBitsToDouble(7186177676047024467L ^ DetectHelper001.opaqueSeed18 ^ (6634918376218663113L ^ DetectHelper001.opaqueSeed18));
                                                                                                                                            var51_35 = var47_33;
                                                                                                                                            var49_34 = var45_32;
                                                                                                                                            v10 = ((var30_1 ^ (1763922344 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0 ? 831677693 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 : -157482049 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                            break block303;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        while (true) {
                                                                                                                                            var47_33 = var51_35 / var53_36;
                                                                                                                                            var45_32 = var49_34;
                                                                                                                                            v8 = -1515033894 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block301;
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        while (true) {
                                                                                                                                            var31_25 = var45_32 + var47_33;
                                                                                                                                            v0 = -1810713084 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block290;
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        while (true) {
                                                                                                                                            v0 = -2117040053 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block290;
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        while (true) {
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl171
                                                                                                                                            throw null;
                                                                                                                                        }
lbl246:
                                                                                                                                        // 1 sources

                                                                                                                                        while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        break block321;
lbl249:
                                                                                                                                        // 1 sources

                                                                                                                                        while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl246
                                                                                                                                    }
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl210
                                                                                                                                    throw null;
lbl255:
                                                                                                                                    // 1 sources

                                                                                                                                    while (true) {
                                                                                                                                        var0.line(var1_10 + var15_20, var17_21, var3_11 + var15_20, var1_10 - var15_20, var17_21, var3_11 + var15_20, var20_23);
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl249
                                                                                                                                        throw null;
                                                                                                                                    }
lbl259:
                                                                                                                                    // 1 sources

                                                                                                                                    while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    break block322;
                                                                                                                                    while (true) {
                                                                                                                                        v3 = -1960041373 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block295;
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    while (true) {
                                                                                                                                        v0 = 1903333422 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        break block290;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v9 = -1587766235 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                break block302;
                                                                                                                            }
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl216
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        v7 = -1193361775 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                        break block300;
                                                                                                                    }
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    v11 = var27_8;
                                                                                                                    if ((v11 ^ v11 ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) == 0) {
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        throw null;
                                                                                                                        while (true) {
                                                                                                                            if ((var24_5 - var23_4 - (-1136662720 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                                            var37_28 = 1.0;
                                                                                                                            v4 = 1726088574 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                            break block297;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        while (true) {
                                                                                                                            v4 = 2020949114;
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            break block297;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    break block323;
                                                                                                                }
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
lbl306:
                                                                                                                    // 1 sources

                                                                                                                    while (true) {
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    while (true) {
                                                                                                                        var31_25 = DetectHelper001.helper7();
                                                                                                                        v0 = 1245893770 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                        break block290;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl314:
                                                                                                                // 1 sources

                                                                                                                throw null;
lbl315:
                                                                                                                // 1 sources

                                                                                                                while (true) {
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                while (true) {
                                                                                                                    var0.line(var1_10 - var15_20, var17_21, var3_11 + var15_20, var1_10 - var15_20, var17_21, var3_11 - var15_20, var20_23);
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    break block304;
                                                                                                                    break;
                                                                                                                }
                                                                                                            }
                                                                                                            ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl325:
                                                                                                            // 1 sources

                                                                                                            throw null;
                                                                                                            while (true) {
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block305;
                                                                                                                throw null;
                                                                                                            }
                                                                                                            while (true) {
                                                                                                                if (((var30_1 ^ (-1569409927 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                    v5 = 1186826687 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    break block298;
                                                                                                                }
                                                                                                                v5 = -60844888 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block298;
                                                                                                                throw null;
                                                                                                            }
                                                                                                            while (true) {
                                                                                                                v9 = 113908160 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                break block302;
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        var55_37 = var8_15;
                                                                                                        if (((var30_1 ^ (1778040301 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                            v12 = -1604241672 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                        } else {
                                                                                                            v12 = -384820430 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                        }
                                                                                                        break block306;
                                                                                                        while (true) {
                                                                                                            var53_36 = var11_17;
                                                                                                            var51_35 = var47_33;
                                                                                                            var49_34 = var45_32;
                                                                                                            v10 = -1894574432 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block303;
                                                                                                            throw null;
                                                                                                        }
lbl359:
                                                                                                        // 1 sources

                                                                                                        while (true) {
                                                                                                            var47_33 = var9_16;
                                                                                                            var45_32 = var31_25;
                                                                                                            v8 = -913235119 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block301;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            var55_37 = var33_26 * var35_27;
                                                                                                            v12 = -1016478509 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            break block306;
                                                                                                            break;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            var57_38 = Math.max(var58_39, var59_40);
                                                                                                            if (((var30_1 ^ (-171243972 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                v13 = 420442132 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                break block307;
                                                                                                            }
                                                                                                            v13 = -1241996603 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block307;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            if (((var30_1 ^ (-117322040 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                v14 = 434763951 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                break block308;
                                                                                                            }
                                                                                                            v14 = -2064666642 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block308;
                                                                                                            throw null;
                                                                                                        }
lbl384:
                                                                                                        // 1 sources

                                                                                                        while (true) {
                                                                                                            var59_40 = Math.min(var59_40, var21_24);
                                                                                                            if (((var30_1 ^ (-301643053 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                v15 = -656229389 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                break block309;
                                                                                                            }
                                                                                                            v15 = 296025318;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block309;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            v14 = 1627733805 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block308;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            var57_38 = DetectHelper001.flowTable3[829120311 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-598378656 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                            v13 = -1303065918 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            break block307;
                                                                                                            break;
                                                                                                        }
                                                                                                        throw new VerifyError((String)false[0]);
                                                                                                        while (true) {
                                                                                                            v14 = 1045735792 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block308;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            var59_40 = -(-(DetectHelper001.flowTable3[829120314 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (2041286129 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) + (DetectHelper001.flowTable3[829120313 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-859287984 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) ^ (DetectHelper001.flowTable3[829120316 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1265396325 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                            var58_39 = var57_38;
                                                                                                            v15 = -803064590 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            break block309;
                                                                                                            break;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            v13 = -315632965 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block307;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            v15 = 961032430 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block309;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            v15 = -1495943695 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block309;
                                                                                                            throw null;
                                                                                                        }
                                                                                                        while (true) {
                                                                                                            v13 = -719663395;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                            break block307;
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    var0.line(var1_10 - var15_20, var17_21, var3_11 - var15_20, var1_10 + var15_20, var17_21, var3_11 - var15_20, var20_23);
                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block324;
                                                                                                    throw null;
                                                                                                    while (true) {
                                                                                                        var62_42 = var13_19;
                                                                                                        var60_41 = var43_31;
                                                                                                        if (((var30_1 ^ (-533480045 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                            v16 = -51242644 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                            break block310;
                                                                                                        }
                                                                                                        v16 = 2064751764;
                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block310;
                                                                                                        throw null;
                                                                                                    }
lbl445:
                                                                                                    // 1 sources

                                                                                                    while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ** GOTO lbl259
lbl448:
                                                                                                    // 1 sources

                                                                                                    while (true) {
                                                                                                        var41_30 *= Double.longBitsToDouble(7298610799902608834L ^ DetectHelper001.opaqueSeed18 ^ (2690865431149170114L ^ DetectHelper001.opaqueSeed18));
                                                                                                        v5 = -1188502643 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block298;
                                                                                                        throw null;
                                                                                                    }
lbl453:
                                                                                                    // 1 sources

                                                                                                    while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ** GOTO lbl124
                                                                                                }
                                                                                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl458:
                                                                                                // 1 sources

                                                                                                throw null;
                                                                                            }
                                                                                            ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl461:
                                                                                            // 1 sources

                                                                                            throw null;
                                                                                            while (true) {
                                                                                                var47_33 = var12_18;
                                                                                                var45_32 = var31_25;
                                                                                                v8 = 830724651 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block301;
                                                                                                throw null;
                                                                                            }
                                                                                            while (true) {
                                                                                                var55_37 = var33_26 * var35_27;
                                                                                                v12 = -2122718823 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block306;
                                                                                                throw null;
                                                                                            }
lbl473:
                                                                                            // 1 sources

                                                                                            while (true) {
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                throw null;
                                                                                            }
                                                                                            while (true) {
                                                                                                var12_18 = DetectHelper001.flowTable3[829120315 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ -626607590;
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block311;
                                                                                                throw null;
                                                                                            }
                                                                                            while (true) {
                                                                                                v2 = 1074217614 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                break block293;
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl453
                                                                                        throw null;
                                                                                        while (true) {
                                                                                            var47_33 = Double.longBitsToDouble(5363106703405349231L ^ DetectHelper001.opaqueSeed18 ^ (8470590446290991471L ^ DetectHelper001.opaqueSeed18));
                                                                                            var45_32 = var31_25;
                                                                                            v8 = 1424266918 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block301;
                                                                                            throw null;
                                                                                        }
                                                                                        while (true) {
                                                                                            v1 = -1808907509 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                            break block292;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    ** while ((var26_7 ^ var25_6 ^ (-1437923628 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) == 0)
lbl497:
                                                                                    // 1 sources

                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                        throw null;
                                                                                    }
                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                        throw null;
                                                                                    }
                                                                                    throw null;
                                                                                    while (true) {
                                                                                        var47_33 = 1.0;
                                                                                        var45_32 = var31_25;
                                                                                        v8 = -642271227 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                            throw null;
                                                                                        }
                                                                                        break block301;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                while (true) {
                                                                                    v3 = -2118022355 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                    break block295;
                                                                                    break;
                                                                                }
lbl513:
                                                                                // 1 sources

                                                                                while (true) {
                                                                                    v3 = -353820424 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                    break block295;
                                                                                    break;
                                                                                }
                                                                                while (true) {
                                                                                    v3 = -1233464367 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block295;
                                                                                    throw null;
                                                                                }
lbl520:
                                                                                // 1 sources

                                                                                while (true) {
                                                                                    v3 = 570715804 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                    break block295;
                                                                                    break;
                                                                                }
                                                                                while (true) {
                                                                                    v2 = -1731205712 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                        throw null;
                                                                                    }
                                                                                    break block293;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl445
                                                                            throw null;
                                                                            while (true) {
                                                                                var43_31 = var60_41 + var62_42;
                                                                                v7 = 1368142027 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                    throw null;
                                                                                }
                                                                                break block300;
                                                                                break;
                                                                            }
                                                                        }
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl150
                                                                        throw null;
                                                                    }
                                                                    while (true) {
                                                                        v2 = 1124860169 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block293;
                                                                        throw null;
                                                                    }
                                                                    while (true) {
                                                                        var62_42 *= Double.longBitsToDouble(2625480740490604444L ^ (7318170160892960976L ^ DetectHelper001.opaqueSeed18));
                                                                        v16 = -801965051 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                        break block310;
                                                                        break;
                                                                    }
lbl549:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl552:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v17 = var27_8;
                                                                        if ((v17 & (v17 ^ (1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl557:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v18 = var58_39;
                                                                        v19 = var59_40;
                                                                        DetectHelper001.v7 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                        throw null;
                                                                    }
lbl562:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        var20_23 = new meteordevelopment.meteorclient.utils.render.color.Color(var5_12, var6_13, var7_14, var19_22);
                                                                        ** continue;
                                                                        break;
                                                                    }
lbl565:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        ++var12_18;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl569:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        var13_19 = var31_25;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl573:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl576:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl579:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl582:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((var28_3.length ^ (829120167 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) == 0) ** continue;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl586:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl589:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        var19_22 = var57_38;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl593:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl596:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl599:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v20 = var37_28;
                                                                        throw null;
                                                                    }
lbl602:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl605:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl608:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v21 = var31_25;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl612:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl615:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        var11_17 = DetectHelper001.flowTable3[829120312 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1505264941 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl619:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((var26_7 ^ var25_6 ^ (-1437923628 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl623:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v22 = var27_8;
                                                                        if ((v22 ^ v22 ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl628:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if (var19_22 > ((DetectHelper001.flowTable3[829120306 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-551693753 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) - (DetectHelper001.flowTable3[829120305 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-448953353 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (DetectHelper001.flowTable3[166] ^ (-636527015 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (DetectHelper001.flowTable3[167] ^ (281265554 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (DetectHelper001.flowTable3[168] ^ (36937715 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (DetectHelper001.flowTable3[829120309 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (684979892 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)))) ** continue;
                                                                        ** continue;
                                                                        break;
                                                                    }
lbl631:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v23 = var33_26;
                                                                        v24 = var35_27;
                                                                        throw null;
                                                                    }
lbl635:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl638:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl641:
                                                                    // 1 sources

                                                                    return;
lbl643:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl646:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v25 = var31_25;
                                                                        throw null;
                                                                    }
lbl649:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl652:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl655:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl658:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl661:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl664:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl667:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl670:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl673:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl676:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl679:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if (var24_5 - var23_4 - (-1136662720 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) == 0) ** continue;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl683:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl686:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        var15_20 = var37_28;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl690:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if (var12_18 >= var11_17) ** continue;
                                                                        ** continue;
                                                                        break;
                                                                    }
lbl693:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl696:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v26 = var39_29;
                                                                        v27 = var41_30;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl701:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        var21_24 = (int)var55_37;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl705:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v28 = var43_31;
                                                                        throw null;
                                                                    }
lbl708:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        var17_21 = var43_31;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl712:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl715:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl718:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl721:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl724:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        v29 = var57_38;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl728:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
lbl731:
                                                                    // 1 sources

                                                                    while (true) {
                                                                        if (var27_8 + (1817123674 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) - var27_8 - -12788404 == 0) ** continue;
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                        throw null;
                                                                    }
                                                                }
                                                                switch (v0 * (-960797407 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-1635443530 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                                    case 5: {
                                                                        ** continue;
                                                                    }
                                                                    case 8: {
                                                                        ** continue;
                                                                    }
                                                                    case 2: 
                                                                    case 7: {
                                                                        ** continue;
                                                                    }
                                                                    case 1: {
                                                                        ** continue;
                                                                    }
                                                                    case 3: {
                                                                        ** continue;
                                                                    }
                                                                    case 0: {
                                                                        ** continue;
                                                                    }
                                                                    case 4: {
                                                                        ** continue;
                                                                    }
                                                                    case 6: {
                                                                        ** continue;
                                                                    }
                                                                }
                                                                throw null;
                                                            }
                                                            switch (v1 * (2135470703 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (1485526316 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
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
                                                        switch (v2 * (1214367327 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (1412975247 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                            case 5: {
                                                                ** continue;
                                                            }
                                                            case 4: {
                                                                ** continue;
                                                            }
                                                            case 1: {
                                                                ** continue;
                                                            }
                                                            case 7: {
                                                                ** continue;
                                                            }
                                                            case 6: 
                                                            case 8: {
                                                                ** continue;
                                                            }
                                                            case 3: {
                                                                ** continue;
                                                            }
                                                            case 2: {
                                                                ** continue;
                                                            }
                                                            case 0: {
                                                                ** continue;
                                                            }
                                                        }
                                                        throw null;
                                                    }
                                                    switch (v3 * (-2061127163 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ 1949450143) {
                                                        case 3: 
                                                        case 4: {
                                                            ** continue;
                                                        }
                                                        case 1: {
                                                            ** continue;
                                                        }
                                                        case 5: {
                                                            ** continue;
                                                        }
                                                        case 0: {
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
                                                switch (v4 * (1366568537 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ -874540879) {
                                                    case 3: {
                                                        ** continue;
                                                    }
                                                    case 0: 
                                                    case 4: {
                                                        ** continue;
                                                    }
                                                    case 1: {
                                                        ** continue;
                                                    }
                                                    case 2: {
                                                        ** continue;
                                                    }
                                                }
                                                throw null;
                                            }
                                            switch (v5 * (791605685 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (1272341176 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                                case 0: 
                                                case 1: {
                                                    ** continue;
                                                }
                                                case 3: {
                                                    ** continue;
                                                }
                                                case 2: {
                                                    ** continue;
                                                }
                                            }
                                            throw null;
                                        }
                                        switch (v7 * (1538617047 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-513061375 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                            case 4: {
                                                ** continue;
                                            }
                                            case 1: 
                                            case 3: {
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
                                    switch (v8 * (2011153713 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-781061755 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                        case 1: {
                                            ** continue;
                                        }
                                        case 2: {
                                            ** continue;
                                        }
                                        case 3: 
                                        case 6: {
                                            ** continue;
                                        }
                                        case 0: {
                                            ** continue;
                                        }
                                        case 4: {
                                            ** continue;
                                        }
                                        case 5: {
                                            ** continue;
                                        }
                                    }
                                    throw null;
                                }
                                switch (v9 * (2147416931 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-1560338932 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                    case 2: 
                                    case 3: {
                                        ** continue;
                                    }
                                    case 1: {
                                        ** continue;
                                    }
                                    case 0: {
                                        ** continue;
                                    }
                                }
                                throw null;
                            }
                            switch (v10 * (-1588055827 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-377721377 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                                case 0: 
                                case 2: {
                                    ** continue;
                                }
                                case 1: {
                                    ** continue;
                                }
                            }
                            throw null;
                        }
                        switch (v12 * 533959051 ^ (521531289 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                            case 1: 
                            case 3: {
                                ** continue;
                            }
                            case 2: {
                                ** continue;
                            }
                            case 0: {
                                ** continue;
                            }
                        }
                        throw null;
                    }
                    switch (v13 * (87408677 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (569678241 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                        case 0: {
                            ** continue;
                        }
                        case 2: {
                            ** continue;
                        }
                        case 3: 
                        case 4: {
                            ** continue;
                        }
                        case 1: {
                            ** continue;
                        }
                    }
                    throw null;
                }
                switch (v14 * (48398157 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (787032048 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                    case 0: {
                        ** continue;
                    }
                    case 3: {
                        ** continue;
                    }
                    case 1: 
                    case 2: {
                        ** continue;
                    }
                }
                throw null;
            }
            switch (v15 * (779729293 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-449687310 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
                case 4: {
                    ** continue;
                }
                case 1: {
                    ** continue;
                }
                case 2: 
                case 3: {
                    ** continue;
                }
                case 0: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v16 * (369002105 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-534960750 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
            case 0: 
            case 2: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ double helper7() {
        if ((opaqueSeed16 | 1) == 0) {
        }
        return state1;
    }

    /*
     * Unable to fully structure code
     */
    public static void N(Object[] var0) {
        block155: {
            block157: {
                block140: {
                    block152: {
                        block144: {
                            block160: {
                                block161: {
                                    block158: {
                                        block147: {
                                            block134: {
                                                block151: {
                                                    block172: {
                                                        block174: {
                                                            block154: {
                                                                block159: {
                                                                    block146: {
                                                                        block173: {
                                                                            block170: {
                                                                                block143: {
                                                                                    block168: {
                                                                                        block167: {
                                                                                            block171: {
                                                                                                block148: {
                                                                                                    block149: {
                                                                                                        block156: {
                                                                                                            block169: {
                                                                                                                block141: {
                                                                                                                    block150: {
                                                                                                                        block145: {
                                                                                                                            block153: {
                                                                                                                                block142: {
                                                                                                                                    block162: {
                                                                                                                                        block166: {
                                                                                                                                            block163: {
                                                                                                                                                block165: {
                                                                                                                                                    block135: {
                                                                                                                                                        block138: {
                                                                                                                                                            block136: {
                                                                                                                                                                block139: {
                                                                                                                                                                    block164: {
                                                                                                                                                                        block137: {
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 ^ DetectHelper001.opaqueSeed16) != 0) {
                                                                                                                                                                            }
                                                                                                                                                                            var40_1 = (int)System.nanoTime();
                                                                                                                                                                            var39_2 = var0;
                                                                                                                                                                            var38_3 = new int[829120166 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16];
                                                                                                                                                                            var33_4 = System.identityHashCode(var38_3);
                                                                                                                                                                            var34_5 = var33_4 + (208453325 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                            var35_6 = System.identityHashCode(var38_3) ^ (286802361 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                            var36_7 = var35_6 ^ (-167750385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                            var37_8 = System.identityHashCode(var38_3) + (1163588276 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                                                            var30_9 = var0;
                                                                                                                                                                            var0 = (SettingColor)var30_9[DetectHelper001.flowTable3[829120097 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-107368248 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                            var1_10 = (Boolean)var30_9[DetectHelper001.flowTable3[829120100 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (524936620 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                            var2_11 = (Double)var30_9[DetectHelper001.flowTable3[829120099 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (37425571 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 ^ DetectHelper001.opaqueSeed16) != 0) {
                                                                                                                                                                            }
                                                                                                                                                                            var4_12 = (Double)var30_9[DetectHelper001.flowTable3[829120102 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1479247131 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block159;
                                                                                                                                                                            throw null;
lbl24:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block160;
lbl27:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                }
                                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block134;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl33:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (var1_10) {
                                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                var27_30 = var22_25;
                                                                                                                                                                                var25_29 = var2_11;
                                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block135;
                                                                                                                                                                                throw null;
lbl42:
                                                                                                                                                                                // 2 sources

                                                                                                                                                                                while (true) {
                                                                                                                                                                                    var29_32 = Color.getHSBColor(var28_31, 1.0f, 1.0f);
                                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block136;
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                while (true) {
                                                                                                                                                                                    var28_31 = (float)((DetectHelper001.helper7() * var25_29 + (double)var27_30 * Double.longBitsToDouble(-3137312664270726269L ^ (-7649879816837168085L ^ DetectHelper001.opaqueSeed18))) % 1.0);
                                                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block137;
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
lbl50:
                                                                                                                                                                                // 1 sources

                                                                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                break block138;
                                                                                                                                                                            }
                                                                                                                                                                            break block161;
lbl54:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block162;
lbl57:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block163;
lbl60:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((var36_7 ^ var35_6 ^ 1173166723) != 0) {
                                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                throw new VerifyError((String)false[829120158 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                                                                                            }
                                                                                                                                                                            break block164;
lbl65:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            ** GOTO lbl60
lbl68:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (((var37_8 ^ (300681065 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) + ((var37_8 & (300681065 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) << (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) - (var37_8 + (300681065 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) == 0) {
                                                                                                                                                                                throw new VerifyError((String)false[829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                                                                                            }
                                                                                                                                                                            ** GOTO lbl65
                                                                                                                                                                        }
                                                                                                                                                                        if (!(var28_31 < 0.0f)) ** GOTO lbl42
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block165;
                                                                                                                                                                        throw null;
lbl79:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while (true) {
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block139;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        while (true) {
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
lbl85:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        ** GOTO lbl57
lbl88:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        break block166;
lbl91:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while (true) {
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
lbl94:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while (true) {
                                                                                                                                                                            v0[DetectHelper001.flowTable3[829120101 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (403366447 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var29_32.getRed();
                                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block140;
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v0[DetectHelper001.flowTable3[829120104 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-878142081 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var29_32.getBlue();
                                                                                                                                                                    ** GOTO lbl54
                                                                                                                                                                }
                                                                                                                                                                v0[DetectHelper001.flowTable3[829120103 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (296677917 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var29_32.getGreen();
                                                                                                                                                                v1 = v0;
                                                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl68
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            v0 = new int[DetectHelper001.flowTable3[829120106 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1751250987 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl50
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl113:
                                                                                                                                                        // 1 sources

                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl88
                                                                                                                                                    throw null;
lbl117:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while (true) {
                                                                                                                                                        var28_31 += 1.0f;
                                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) ** break;
                                                                                                                                                        ** continue;
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl124:
                                                                                                                                                // 1 sources

                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl127:
                                                                                                                                            // 1 sources

                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl85
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block150;
                                                                                                                                    throw null;
lbl134:
                                                                                                                                    // 1 sources

                                                                                                                                    while (true) {
                                                                                                                                        if (NametagUtils.to2D((Vector3d)var8_15, (double)1.0)) break block141;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block142;
                                                                                                                                        throw null;
lbl140:
                                                                                                                                        // 1 sources

                                                                                                                                        while (true) {
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block143;
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    }
lbl143:
                                                                                                                                    // 2 sources

                                                                                                                                    while (true) {
                                                                                                                                        ++var18_22;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block144;
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    while (true) {
                                                                                                                                        var9_16 = DetectHelper001.helper6().iterator();
lbl149:
                                                                                                                                        // 4 sources

                                                                                                                                        while (true) {
                                                                                                                                            if (var9_16.hasNext()) break block145;
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    while (true) {
                                                                                                                                        var20_24 = -var16_21 / Double.longBitsToDouble(3468498582911641085L ^ DetectHelper001.opaqueSeed18 ^ (8080184601339028989L ^ DetectHelper001.opaqueSeed18));
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        var22_25 = DetectHelper001.flowTable3[829120105 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-499556909 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block146;
                                                                                                                                        throw null;
                                                                                                                                    }
lbl159:
                                                                                                                                    // 1 sources

                                                                                                                                    while (true) {
                                                                                                                                        break block147;
                                                                                                                                        break;
                                                                                                                                    }
lbl161:
                                                                                                                                    // 1 sources

                                                                                                                                    while (true) {
                                                                                                                                        var25_28 = (int)((double)var6_13 * var13_19 * var13_19);
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                            while (true) {
                                                                                                                                                v2 = var37_8;
                                                                                                                                                if ((v2 - v2 ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) == 0) {
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                                throw null;
                                                                                                                                                while (true) {
                                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v3 = (DetectHelper001.flowTable3[829120107 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-772074444 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (DetectHelper001.flowTable3[829120110 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1488321220 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) + (DetectHelper001.flowTable3[829120109 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-447250584 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16));
                                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        var15_20 = Math.max(DetectHelper001.flowTable3[829120108 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1398836296 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16), Math.min((v3 >>> (DetectHelper001.flowTable3[829120112 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1510592811 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v3 << (DetectHelper001.flowTable3[829120111 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1243668323 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) * (DetectHelper001.flowTable3[829120114 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ 995693735) ^ (DetectHelper001.flowTable3[829120113 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-802404076 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)), var25_28));
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block148;
                                                                                                                                        throw null;
                                                                                                                                    }
lbl185:
                                                                                                                                    // 1 sources

                                                                                                                                    while (true) {
                                                                                                                                        var16_21 += Double.longBitsToDouble(7514575491497000295L ^ DetectHelper001.opaqueSeed18 ^ (2902889473069612391L ^ DetectHelper001.opaqueSeed18));
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl143
                                                                                                                                        throw null;
                                                                                                                                    }
lbl189:
                                                                                                                                    // 1 sources

                                                                                                                                    while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    break block167;
lbl192:
                                                                                                                                    // 1 sources

                                                                                                                                    while (true) {
                                                                                                                                        var20_24 += var7_14.getWidth(var23_26) + Double.longBitsToDouble(-1931655785599831551L ^ DetectHelper001.opaqueSeed18 ^ (-6543341804027219455L ^ DetectHelper001.opaqueSeed18));
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        break block149;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl149
                                                                                                                                throw null;
lbl200:
                                                                                                                                // 1 sources

                                                                                                                                while (true) {
                                                                                                                                    v4[v5] = var0.b;
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block150;
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                while (true) {
                                                                                                                                    var8_15.set(BaseSiteDetector.helper14(var10_17), BaseSiteDetector.helper5(var10_17), BaseSiteDetector.helper13(var10_17));
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block151;
                                                                                                                                    throw null;
                                                                                                                                }
lbl208:
                                                                                                                                // 1 sources

                                                                                                                                while (true) {
                                                                                                                                    var11_18 = BaseSiteDetector.helper10(var10_17) / BaseSiteDetector.helper12(var10_17);
                                                                                                                                    if (((var37_8 ^ (270852513 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) + ((var37_8 & (270852513 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) << (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) - (var37_8 + (270852513 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) break block152;
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    DetectHelper001.v8 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                while (true) {
                                                                                                                                    var16_21 += var7_14.getWidth(String.valueOf(DetectHelper001.helper1()[var18_22]));
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block153;
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                while (true) {
                                                                                                                                    v1 = v4;
                                                                                                                                    if (var39_2 != var39_2) {
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        v6 = 829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        v6 = 829120142 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    if ((v6 ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) break block154;
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    throw null;
                                                                                                                                }
lbl237:
                                                                                                                                // 1 sources

                                                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                break block168;
                                                                                                                            }
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                throw null;
lbl243:
                                                                                                                                // 1 sources

                                                                                                                                while (true) {
                                                                                                                                    if (((var40_1 ^ (434301708 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                                                                        v7 = -1854434065 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        break block155;
                                                                                                                                    }
                                                                                                                                    v7 = 1594894337 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block155;
                                                                                                                                    throw null;
                                                                                                                                    while (true) {
                                                                                                                                        v7 = -167086189 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block155;
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    while (true) {
                                                                                                                                        v7 = -29014563 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block155;
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                while (true) {
                                                                                                                                    v7 = 1660026216 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                    break block155;
                                                                                                                                    break;
                                                                                                                                }
lbl261:
                                                                                                                                // 1 sources

                                                                                                                                while (true) {
                                                                                                                                    var18_23 = var7_14.getHeight();
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                                    throw null;
                                                                                                                                }
lbl265:
                                                                                                                                // 1 sources

                                                                                                                                while (true) {
                                                                                                                                    v7 = 18817988 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    break block155;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            break block169;
                                                                                                                        }
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl275:
                                                                                                                        // 1 sources

                                                                                                                        throw null;
                                                                                                                        while (true) {
                                                                                                                            v4[DetectHelper001.flowTable3[829120116 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1099766326 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var0.g;
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        while (true) {
                                                                                                                            v7 = -1881574826 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block155;
                                                                                                                            throw null;
                                                                                                                        }
lbl284:
                                                                                                                        // 1 sources

                                                                                                                        while (true) {
                                                                                                                            var7_14.render(var23_26, var20_24, -var18_23 / Double.longBitsToDouble(-7268916521610554108L ^ DetectHelper001.opaqueSeed18 ^ (-2657230503183166204L ^ DetectHelper001.opaqueSeed18)), new meteordevelopment.meteorclient.utils.render.color.Color(var24_27[DetectHelper001.flowTable3[829120115 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1777119159 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)], var24_27[DetectHelper001.flowTable3[829120118 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (192090348 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)], var24_27[DetectHelper001.flowTable3[829120117 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1031135984 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)], var15_20));
                                                                                                                            if (var34_5 - var33_4 - (208453325 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) != 0) {
                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                DetectHelper001.v9 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            break block156;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var24_27 = v1;
                                                                                                                    ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl298:
                                                                                                                    // 1 sources

                                                                                                                    throw null;
                                                                                                                    while (true) {
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    while (true) {
                                                                                                                        var13_19 = 1.0 - var11_18;
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block157;
                                                                                                                        throw null;
                                                                                                                    }
lbl306:
                                                                                                                    // 1 sources

                                                                                                                    while (true) {
                                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                        throw null;
                                                                                                                    }
lbl309:
                                                                                                                    // 1 sources

                                                                                                                    while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    break block170;
                                                                                                                }
                                                                                                                NametagUtils.begin((Vector3d)var8_15);
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block171;
                                                                                                                throw null;
lbl316:
                                                                                                                // 1 sources

                                                                                                                while (true) {
                                                                                                                    var23_26 = String.valueOf(DetectHelper001.helper1()[var22_25]);
                                                                                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl33
                                                                                                                    throw null;
                                                                                                                }
                                                                                                            }
                                                                                                            var32_34 = DetectHelper001.flowTable3[829120120 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1845169333 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                                                                            var31_33 = DetectHelper001.helper1().length;
                                                                                                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block172;
                                                                                                            throw null;
lbl325:
                                                                                                            // 1 sources

                                                                                                            while (true) {
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                                                                                throw null;
                                                                                                            }
lbl328:
                                                                                                            // 1 sources

                                                                                                            while (true) {
                                                                                                                var16_21 = 0.0;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block158;
                                                                                                                throw null;
                                                                                                            }
lbl332:
                                                                                                            // 1 sources

                                                                                                            while (true) {
                                                                                                                v8 = var37_8;
                                                                                                                if (((v8 | v8 ^ (1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) + (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                DetectHelper001.v10 ^= 1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                throw null;
                                                                                                            }
lbl341:
                                                                                                            // 1 sources

                                                                                                            while (true) {
                                                                                                                v9 = var37_8;
                                                                                                                if (v9 - v9 == 0) ** continue;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                throw new VerifyError((String)false[829120152 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                                                            }
                                                                                                            while (true) {
                                                                                                                v7 = -102478726 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block155;
                                                                                                                throw null;
                                                                                                            }
lbl353:
                                                                                                            // 1 sources

                                                                                                            while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                            ** GOTO lbl189
                                                                                                        }
                                                                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl237
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ++var22_25;
                                                                                                    break block146;
                                                                                                }
                                                                                                ** while (var15_20 > ((DetectHelper001.flowTable3[829120119 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-676840898 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (DetectHelper001.flowTable3[829120122 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1312019325 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) * (DetectHelper001.flowTable3[829120121 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ 918695367) ^ (DetectHelper001.flowTable3[829120124 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (2039729600 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))))
lbl364:
                                                                                                // 1 sources

                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                    throw null;
                                                                                                }
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                    throw null;
                                                                                                }
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                    throw null;
                                                                                                }
                                                                                                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block173;
                                                                                                throw null;
lbl372:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    if ((var36_7 ^ var35_6 ^ (-167750385 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** GOTO lbl149
                                                                                                    DetectHelper001.v11 ^= -1;
                                                                                                    throw null;
                                                                                                }
lbl376:
                                                                                                // 1 sources

                                                                                                while ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                                    throw null;
                                                                                                }
                                                                                                ** GOTO lbl309
                                                                                            }
                                                                                            var7_14.begin(var4_12);
                                                                                            ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl382:
                                                                                            // 1 sources

                                                                                            throw null;
                                                                                        }
                                                                                        v4[DetectHelper001.flowTable3[829120126 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-2087775715 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)] = var0.r;
                                                                                        ** while (true)
                                                                                    }
                                                                                    ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl388:
                                                                                    // 1 sources

                                                                                    throw null;
                                                                                }
                                                                                var10_17 = (BaseSiteDetector)var9_16.next();
                                                                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl392:
                                                                                // 1 sources

                                                                                throw null;
                                                                            }
                                                                            if ((var38_3.length ^ (829120166 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                    throw null;
                                                                                }
                                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                                    throw null;
                                                                                }
                                                                                throw new VerifyError((String)false[829120157 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                                            }
                                                                            break block174;
                                                                        }
                                                                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) ** break;
                                                                        ** while (true)
                                                                        throw null;
                                                                    }
                                                                    ** while (var22_25 >= DetectHelper001.helper1().length)
lbl407:
                                                                    // 1 sources

                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                        throw null;
                                                                    }
                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                        throw null;
                                                                    }
                                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                        throw null;
                                                                    }
                                                                    ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl414:
                                                                    // 1 sources

                                                                    throw null;
                                                                }
                                                                v7 = -845357172 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16;
                                                                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                    throw null;
                                                                }
                                                                break block155;
                                                            }
                                                            v5 = DetectHelper001.flowTable3[829120123 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1994080929 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                                            v10 = var37_8;
                                                            ** while ((v10 & (v10 ^ (1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) == 0)
lbl424:
                                                            // 1 sources

                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                throw null;
                                                            }
                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                throw null;
                                                            }
                                                            throw new VerifyError((String)false[829120171 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16]);
                                                        }
                                                        ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl431:
                                                        // 1 sources

                                                        throw null;
lbl432:
                                                        // 1 sources

                                                        while (true) {
                                                            if (((var37_8 | 786853573 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) + (var37_8 & (786853573 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) - (var37_8 + (786853573 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** GOTO lbl353
                                                            if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                                throw null;
                                                            }
                                                            throw null;
                                                        }
                                                    }
                                                    if (var18_22 < (829120144 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) * (var31_33 & (var32_34 ^ (1813133835 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) - (var31_33 ^ var32_34)) ** break;
                                                    ** while (true)
                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl24
                                                    throw null;
                                                    while (true) {
                                                        var8_15 = new Vector3d();
                                                        if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                                                        throw null;
                                                    }
                                                }
                                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl452:
                                                // 1 sources

                                                throw null;
                                            }
                                            ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl455:
                                            // 1 sources

                                            throw null;
                                        }
                                        var7_14.end();
                                        NametagUtils.end();
                                        ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl460:
                                        // 1 sources

                                        throw null;
                                    }
                                    var18_22 = DetectHelper001.flowTable3[829120125 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-812941513 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                                    if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                                        throw null;
                                    }
                                    break block144;
                                }
                                v4 = new int[DetectHelper001.flowTable3[829120128 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (1024157422 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)];
                                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl469:
                                // 1 sources

                                throw null;
                            }
                            ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl472:
                            // 1 sources

                            throw null;
                        }
                        ** while (var18_22 >= DetectHelper001.helper1().length)
lbl475:
                        // 1 sources

                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                            throw null;
                        }
                        if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                            throw null;
                        }
                        ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl480:
                        // 1 sources

                        throw null;
lbl481:
                        // 1 sources

                        while (true) {
                            var7_14 = TextRenderer.get();
                            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                            throw null;
                        }
                    }
                    ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl487:
                    // 1 sources

                    throw null;
                }
                ** while ((DetectHelper001.opaqueSeed16 | 1) != 0)
lbl490:
                // 1 sources

                throw null;
            }
            if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** GOTO lbl376
            throw null;
lbl494:
            // 1 sources

            while (true) {
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
lbl497:
            // 1 sources

            return;
lbl499:
            // 1 sources

            while (true) {
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
lbl502:
            // 1 sources

            while (true) {
                if (!DetectHelper001.helper6().isEmpty()) ** continue;
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
lbl506:
            // 1 sources

            while (true) {
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
lbl509:
            // 1 sources

            while (true) {
                var6_13 = var0.a;
                ** continue;
                break;
            }
        }
        switch (v7 * (-776386235 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-258410852 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
            case 0: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 3: 
            case 5: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ void helper8(double d) {
        if ((opaqueSeed16 | 1) == 0) {
        }
        state1 = d;
    }

    public static /* synthetic */ List helper9() {
        if ((opaqueSeed17 & 0) != 0) {
        }
        return state4;
    }

    /*
     * Exception decompiling
     */
    public static void V(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [103[DOLOOP]], but top level block is 193[SIMPLE_IF_TAKEN]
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
    private static /* synthetic */ CallSite helper10(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block26: {
            block27: {
                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                }
                var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
                var19_5 = (int)System.nanoTime();
                var14_6 = var0;
                var15_7 = var1_1;
                var16_8 = var2_2;
                var17_9 = var3_3;
                var13_10 = new int[829120165 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16];
                var8_11 = System.identityHashCode(var13_10);
                var9_12 = var8_11 + (-1014208021 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                    throw null;
                }
                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                }
                var10_13 = System.identityHashCode(var13_10) ^ (250022020 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                var11_14 = var10_13 ^ (-74329117 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                var12_15 = System.identityHashCode(var13_10) + (1427401675 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16);
                var4_16 = var3_3.toCharArray();
                if ((DetectHelper001.opaqueSeed16 | 1) == 0) {
                    throw null;
                }
                var5_17 = DetectHelper001.flowTable3[829120441 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ 1507362917;
                break block27;
                while (true) {
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(DetectHelper001.flowTable3[829120456 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1483761707 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ (-1973364609 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) & (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) {
                    v0 = -1160728928 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ var18_4;
                    break block26;
                }
                v0 = 674542516 ^ var18_4;
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = 1696306193 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ var18_4;
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = 1869359181 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ var18_4;
                break block26;
                break;
            }
lbl46:
            // 1 sources

            while (true) {
                v0 = -1148594253 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ var18_4;
                break block26;
                break;
            }
            while (true) {
                v0 = 143937519 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ var18_4;
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = 1722387070 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16 ^ var18_4;
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) break block26;
                throw null;
            }
lbl57:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = (char)((char)(var4_16[v1] ^ v1) ^ (DetectHelper001.flowTable3[829120444 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (687224444 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)));
                v3 = (char)((char)(v2 << (DetectHelper001.flowTable3[829120443 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1593040988 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v2 >>> (DetectHelper001.flowTable3[829120446 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (420765893 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) - (DetectHelper001.flowTable3[829120445 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (657034485 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)));
                v4 = (char)((char)(-((char)((char)((char)((char)((char)(v3 << (DetectHelper001.flowTable3[829120448 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1607718951 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v3 >>> (DetectHelper001.flowTable3[829120447 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1353047672 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) ^ (DetectHelper001.flowTable3[829120450 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-770374425 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) + v1) ^ v1) - v1))) + (DetectHelper001.flowTable3[829120449 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (504850871 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)));
                var4_16[v1] = (char)((char)((char)((char)((char)(v4 << (DetectHelper001.flowTable3[829120452 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-1986585202 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) | v4 >>> (DetectHelper001.flowTable3[829120451 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ (-935763020 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16))) ^ v1) + v1) + (DetectHelper001.flowTable3[829120454 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16] ^ -423433269)) + (DetectHelper001.flowTable3[313] ^ (-351144841 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)));
                ** continue;
                break;
            }
lbl64:
            // 1 sources

            throw null;
lbl66:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
lbl70:
            // 1 sources

            while (true) {
                ++var5_17;
                if ((var11_14 ^ var10_13 ^ (-74329117 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (829120141 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) != 0) ** continue;
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
lbl75:
            // 1 sources

            while (true) {
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
lbl78:
            // 1 sources

            while (true) {
                if ((DetectHelper001.opaqueSeed16 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch ((v0 ^ var18_4) * (-386690627 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16) ^ (-1688023171 + DetectHelper001.opaqueSeed17 ^ DetectHelper001.opaqueSeed16)) {
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 3: 
            case 5: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ void helper11(double d) {
        if ((opaqueSeed16 ^ opaqueSeed16) != 0) {
        }
        state14 = d;
    }

    public DetectHelper001() {
        if ((opaqueSeed16 | 1) != 0) {
            if ((opaqueSeed16 | 1) == 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    public static /* synthetic */ void helper12(double d) {
        if ((opaqueSeed16 ^ opaqueSeed16) != 0) {
        }
        state11 = d;
    }

    /*
     * Exception decompiling
     */
    public static void u(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [255[DOLOOP]], but top level block is 401[SIMPLE_IF_TAKEN]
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

    private static /* synthetic */ CallSite helper13(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        int n;
        if ((opaqueSeed16 ^ opaqueSeed16) != 0) {
        }
        char[] cArray = "\u0000\u001aInconsistent flow at 30015\u0000\u001aInconsistent flow at 31652\u0000\u001aInconsistent flow at 48318\u0000\u001aInconsistent flow at 20553\u0000\u001aInconsistent flow at 59176\u0000\u001aInconsistent flow at 39217\u0000\u001aInconsistent flow at 40090\u0000\u001aInconsistent flow at 16284\u0000\u001aInconsistent flow at 36626\u0000\u001aInconsistent flow at 35685\u0000\u001aInconsistent flow at 26165\u0000\u001aInconsistent flow at 12213\u0000\u001aInconsistent flow at 62634\u0000\u001aInconsistent flow at 13148\u0000\u001aInconsistent flow at 19453\u0000\u001aInconsistent flow at 21311\u0000\u001aInconsistent flow at 15483\u0000\u001aInconsistent flow at 41808\u0000\u001aInconsistent flow at 16753\u0000\u001aInconsistent flow at 18220\u0000\u001aInconsistent flow at 22325\u0000\u001aInconsistent flow at 49234\u0000\u001aInconsistent flow at 13890\u0000\u001aInconsistent flow at 54998\u0000\u001aInconsistent flow at 46180\u0000\u001aInconsistent flow at 43249\u0000\u001aInconsistent flow at 13816\u0000\u001aInconsistent flow at 37960\u0000\u001aInconsistent flow at 53057\u0000\u0019Inconsistent flow at 9662\u0000\u001aInconsistent flow at 50177\u0000\u001aInconsistent flow at 42532\u0000\u001aInconsistent flow at 46230\u0000\u001aInconsistent flow at 54601".toCharArray();
        int n2 = cArray.length;
        String[] stringArray = new String[34];
        int n3 = 829120142 + opaqueSeed17 ^ opaqueSeed16;
        for (int i = 829120142 + opaqueSeed17 ^ opaqueSeed16; i < n2; i += n) {
            char c = cArray[i++];
            char c2 = cArray[i++];
            n = c << (829120158 + opaqueSeed17 ^ opaqueSeed16) | c2;
            char[] cArray2 = new char[n];
            for (int j = 829120142 + opaqueSeed17 ^ opaqueSeed16; j < n; ++j) {
                cArray2[j] = cArray[i + j];
                if ((opaqueSeed16 | 1) != 0) continue;
                throw null;
            }
            stringArray[n3++] = new String(cArray2);
            Arrays.fill(cArray2, (char)(829120142 + opaqueSeed17 ^ opaqueSeed16));
            if ((opaqueSeed16 | 1) != 0) continue;
            throw null;
        }
        Arrays.fill(cArray, (char)(829120142 + opaqueSeed17 ^ opaqueSeed16));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    public static /* synthetic */ Random helper14() {
        if ((opaqueSeed17 & 0) != 0) {
        }
        return state6;
    }

    public static /* synthetic */ double helper15() {
        if ((opaqueSeed17 & 0) != 0) {
        }
        return state14;
    }

    private static /* synthetic */ int $j6b08cc4c(int n) {
        return (n ^ 0xB5F9246) + 1707996525;
    }
}
