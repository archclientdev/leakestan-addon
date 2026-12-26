/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  meteordevelopment.meteorclient.MeteorClient
 *  meteordevelopment.meteorclient.events.render.Render2DEvent
 *  meteordevelopment.meteorclient.events.render.Render3DEvent
 *  meteordevelopment.meteorclient.events.world.BlockUpdateEvent
 *  meteordevelopment.meteorclient.events.world.TickEvent$Post
 *  meteordevelopment.meteorclient.renderer.ShapeMode
 *  meteordevelopment.meteorclient.settings.BoolSetting$Builder
 *  meteordevelopment.meteorclient.settings.IntSetting$Builder
 *  meteordevelopment.meteorclient.settings.Setting
 *  meteordevelopment.meteorclient.settings.SettingGroup
 *  meteordevelopment.meteorclient.systems.modules.Module
 *  meteordevelopment.meteorclient.utils.render.color.Color
 *  meteordevelopment.orbit.EventHandler
 *  net.minecraft.class_1923
 *  net.minecraft.class_1937
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2818
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import leakestan.LeakestanAddon;
import leakestan.ModuleHelper009;
import leakestan.TeleportMarkerRenderer;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_638;

/*
 * Exception performing whole class analysis ignored.
 */
public class AmethystEspModule
extends Module {
    public static int state1;
    public Setting state2;
    public static int state3;
    public static int state4;
    public Map state5;
    public static double state6;
    public static int state7;
    public static int state8;
    public static double state9;
    public static int state10;
    public Set state11;
    public static int[] flowTable12;
    public SettingGroup state13;
    public static int state14;
    public static Color state15;
    public static int[][] state16;
    public static Color state17;
    public Setting state18;
    public ExecutorService state19;
    public AtomicBoolean state20;
    public Set state21;
    public int state22;
    public static int state23;
    public static int state24;
    public LinkedBlockingQueue state25;
    public static ThreadLocal threadState26;
    public static Object[] state27;
    public static /* synthetic */ int state28;
    public Setting state29;
    public Setting state30;
    public static AmethystEspModule state31;
    private static final /* synthetic */ int opaqueSeed32;
    private static final /* synthetic */ int opaqueSeed33;
    private static final /* synthetic */ long opaqueSeed34;
    private static /* synthetic */ long opaqueSeed35;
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
    private static /* synthetic */ String[] stringPool11;
    private static /* synthetic */ String[] stringPool12;
    private static /* synthetic */ String[] stringPool13;
    private static /* synthetic */ String[] stringPool14;
    private static /* synthetic */ String[] stringPool15;
    private static /* synthetic */ String[] stringPool16;
    private static /* synthetic */ String[] stringPool17;
    private static /* synthetic */ String[] stringPool18;
    private static /* synthetic */ String[] stringPool19;
    private static /* synthetic */ String[] stringPool20;
    private static /* synthetic */ String[] stringPool21;
    private static /* synthetic */ String[] stringPool22;
    private static /* synthetic */ String[] stringPool23;
    private static /* synthetic */ String[] stringPool24;
    private static /* synthetic */ String[] stringPool25;
    private static /* synthetic */ String[] stringPool26;
    private static /* synthetic */ String[] stringPool27;
    private static /* synthetic */ String[] stringPool28;
    private static /* synthetic */ String[] stringPool29;
    private static /* synthetic */ String[] stringPool30;
    private static /* synthetic */ String[] stringPool31;
    private static /* synthetic */ String[] stringPool32;
    private static /* synthetic */ String[] stringPool33;
    private static /* synthetic */ String[] stringPool34;
    private static /* synthetic */ String[] stringPool35;
    private static /* synthetic */ String[] stringPool36;
    private static /* synthetic */ String[] stringPool37;
    private static /* synthetic */ String[] stringPool38;
    private static /* synthetic */ String[] stringPool39;
    private static /* synthetic */ String[] stringPool40;
    private static /* synthetic */ String[] stringPool41;
    private static /* synthetic */ String[] stringPool42;
    private static /* synthetic */ String[] stringPool43;
    private static /* synthetic */ String[] stringPool44;
    private static /* synthetic */ String[] stringPool45;
    private static /* synthetic */ String[] stringPool46;
    private static /* synthetic */ String[] stringPool47;
    private static /* synthetic */ String[] stringPool48;
    private static /* synthetic */ String[] stringPool49;
    private static /* synthetic */ String[] stringPool50;
    private static /* synthetic */ String[] stringPool51;

    public static /* synthetic */ Object[] helper1() {
        if ((opaqueSeed32 | 1) == 0) {
        }
        return state27;
    }

    public static /* synthetic */ Setting helper2(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed32 | 1) == 0) {
        }
        return amethystEspModule.state29;
    }

    private static /* synthetic */ CallSite helper3(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        int n;
        if ((opaqueSeed33 & 0) != 0) {
        }
        char[] cArray = "\u0000\u001aInconsistent flow at 39761\u0000\u001aInconsistent flow at 11927\u0000\u001aInconsistent flow at 31580\u0000\u001aInconsistent flow at 35640\u0000\u001aInconsistent flow at 57129\u0000\u001aInconsistent flow at 23619\u0000\u001aInconsistent flow at 30547\u0000\u001aInconsistent flow at 22477\u0000\u001aInconsistent flow at 15832\u0000\u001aInconsistent flow at 37528\u0000\u001aInconsistent flow at 14255\u0000\u001aInconsistent flow at 50486\u0000\u001aInconsistent flow at 43889\u0000\u001aInconsistent flow at 46789\u0000\u001aInconsistent flow at 32973\u0000\u001aInconsistent flow at 54543\u0000\u001aInconsistent flow at 27615\u0000\u001aInconsistent flow at 40184\u0000\u0019Inconsistent flow at 1735\u0000\u001aInconsistent flow at 39497\u0000\u001aInconsistent flow at 52393\u0000\u001aInconsistent flow at 27234\u0000\u001aInconsistent flow at 54492\u0000\u001aInconsistent flow at 64663\u0000\u001aInconsistent flow at 11276\u0000\u001aInconsistent flow at 63076\u0000\u001aInconsistent flow at 24672\u0000\u001aInconsistent flow at 43075\u0000\u001aInconsistent flow at 30884\u0000\u001aInconsistent flow at 21752\u0000\u0019Inconsistent flow at 1094\u0000\u001aInconsistent flow at 19692\u0000\u0019Inconsistent flow at 5590\u0000\u001aInconsistent flow at 41207\u0000\u001aInconsistent flow at 16857\u0000\u001aInconsistent flow at 14118\u0000\u001aInconsistent flow at 59849\u0000\u001aInconsistent flow at 42419\u0000\u001aInconsistent flow at 14415\u0000\u001aInconsistent flow at 44841\u0000\u001aInconsistent flow at 10595\u0000\u001aInconsistent flow at 24545\u0000\u001aInconsistent flow at 21351\u0000\u001aInconsistent flow at 10896\u0000\u0019Inconsistent flow at 5966\u0000\u001aInconsistent flow at 28108".toCharArray();
        int n2 = cArray.length;
        String[] stringArray = new String[139217754 + opaqueSeed33 ^ opaqueSeed32];
        int n3 = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        for (int i = 0; i < n2; i += n) {
            char c = cArray[i++];
            char c2 = cArray[i++];
            n = c << (139217784 + opaqueSeed33 ^ opaqueSeed32) | c2;
            char[] cArray2 = new char[n];
            for (int j = 139217800 + opaqueSeed33 ^ opaqueSeed32; j < n; ++j) {
                cArray2[j] = cArray[i + j];
                if ((opaqueSeed32 | 1) != 0) continue;
                throw null;
            }
            stringArray[n3++] = new String(cArray2);
            Arrays.fill(cArray2, (char)(139217800 + opaqueSeed33 ^ opaqueSeed32));
            if ((opaqueSeed32 | 1) != 0) continue;
            throw null;
        }
        if ((opaqueSeed32 | 1) == 0) {
        }
        Arrays.fill(cArray, (char)(139217800 + opaqueSeed33 ^ opaqueSeed32));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    /*
     * Exception decompiling
     */
    public void Y(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [138[DOLOOP]], but top level block is 222[SIMPLE_IF_TAKEN]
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
     * Opcode count of 15170 triggered aggressive code reduction.  Override with --aggressivesizethreshold.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public AmethystEspModule() {
        block567: {
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1 = new char[139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = (long)(-2040457281 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ -7046029254386353131L;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(982907140 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217923 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -424113795);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217922 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1527154548 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217927 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-903871191 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217893 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (469001321 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217920 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-770108972 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217528 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1669711531 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217904 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1863972025));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(982907140 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217535 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1412012393 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217534 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1032778498 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217946 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1816404020 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217490 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-995375372 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217960 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (123084705 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217578 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1972956029 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217896 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (387983393 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217895 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-824710162 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139187098 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(982907140 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217579 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1557701169] = (char)(139194555 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217520 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1680517536 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217985 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1156896814 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217493 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1901515485 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217492 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1709315226 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217892 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1294335199 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(36258 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2072882729 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[6] = (char)(AmethystEspModule.flowTable12[139217952 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1630791174 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (297100628 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217510 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1965557570 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217509 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1230268504 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217945 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1684861678 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (720140695 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> 31;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217881 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (989788632 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217978 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (717456821 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(982907140 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217939 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-816970928 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217938 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1780089602 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217587 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-829418827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217878 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-674566801 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217802 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2011935329 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217935 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (37222717 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217934 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (68632445 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[342] ^ (-1210942940 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217894 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1143712153 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[6] ^ (1906607971 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139184857 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217600 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1885060946 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            v0 = new String(var1_1);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1 = new char[139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = ((long)(1990034788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34)) * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139225170 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139196184 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139218835 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139219715 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139226509 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139195783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139242557 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139244208 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139233543 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139245690 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)1560628097 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139189981 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(8314 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139211827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * -3372029247567499371L + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)13;
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139189487 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & 65535);
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217786 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217786 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139208447 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139208685 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)16;
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139220651 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139226360 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139239183 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(40772 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> 31;
            var1_1[139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(57809 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139239827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1263502599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139240513 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            super(LeakestanAddon.CATEGORY, v0, new String(var1_1));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            this.state13 = this.settings.getDefaultGroup();
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1 = new char[AmethystEspModule.flowTable12[139217494 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1017062676 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = (long)(1682106028 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(424449278 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> 31;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217941 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-508933907 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217882 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-359714283 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(424449278 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217975 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1146561671 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[210] ^ (-486064652 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139214521 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1199890089 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[314] ^ (-1165615999 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217485 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1914570668 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217868 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1552147334] = (char)(139185334 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217937 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-755817309 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1528090525 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1733856516 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217537 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-997153610 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1945215694 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217484 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-360943192 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217806 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (264164313 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217582 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (655134479 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)318790538 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> 31;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217541 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1906476222 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139240023 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217932 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-598916428 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217591 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2087877986 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1626678686 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & 65535);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(424449278 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217943 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1682071976 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217942 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1931084634 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217489 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (535006498 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217536 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (135339016 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217956 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1026717810 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217514 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-626929859 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217581 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (4671017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217580 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-976328929 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217891 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1088888973 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139201044 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217803 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1801613815 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[9] = (char)(139205962 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & 65535);
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217931 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-476177028 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139226311 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217601 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2106168847 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(424449278 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217497 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1228503514 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217944 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1374830849 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217874 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (483394372 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            v1 = new String(var1_1);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1 = new char[AmethystEspModule.flowTable12[139217533 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (217570560 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = (long)(79836226 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(695945450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217527 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1432075560 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139205473 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1475022158 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217989 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (862797249 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217530 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1247557667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217529 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (909265904 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217804 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (286406722 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139217078 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * -3372029247567499371L + ((long)1664157598 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139232029 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217538 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-364983767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-834045109 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217574 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-413771169 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217573 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (758402920 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217885 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1424984095 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(695945450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217926 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1444730653 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217925 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (284043590 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217496 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1935195342 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217970 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (787008122 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(695945450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217867 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2023817899 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (739104001 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * -3372029247567499371L + ((long)(695945450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139212555 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217918 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-121697312 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217576 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1456150603 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217912 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (215291405 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217911 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1737148837 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (430714464 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1638883933 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217884 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1245397929 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(695945450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217540 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (973992349 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217539 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-383133346 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217909 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1297230135 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139226446 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(695945450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139207809 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(695945450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[10] = (char)(139245883 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217953 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1467543785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217605 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1205441851 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217603 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (541632913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217602 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-248938258 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217901 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1763470525 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[221] ^ (1598443940 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217515 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (489330144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217526 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (995693822 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217532 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (87415086 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139242394 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & 65535);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            this.state29 = this.state13.add((Setting)((IntSetting.Builder)((IntSetting.Builder)((IntSetting.Builder)new IntSetting.Builder().name(v1)).description(new String(var1_1))).defaultValue((Object)(AmethystEspModule.flowTable12[139217928 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1086217630 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))).range(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32, 139217768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32).sliderRange(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32, 32).build());
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1 = new char[AmethystEspModule.flowTable12[139217964 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (529941776 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = (long)(AmethystEspModule.flowTable12[139217503 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1854167993 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(-777687422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)0;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> 31;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217801 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1280249643 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(-777687422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139228519 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[330] ^ (625895811 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217966 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2018933610 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217877 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1623828336 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139239990 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(-777687422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217776 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (525634725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[0x84C4C48 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1800459305 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(-777687422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[151] ^ -625687669);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217908 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1059381947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * -3372029247567499371L + ((long)(-777687422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217954 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1551388896] = (char)(139200537 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217910 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1316710626 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(-777687422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217972 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (29587386 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217488 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2070209171 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139215951 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(-777687422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217889 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1027103411 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1321856539 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)-606126842 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217524 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1202681973);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217940 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1320744434);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(736 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217982 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (129683859 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            v2 = new String(var1_1);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1 = new char[139217763 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = ((long)(AmethystEspModule.flowTable12[139217933 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1461044765 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34)) * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1808781075 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217571 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-144415192 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217570 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1469387718 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var1_1[AmethystEspModule.flowTable12[139217569 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-310024443 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217568 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (369797583 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217567 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1408722011 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[362] ^ (488289347 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217565 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1566653820 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217564 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 151570124);
            var1_1[AmethystEspModule.flowTable12[139217563 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1264164000 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217562 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1290935652 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217561 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (750614292 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217560 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (782702467 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217559 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1743415206 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217558 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1701139473 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var1_1[AmethystEspModule.flowTable12[139217557 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (495980224 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217556 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-844125431 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217555 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (742636138 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217554 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (810035800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217553 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-276336097 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[376] ^ (51477701 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var1_1[AmethystEspModule.flowTable12[377] ^ (-770389820 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217550 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (269454213 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217549 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1862921323 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217548 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-52048163 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217547 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 497078934);
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217546 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (12199959 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var1_1[AmethystEspModule.flowTable12[139217545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1958315012 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217672 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2008989848 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217671 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1193925557 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217670 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2049577731 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217669 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (695913854 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[388] ^ (-847818198 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var1_1[AmethystEspModule.flowTable12[139217667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1350058470 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217666 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1690437126 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217665 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -2138741560));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217664 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1038218795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217663 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-343582464 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217662 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1382178916 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var1_1[AmethystEspModule.flowTable12[139217661 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (671408233 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217660 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1303513179 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217659 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1226403159 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217658 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-711304307 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[399] ^ (1994593402 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139227409 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139217311 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)9;
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139236213 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[10] = (char)(139195552 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> 31;
            var1_1[139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139184062 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139229970 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139243012 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * -3372029247567499371L + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217786 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[14] = (char)(139194937 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)15;
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139186462 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139203315 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * -3372029247567499371L + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139233454 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)18;
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139198661 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139188387 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139186566 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & 65535);
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139218015 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(36648 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> 31;
            var1_1[139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139241770 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)24;
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217776 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(53363 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139189719 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217774 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217774 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139208960 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139189765 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)-1550078767 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217772 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217772 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139225433 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139214667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & 65535);
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217770 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217770 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139211429 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139236081 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[32] = (char)(139233075 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139219655 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217766 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217766 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139188696 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & 65535);
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217765 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217765 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139203125 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(1776345143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217764 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var1_1[139217764 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139240865 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            this.state30 = this.state13.add((Setting)((IntSetting.Builder)((IntSetting.Builder)((IntSetting.Builder)new IntSetting.Builder().name(v2)).description(new String(var1_1))).defaultValue((Object)(139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))).range(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32, 139217828 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32).sliderRange(AmethystEspModule.flowTable12[139217873 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1028219594 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), AmethystEspModule.flowTable12[139217872 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-546839860 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)).build());
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1 = new char[AmethystEspModule.flowTable12[139217866 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1452577344];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = (long)(1230141725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[269] ^ (1973250551 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217482 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-188970721 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217481 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1640001587 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217962 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1586959798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139244787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[21] ^ (149988137 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)1803183480 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139188233 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(558016144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1718880792] = (char)(139232498 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217593 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (712344124 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217513 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (337264575 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217512 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1355427242 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217596 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2021689243 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217521 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1002675982 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(558016144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217543 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (863194996 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217542 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (670846435 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[4] = (char)(AmethystEspModule.flowTable12[139217506 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1586722161 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(558016144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217597 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-455456032 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217973 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-353911651 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217595 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (710695502 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217590 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1996452693 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-915227435 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[26] ^ (-188681526 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217919 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1814028460 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217544 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-656405817 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217870 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (59008733 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(558016144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[200] ^ (-13392437 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217584 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1426719310 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217980 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1820274147 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217604 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 955583970] = (char)(AmethystEspModule.flowTable12[139217517 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-743498410 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217968 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1606521435 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 0xFFFFFFFFL) + (long)(139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> 31;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217501 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1904688360 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & 65535);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(558016144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 743160889);
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1987935089);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139231926 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[201] ^ (-1694648072 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217592 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1722756618 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217981 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-352281138 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1367191709 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217965 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1760846193 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * -3372029247567499371L + ((long)(AmethystEspModule.flowTable12[139217786 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1894928432 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1309597285 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217950 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1538202165 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217969 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1710262566 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217957 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1469761547 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & 65535);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(558016144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217888 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2022404195 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217887 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1168475704 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217504 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (743611029 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217971 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1359091343 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217930 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1420748567 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
            var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(558016144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217991 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1946093925 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217990 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (329523045 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var1_1[AmethystEspModule.flowTable12[139217958 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1344278920 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217523 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1512358051 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            v3 = (BoolSetting.Builder)new BoolSetting.Builder().name(new String(var1_1));
            v4 = new int[AmethystEspModule.flowTable12[139217772 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-855428720 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)];
            v4[AmethystEspModule.flowTable12[139217771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (989898773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217770 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1894494605 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-303896757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1659374608 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[33] ^ 1415568003] = AmethystEspModule.flowTable12[139217766 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1350537566 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[35] ^ (-493429751 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217764 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1584478862 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217763 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1916467557 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217762 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1111720373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217761 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (289975648 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217760 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (168913107 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217759 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (701005165 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217758 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 808331214;
            v4[AmethystEspModule.flowTable12[139217757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1266754846] = AmethystEspModule.flowTable12[139217756 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1778324290 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217755 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1716490755 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217754 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1858436063 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217753 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (803741103 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217752 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-75392928 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217751 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (756603769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217750 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1960403108;
            v4[AmethystEspModule.flowTable12[139217749 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-44058907 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217748 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -816867134;
            v4[AmethystEspModule.flowTable12[139217747 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-802179482 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217746 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1834634448 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217745 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (461310998 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217744 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1423334024 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217743 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1184633659 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217742 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1657013337 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217741 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-975624953 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217740 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1256908942 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217739 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1354515534 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217738 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1811555960 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217737 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -559542617] = AmethystEspModule.flowTable12[139217864 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-70180833 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217863 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1501126939 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[66] ^ (-1727466903 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217861 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1119938114 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217860 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -310323451;
            v4[AmethystEspModule.flowTable12[139217859 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-983428993 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217858 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (160848270 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217857 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2028425647 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217856 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1532804590 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217855 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-108026925 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217854 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1566322666 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217853 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1845234597 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217852 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1786461481 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[77] ^ (1285363337 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[78] ^ (1314904069 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217849 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (696863476 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217848 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1225502877;
            v4[AmethystEspModule.flowTable12[139217847 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-453785017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217846 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (336794842 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217845 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-135869289 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217844 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (542249498 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217843 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1334190633 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217842 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (216148570 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[87] ^ (1483440980 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217840 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-86404221 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217839 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1127446013 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217838 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -581315141;
            v4[AmethystEspModule.flowTable12[139217837 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2037548314 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217836 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1493747042 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217835 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1059488960 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217834 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (286609798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217833 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1759645394 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217832 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-733340153 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217831 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (501712254 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217830 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1310729188 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217829 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1539853790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217828 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1093743496 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1726217892 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217826 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-614241824 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217825 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-56452557 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217824 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1544133470;
            v4[AmethystEspModule.flowTable12[139217823 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1498344314] = AmethystEspModule.flowTable12[139217822 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-332428345 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217821 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1391425415 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217820 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1998807203 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217819 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1730268942 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217818 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2031077712 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217817 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 218230359] = AmethystEspModule.flowTable12[139217816 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1947028047 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217815 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (22027715 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217814 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (983626257 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            v4[AmethystEspModule.flowTable12[139217813 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1205270597 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = AmethystEspModule.flowTable12[139217812 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (968461422 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var6_3 = AmethystEspModule.flowTable12[139217810 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1722910182;
            var5_4 = AmethystEspModule.flowTable12[139217811 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1614907547 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var4_5 = v4;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var7_6 = new char[var4_5.length];
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var9_8 = (long)var5_4 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ -7046029254386353131L;
            var8_7 = AmethystEspModule.flowTable12[139217808 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (122050568 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl1561
            throw null;
            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217876 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1169218278 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217865 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (522490768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217525 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-174494053 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[295] ^ (594136593 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217948 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1269803854 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217499 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1349368477 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217588 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -2048771578 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217511 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (137514854 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state18 = this.state13.add((Setting)((BoolSetting.Builder)((BoolSetting.Builder)((BoolSetting.Builder)new BoolSetting.Builder().name(v5)).description(new String(var1_1))).defaultValue((Object)((boolean)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))).build());
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state21 = ConcurrentHashMap.newKeySet();
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state11 = ConcurrentHashMap.newKeySet();
                this.state5 = new ConcurrentHashMap<K, V>();
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state19 = Executors.newSingleThreadExecutor((ThreadFactory)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Runnable;)Ljava/lang/Thread;, v1(java.lang.Runnable ), (Ljava/lang/Runnable;)Ljava/lang/Thread;)());
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state25 = new LinkedBlockingQueue<E>();
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state20 = new AtomicBoolean(false);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                AmethystEspModule.state31 = this;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) return;
                throw null;
            }
lbl1266:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1 = new char[AmethystEspModule.flowTable12[139217784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (883693122 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)];
                var2_2 = (long)(844244692 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34);
                var2_2 = var2_2 * -3372029247567499371L + ((long)(26848250 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217805 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1093232787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217967 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-306784957 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[157] ^ (-409135080 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217898 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1261604196 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139240054 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                var2_2 = var2_2 * -3372029247567499371L + ((long)(AmethystEspModule.flowTable12[139217921 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2089350249 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217880 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1430591299 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217879 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-688363556 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217871 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -976724139] = (char)(AmethystEspModule.flowTable12[139217522 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1962821505 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * -3372029247567499371L + ((long)(AmethystEspModule.flowTable12[139217917 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1507469159 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)3;
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(AmethystEspModule.flowTable12[139217906 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1164547688 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(26848250 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139235659 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217883 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -589121468));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(26848250 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)5;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217502 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (173419469 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139189577 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[320] ^ -246052463));
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(26848250 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2106444996 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1309788834 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217606 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (997597283 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217491 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1286998406 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217936 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1425069080 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217987 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1442611605 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217986 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1561518472 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217577 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2017353099 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217869 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1856110679 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[0x84C4C44 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-486847436 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217886 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ -1752016807) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> 31;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[317] ^ -1508050427] = (char)(AmethystEspModule.flowTable12[139217508 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1195490479 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217903 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (486853112 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[9] = (char)(AmethystEspModule.flowTable12[139217498 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2077046311 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217599 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1844618912 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217979 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-774970542 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217915 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1044029016 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217914 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-243988864 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217916 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1940863090 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(139218765 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217589 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1215112255 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * -3372029247567499371L + ((long)(AmethystEspModule.flowTable12[139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-208409714 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217900 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1623489263 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(51151 ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                v5 = new String(var1_1);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1 = new char[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = (long)(AmethystEspModule.flowTable12[139217575 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1104019778 ^ AmethystEspModule.state28) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (376881630 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217924 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1997764880 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217607 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 1414093674] = (char)(139189660 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217518 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1654378625 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217890 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (997022929 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217487 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (336648816 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217907 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1560523074 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217959 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-683968119 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217585 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2042336747 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217516 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1525319796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[233] ^ 1479893385] = (char)(AmethystEspModule.flowTable12[139217949 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ 113486054 ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217507 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-2077912274 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(577551709 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217519 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-104265933 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217583 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1314246051 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[181] ^ (-1466137253 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217977 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1746865112 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[208] ^ (-1121921089 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217594 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-320351629 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(577551709 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(AmethystEspModule.flowTable12[139217961 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-67153758 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 ^= var2_2 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var1_1[AmethystEspModule.flowTable12[139217897 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (783401584 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (char)(AmethystEspModule.flowTable12[139217929 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1461066138 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var2_2 & (AmethystEspModule.flowTable12[139217495 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2024915689 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var2_2 = var2_2 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(AmethystEspModule.flowTable12[139217947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-1801898737 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 0xFFFFFFFFL) + (long)(AmethystEspModule.flowTable12[139217500 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (2043877900 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                var2_2 ^= var2_2 >>> (AmethystEspModule.flowTable12[139217902 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1177823667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl-1000:
            // 1 sources

            {
                var9_8 ^= var9_8 >>> (AmethystEspModule.flowTable12[139217807 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (1833740798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) throw null;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var7_6[var8_7] = (char)(var4_5[var8_7] ^ (AmethystEspModule.flowTable12[139217809 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] ^ (-636669368 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (int)var9_8);
                ++var8_7;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
lbl1561:
                // 3 sources

                if (var8_7 < var4_5.length) {
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                } else {
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block567;
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var9_8 = var9_8 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)var6_3 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)var8_7;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue;
                throw null;
                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
            }
lbl1593:
            // 1 sources

            throw null;
        }
        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            throw null;
        }
        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            throw null;
        }
        this.state2 = this.state13.add((Setting)((BoolSetting.Builder)((BoolSetting.Builder)v3.description(new String(var7_6))).defaultValue((Object)((boolean)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))).build());
        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl1601:
        // 1 sources

        throw null;
    }

    /*
     * Exception decompiling
     */
    public void i() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [138[DOLOOP]], but top level block is 203[SIMPLE_IF_TAKEN]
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
    public static /* synthetic */ void U(int var0, int var1_1) {
        block212: {
            block211: {
                block210: {
                    block209: {
                        block208: {
                            block207: {
                                block206: {
                                    block205: {
                                        block213: {
                                            block215: {
                                                block214: {
                                                    if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                                                    }
                                                    var15_2 = (int)System.nanoTime();
                                                    var13_3 = var0;
                                                    var14_4 = var1_1;
                                                    var12_5 = new int[139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                                                    var7_6 = System.identityHashCode(var12_5);
                                                    var8_7 = var7_6 ^ (1906993198 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                    var9_8 = System.identityHashCode(var12_5) ^ (593684916 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                    var10_9 = var9_8 ^ (1399535984 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                                    }
                                                    var11_10 = System.identityHashCode(var12_5) + (1740805753 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                    v0 = var13_3;
                                                    if (v0 - v0 == 0) break block214;
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    v1 = 1812411846;
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                        throw new VerifyError(AmethystEspModule.stringPool5[139217760 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                        while (true) {
                                                            if (((var15_2 ^ (1537524109 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                                v2 = -1949294972 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                    throw null;
                                                                }
                                                            } else {
                                                                v2 = 641761913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            }
                                                            break block205;
                                                            break;
                                                        }
lbl35:
                                                        // 1 sources

                                                        while (true) {
                                                            if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                                            }
                                                            var16_15 = var2_11;
                                                            v3 = -1405843672 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block206;
                                                            throw null;
                                                        }
                                                        throw new VerifyError(AmethystEspModule.stringPool6[139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                        while (true) {
                                                            if (((var15_2 ^ (-425855923 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                                v4 = 1133408044 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                break block207;
                                                            }
                                                            v4 = -1605915954 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            var17_16 -= 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if (((var15_2 ^ (-1111317787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                                v5 = -571333392 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                break block208;
                                                            }
                                                            v5 = -187356799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block208;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            v4 = 359334205 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                            throw null;
                                                        }
lbl64:
                                                        // 1 sources

                                                        while (true) {
                                                            v4 = 1789116745 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            v4 = -2127471951 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                            throw null;
                                                        }
lbl72:
                                                        // 1 sources

                                                        while (true) {
                                                            var16_15 = (-(33086286 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (139217767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1273454320 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) * var16_15;
                                                            if (((var15_2 ^ (-427264833 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                                v3 = 126114507;
                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                    throw null;
                                                                }
                                                                break block206;
                                                            }
                                                            v3 = -140475015 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block206;
                                                            throw null;
                                                            while (true) {
                                                                var19_18 = var3_12;
                                                                var18_17 = var16_15;
                                                                v6 = 1755568729 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block209;
                                                                throw null;
                                                            }
                                                            break;
                                                        }
                                                        throw new VerifyError(AmethystEspModule.stringPool7[139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                        while (true) {
                                                            v4 = -686900233 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            var20_19 = var21_20 * var22_21;
                                                            v7 = ((var15_2 ^ (977333174 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0 ? 579011381 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 : 1105026487 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            break block210;
                                                            break;
                                                        }
                                                        while (true) {
                                                            if (((var15_2 ^ (-669585494 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 1) != 0) {
                                                                v6 = -2020857244 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                break block209;
                                                            }
                                                            v6 = -850576701 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block209;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            var16_15 = var18_17 + var19_18;
                                                            v3 = 621576522 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block206;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            v3 = 702056643 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block206;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            var16_15 = var2_11;
                                                            v3 = -1104117531 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            break block206;
                                                            break;
                                                        }
                                                        while (true) {
                                                            v2 = 58682589 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                            break block205;
                                                            break;
                                                        }
                                                    }
                                                    break block213;
                                                }
                                                if (((var15_2 ^ (1458692949 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block215;
                                                v1 = 142863033 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block213;
                                            }
                                            v1 = -710998709 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block213;
                                            throw null;
                                            while (true) {
                                                v3 = 1747751586 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block206;
                                                break;
                                            }
                                            while (true) {
                                                var22_21 = (Integer)AmethystEspModule.helper1()[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                                                var21_20 = var20_19;
                                                if (((var15_2 ^ (522593359 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                    v8 = 1951724207 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    break block211;
                                                }
                                                v8 = -109285447 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block211;
                                                throw null;
                                            }
                                            while (true) {
                                                v7 = 802252532 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block210;
                                                throw null;
                                            }
                                            while (true) {
                                                v7 = 1989924848 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block210;
                                                throw null;
                                            }
lbl152:
                                            // 1 sources

                                            while (true) {
                                                var22_21 = var20_19 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                var21_20 = var1_1;
                                                v8 = 1089608290 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block211;
                                                break;
                                            }
                                            while (true) {
                                                var23_22 = var2_11;
                                                if (((var15_2 ^ (1657808481 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                    v9 = -933662913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                    break block212;
                                                }
                                                v9 = 1401483616 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block212;
                                                throw null;
                                            }
                                            while (true) {
                                                v4 = -2115318158 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block207;
                                                break;
                                            }
                                            while (true) {
                                                v4 = -390861447;
                                                break block207;
                                                break;
                                            }
                                            while (true) {
                                                v4 = -1380838938 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                throw null;
                                            }
lbl175:
                                            // 1 sources

                                            while (true) {
                                                var17_16 = (var5_13 ^ var6_14) - (139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * ((var5_13 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & var6_14);
                                                v5 = -281007214 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block208;
                                                throw null;
                                            }
                                            while (true) {
                                                var23_22 = var2_11;
                                                v9 = -500568418 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block212;
                                                break;
                                            }
                                            while (true) {
                                                var23_22 = 2 * (var5_13 | var6_14) - (var5_13 ^ var6_14);
                                                v9 = 2011618857 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block212;
                                                throw null;
                                            }
                                            throw new VerifyError(AmethystEspModule.stringPool8[139217759 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                            while (true) {
                                                v4 = 1288134787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                throw null;
                                            }
lbl195:
                                            // 2 sources

                                            while (true) {
                                                v4 = 880831322 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                throw null;
                                            }
                                            while (true) {
                                                v2 = -207619669 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block205;
                                                break;
                                            }
                                            while (true) {
                                                v2 = -1099910958 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block205;
                                                throw null;
                                            }
lbl206:
                                            // 1 sources

                                            while (true) {
                                                v1 = 1240502740 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block213;
                                                throw null;
                                            }
lbl210:
                                            // 1 sources

                                            while (true) {
                                                var23_22 = var2_11;
                                                v9 = -1093393451 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block212;
                                                throw null;
                                            }
                                            while (true) {
                                                var19_18 = var1_1;
                                                var18_17 = var16_15;
                                                v6 = 1841072718 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block209;
                                                throw null;
                                            }
                                            while (true) {
                                                v2 = 481269174 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block205;
                                                break;
                                            }
                                            while (true) {
                                                v2 = -728395527;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block205;
                                                throw null;
                                            }
                                            while (true) {
                                                v2 = -584522130 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block205;
                                                break;
                                            }
lbl231:
                                            // 1 sources

                                            while (true) {
                                                v2 = -334559000 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block205;
                                                throw null;
                                            }
lbl235:
                                            // 1 sources

                                            throw new VerifyError(AmethystEspModule.stringPool9[139217756 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                            while (true) {
                                                v9 = 1159093322 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block212;
                                                break;
                                            }
                                            while (true) {
                                                v4 = 1918218400 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block207;
                                                break;
                                            }
lbl243:
                                            // 1 sources

                                            while (true) {
                                                v4 = 1793740296 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                throw null;
                                            }
                                            while (true) {
                                                v4 = -568062956 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                throw null;
                                            }
lbl251:
                                            // 2 sources

                                            while (true) {
                                                var23_22 = v10;
                                                v9 = -257645644 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block212;
                                                throw null;
                                            }
                                            while (true) {
                                                v4 = 1138031979 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block207;
                                                break;
                                            }
                                            while (true) {
                                                v4 = -556433451 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block207;
                                                throw null;
                                            }
                                            while (true) {
                                                var16_15 = var3_12;
                                                v3 = 141066287 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block206;
                                                throw null;
                                            }
lbl268:
                                            // 1 sources

                                            while (true) {
                                                v6 = 1239075450 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block209;
                                                throw null;
                                            }
                                            while (true) {
                                                v6 = 720599663 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block209;
                                                throw null;
                                            }
lbl276:
                                            // 1 sources

                                            while (true) {
                                                var23_22 = var1_1 ^ var23_22;
                                                v9 = 1768761619 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block212;
                                                throw null;
                                            }
                                            while (true) {
                                                v3 = -1023638562 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block206;
                                                throw null;
                                            }
                                            while (true) {
                                                var20_19 = var0;
                                                v7 = 1387569526 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block210;
                                                break;
                                            }
                                            while (true) {
                                                v8 = 971322932 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                break block211;
                                                break;
                                            }
lbl292:
                                            // 1 sources

                                            while (true) {
                                                v8 = 1579509245;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block211;
                                                throw null;
                                            }
                                            while (true) {
                                                var16_15 ^= ((Integer)AmethystEspModule.helper1()[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]).intValue();
                                                v3 = -1866169196 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block206;
                                                throw null;
                                            }
lbl301:
                                            // 2 sources

                                            while (true) {
                                                v2 = -973495915 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block205;
                                                throw null;
                                            }
                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl308:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl311:
                                            // 1 sources

                                            while (true) {
                                                var2_11 = var16_15;
                                                ++var3_12;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl301
                                                throw null;
                                            }
lbl316:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl319:
                                            // 1 sources

                                            while (true) {
                                                v10 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl251
                                                throw null;
                                            }
lbl323:
                                            // 1 sources

                                            while (true) {
                                                v11 = var21_20;
                                                v12 = var22_21;
                                                throw null;
                                            }
lbl327:
                                            // 1 sources

                                            while (true) {
                                                v13 = var11_10;
                                                if ((v13 ^ v13 ^ 1) != 0) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl332:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl335:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl338:
                                            // 1 sources

                                            throw null;
lbl340:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl343:
                                            // 1 sources

                                            while (true) {
                                                var6_14 = var22_21;
                                                var5_13 = var21_20;
                                                ** continue;
                                                break;
                                            }
lbl347:
                                            // 1 sources

                                            while (true) {
                                                AmethystEspModule.v2 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                throw null;
                                            }
lbl350:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl353:
                                            // 1 sources

                                            while (true) {
                                                var4_23 = var16_15;
                                                ((Object[])ModuleHelper009.helper2((int)(-206637374 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), null, null, (int)(2016799788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))[-417686809 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (466656284 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1017006778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = var4_23;
                                                return;
                                            }
lbl357:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl360:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl363:
                                            // 1 sources

                                            while (true) {
                                                v14 = var20_19;
                                                throw null;
                                            }
lbl366:
                                            // 1 sources

                                            while (true) {
                                                if ((var10_9 ^ var9_8 ^ 1428289048) == 0) ** GOTO lbl195
                                                ** continue;
                                                break;
                                            }
lbl369:
                                            // 1 sources

                                            while (true) {
                                                if (var23_22 != 0) ** break;
                                                ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl374:
                                            // 1 sources

                                            while (true) {
                                                var2_11 = var17_16;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl378:
                                            // 1 sources

                                            while (true) {
                                                if ((var12_5.length ^ (139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl382:
                                            // 1 sources

                                            while (true) {
                                                if (var18_17 >= var19_18) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl386:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl389:
                                            // 1 sources

                                            while (true) {
                                                var3_12 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                if ((var10_9 ^ var9_8 ^ (1399535984 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** break;
                                                ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl395:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl398:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl401:
                                            // 1 sources

                                            while (true) {
                                                if ((var8_7 ^ var7_6 ^ (1906993198 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl405:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl408:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl411:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl414:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl417:
                                            // 1 sources

                                            while (true) {
                                                var2_11 = var23_22;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl421:
                                            // 1 sources

                                            while (true) {
                                                v10 = 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                ** continue;
                                                break;
                                            }
lbl424:
                                            // 1 sources

                                            while (true) {
                                                if (var23_22 <= 0) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl428:
                                            // 1 sources

                                            while (true) {
                                                var2_11 = var23_22;
                                                if (var12_5 == var12_5) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl433:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl436:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl439:
                                            // 1 sources

                                            while (true) {
                                                if ((var12_5.length ^ (139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                                                ** continue;
                                                break;
                                            }
lbl442:
                                            // 1 sources

                                            while (true) {
                                                v15 = var14_4;
                                                if ((v15 ^ v15 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl447:
                                            // 1 sources

                                            while (true) {
                                                v16 = var23_22;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl451:
                                            // 1 sources

                                            while (true) {
                                                v17 = var11_10;
                                                if ((v17 & (v17 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                                                ** continue;
                                                break;
                                            }
lbl455:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl458:
                                            // 1 sources

                                            while (true) {
                                                v18 = var16_15;
                                                AmethystEspModule.v3 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                throw null;
                                            }
lbl462:
                                            // 1 sources

                                            while (true) {
                                                v19 = var16_15;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl466:
                                            // 1 sources

                                            while (true) {
                                                v20 = var18_17;
                                                v21 = var19_18;
                                                throw null;
                                            }
lbl470:
                                            // 1 sources

                                            while (true) {
                                                if ((var8_7 ^ var7_6 ^ (1906993198 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                                                ** continue;
                                                break;
                                            }
lbl473:
                                            // 1 sources

                                            while (true) {
                                                v22 = var18_17;
                                                v23 = var19_18;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl478:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl481:
                                            // 1 sources

                                            while (true) {
                                                AmethystEspModule.v4 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                throw null;
                                            }
lbl484:
                                            // 1 sources

                                            while (true) {
                                                var6_14 = var23_22;
                                                var5_13 = var0;
                                                v24 = var13_3;
                                                if (v24 - v24 == 0) ** continue;
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
                                        }
                                        switch (v1 * (2122495439 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1980075151 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                                            case 1: {
                                                ** continue;
                                            }
                                            case 0: 
                                            case 2: {
                                                ** continue;
                                            }
                                            case 3: {
                                                ** continue;
                                            }
                                        }
                                        throw null;
                                    }
                                    switch (v2 * (-320658913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-2147238939 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                                        case 3: {
                                            ** continue;
                                        }
                                        case 0: {
                                            ** continue;
                                        }
                                        case 8: {
                                            ** continue;
                                        }
                                        case 1: {
                                            ** continue;
                                        }
                                        case 2: {
                                            ** continue;
                                        }
                                        case 6: {
                                            ** continue;
                                        }
                                        case 9: {
                                            ** continue;
                                        }
                                        case 4: 
                                        case 7: {
                                            ** continue;
                                        }
                                        case 5: {
                                            ** continue;
                                        }
                                    }
                                    throw null;
                                }
                                switch (v3 * (629244827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (116919201 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                                    case 5: {
                                        ** continue;
                                    }
                                    case 4: 
                                    case 8: {
                                        ** continue;
                                    }
                                    case 3: {
                                        ** continue;
                                    }
                                    case 1: {
                                        ** continue;
                                    }
                                    case 9: {
                                        ** continue;
                                    }
                                    case 0: {
                                        ** continue;
                                    }
                                    case 2: {
                                        ** continue;
                                    }
                                    case 6: {
                                        ** continue;
                                    }
                                    case 7: {
                                        ** continue;
                                    }
                                }
                                throw null;
                            }
                            switch (v4 * (95388115 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (328599545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                                case 4: {
                                    ** continue;
                                }
                                case 11: {
                                    ** continue;
                                }
                                case 10: {
                                    ** continue;
                                }
                                case 12: {
                                    ** continue;
                                }
                                case 0: {
                                    ** continue;
                                }
                                case 5: {
                                    ** continue;
                                }
                                case 6: {
                                    ** continue;
                                }
                                case 8: {
                                    ** continue;
                                }
                                case 9: {
                                    ** continue;
                                }
                                case 1: {
                                    ** continue;
                                }
                                case 2: {
                                    ** continue;
                                }
                                case 15: {
                                    ** continue;
                                }
                                case 3: 
                                case 13: {
                                    ** continue;
                                }
                                case 7: {
                                    ** continue;
                                }
                                case 14: {
                                    ** continue;
                                }
                            }
                            throw null;
                        }
                        switch (v5 * (1831659513 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1473655584 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                            case 2: {
                                ** continue;
                            }
                            case 0: 
                            case 1: {
                                ** continue;
                            }
                        }
                        throw null;
                    }
                    switch (v6 * (741315813 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (928081689 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                        case 1: {
                            ** continue;
                        }
                        case 0: 
                        case 3: {
                            ** continue;
                        }
                        case 5: {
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
                switch (v7 * (426869961 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1861592732 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                    case 4: {
                        ** continue;
                    }
                    case 2: {
                        ** continue;
                    }
                    case 0: {
                        ** continue;
                    }
                    case 1: 
                    case 3: {
                        ** continue;
                    }
                }
                throw null;
            }
            switch (v8 * (-227104145 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (176889299 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                case 0: {
                    ** continue;
                }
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
            }
            throw null;
        }
        switch (v9 * (-137191835 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-250460018 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
            case 6: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 1: 
            case 2: {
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
            case 4: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Exception decompiling
     */
    public static /* synthetic */ void lambda$onBlockUpdate$0(AmethystEspModule var0, class_2338 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [3 : 2585->2607)] java.lang.Throwable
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
    static {
        stringPool51 = AmethystEspModule.initStringPool70();
        stringPool50 = AmethystEspModule.initStringPool69();
        stringPool49 = AmethystEspModule.initStringPool68();
        stringPool48 = AmethystEspModule.initStringPool67();
        stringPool47 = AmethystEspModule.initStringPool66();
        stringPool46 = AmethystEspModule.initStringPool65();
        stringPool45 = AmethystEspModule.initStringPool64();
        stringPool44 = AmethystEspModule.initStringPool63();
        stringPool43 = AmethystEspModule.initStringPool62();
        stringPool42 = AmethystEspModule.initStringPool61();
        stringPool41 = AmethystEspModule.initStringPool60();
        stringPool40 = AmethystEspModule.initStringPool59();
        stringPool39 = AmethystEspModule.initStringPool58();
        stringPool38 = AmethystEspModule.initStringPool57();
        stringPool37 = AmethystEspModule.initStringPool56();
        stringPool36 = AmethystEspModule.initStringPool55();
        stringPool35 = AmethystEspModule.initStringPool54();
        stringPool34 = AmethystEspModule.initStringPool53();
        stringPool33 = AmethystEspModule.initStringPool52();
        stringPool32 = AmethystEspModule.initStringPool51();
        stringPool31 = AmethystEspModule.initStringPool50();
        stringPool30 = AmethystEspModule.initStringPool49();
        stringPool29 = AmethystEspModule.initStringPool48();
        stringPool28 = AmethystEspModule.initStringPool47();
        stringPool27 = AmethystEspModule.initStringPool46();
        stringPool26 = AmethystEspModule.initStringPool45();
        stringPool25 = AmethystEspModule.initStringPool44();
        stringPool24 = AmethystEspModule.initStringPool43();
        stringPool23 = AmethystEspModule.initStringPool42();
        stringPool22 = AmethystEspModule.initStringPool41();
        stringPool21 = AmethystEspModule.initStringPool40();
        stringPool20 = AmethystEspModule.initStringPool39();
        stringPool19 = AmethystEspModule.initStringPool38();
        stringPool18 = AmethystEspModule.initStringPool37();
        stringPool17 = AmethystEspModule.initStringPool36();
        stringPool16 = AmethystEspModule.initStringPool35();
        stringPool15 = AmethystEspModule.initStringPool34();
        stringPool14 = AmethystEspModule.initStringPool33();
        stringPool13 = AmethystEspModule.initStringPool32();
        stringPool12 = AmethystEspModule.initStringPool31();
        stringPool11 = AmethystEspModule.initStringPool30();
        stringPool10 = AmethystEspModule.initStringPool29();
        stringPool9 = AmethystEspModule.initStringPool28();
        stringPool8 = AmethystEspModule.initStringPool27();
        stringPool7 = AmethystEspModule.initStringPool26();
        stringPool6 = AmethystEspModule.initStringPool25();
        stringPool5 = AmethystEspModule.initStringPool24();
        stringPool4 = AmethystEspModule.initStringPool23();
        stringPool3 = AmethystEspModule.initStringPool22();
        stringPool2 = AmethystEspModule.initStringPool21();
        stringPool1 = AmethystEspModule.initStringPool20();
        opaqueSeed34 = -3909331945237001807L;
        opaqueSeed33 = -1527299657;
        opaqueSeed32 = -1388081857;
        AmethystEspModule.helper14();
        threadState26 = new ThreadLocal<T>();
        state9 = 55.0;
        state6 = 0.05;
        state7 = 139217796 + opaqueSeed33 ^ opaqueSeed32;
        state14 = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        state23 = 139226208 + opaqueSeed33 ^ opaqueSeed32;
        state3 = 139217656 + opaqueSeed33 ^ opaqueSeed32;
        state4 = 139217788 + opaqueSeed33 ^ opaqueSeed32;
        state8 = 8;
        state24 = 139217770 + opaqueSeed33 ^ opaqueSeed32;
        state1 = -1379585726 + opaqueSeed33 ^ opaqueSeed32;
        state10 = 139217794 + opaqueSeed33 ^ opaqueSeed32;
        state27 = new Object[139217798 + opaqueSeed33 ^ opaqueSeed32];
        AmethystEspModule.state27[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        AmethystEspModule.state27[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        state28 = 1070076191 - (TeleportMarkerRenderer.state10 ^ (-1379585783 + opaqueSeed33 ^ opaqueSeed32)) - (139217799 + opaqueSeed33 ^ opaqueSeed32) ^ TeleportMarkerRenderer.state10 * (416185841 + opaqueSeed33 ^ opaqueSeed32);
        state17 = new Color(139217876 + opaqueSeed33 ^ opaqueSeed32, 100, 139217929 + opaqueSeed33 ^ opaqueSeed32, 139217929 + opaqueSeed33 ^ opaqueSeed32);
        state15 = new Color(139217876 + opaqueSeed33 ^ opaqueSeed32, 139217828 + opaqueSeed33 ^ opaqueSeed32, 139217929 + opaqueSeed33 ^ opaqueSeed32, 139217929 + opaqueSeed33 ^ opaqueSeed32);
        int[][] nArrayArray = new int[139217794 + opaqueSeed33 ^ opaqueSeed32][];
        int[] nArray = new int[139217797 + opaqueSeed33 ^ opaqueSeed32];
        nArray[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217799 + opaqueSeed33 ^ opaqueSeed32;
        nArray[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArray[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArrayArray[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = nArray;
        int[] nArray2 = new int[139217797 + opaqueSeed33 ^ opaqueSeed32];
        nArray2[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = -1379585783 + opaqueSeed33 ^ opaqueSeed32;
        nArray2[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArray2[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 0;
        nArrayArray[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = nArray2;
        int[] nArray3 = new int[139217797 + opaqueSeed33 ^ opaqueSeed32];
        nArray3[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArray3[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217799 + opaqueSeed33 ^ opaqueSeed32;
        nArray3[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[139217797 + opaqueSeed33 ^ opaqueSeed32];
        nArray4[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArray4[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = -1379585783 + opaqueSeed33 ^ opaqueSeed32;
        nArray4[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArrayArray[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = nArray4;
        int[] nArray5 = new int[139217797 + opaqueSeed33 ^ opaqueSeed32];
        nArray5[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArray5[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArray5[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217799 + opaqueSeed33 ^ opaqueSeed32;
        nArrayArray[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = nArray5;
        int[] nArray6 = new int[139217797 + opaqueSeed33 ^ opaqueSeed32];
        nArray6[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 0;
        nArray6[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = 139217800 + opaqueSeed33 ^ opaqueSeed32;
        nArray6[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = -1379585783 + opaqueSeed33 ^ opaqueSeed32;
        nArrayArray[139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = nArray6;
        state16 = nArrayArray;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ void lambda$new$0(Object[] var0) {
        block98: {
            block121: {
                block115: {
                    block83: {
                        block81: {
                            block108: {
                                block106: {
                                    block117: {
                                        block93: {
                                            block104: {
                                                block101: {
                                                    block99: {
                                                        block120: {
                                                            block109: {
                                                                block105: {
                                                                    block82: {
                                                                        block116: {
                                                                            block119: {
                                                                                block111: {
                                                                                    block118: {
                                                                                        block85: {
                                                                                            block114: {
                                                                                                block110: {
                                                                                                    block89: {
                                                                                                        block112: {
                                                                                                            block88: {
                                                                                                                block113: {
                                                                                                                    block100: {
                                                                                                                        block95: {
                                                                                                                            block97: {
                                                                                                                                block102: {
                                                                                                                                    block94: {
                                                                                                                                        block91: {
                                                                                                                                            block92: {
                                                                                                                                                block90: {
                                                                                                                                                    block96: {
                                                                                                                                                        block107: {
                                                                                                                                                            block87: {
                                                                                                                                                                block86: {
                                                                                                                                                                    block103: {
                                                                                                                                                                        block84: {
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                                                                                                                                                            }
                                                                                                                                                                            var16_1 = (int)System.nanoTime();
                                                                                                                                                                            var15_2 = var0 /* !! */ ;
                                                                                                                                                                            var14_3 = new int[139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                                                                                                                                                                            var9_4 = System.identityHashCode(var14_3);
                                                                                                                                                                            var10_5 = var9_4 ^ (-2138270514 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                            var11_6 = System.identityHashCode(var14_3) ^ (-1375308874 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                            var12_7 = var11_6 + (1905995364 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            var13_8 = System.identityHashCode(var14_3) + (1012716137 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                            var6_9 = var0 /* !! */ ;
                                                                                                                                                                            var0 /* !! */  = (Runnable)var6_9[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                                                                                                                                                                            throw null;
lbl18:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                }
                                                                                                                                                                                if ((var14_3.length ^ (139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block81;
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                }
                                                                                                                                                                                throw new VerifyError(AmethystEspModule.stringPool15[139217755 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                                                                                                                                            }
lbl29:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                var3_11 ^= var3_11 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block82;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl33:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                var3_11 ^= var3_11 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block83;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl37:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                var3_11 = var3_11 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(13136572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)((1821292723 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (139217739 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217817 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + (-1379585775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217755 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ -1127844140);
                                                                                                                                                                                if ((var12_7 - var11_6 - (1905995364 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) break block84;
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                AmethystEspModule.v5 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl46:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                var2_10[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139227615 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                                if ((System.identityHashCode(var15_2) ^ System.identityHashCode(var15_2)) != 0) {
                                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                        throw null;
                                                                                                                                                                                    }
                                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                        throw null;
                                                                                                                                                                                    }
                                                                                                                                                                                    throw new VerifyError(AmethystEspModule.stringPool16[139217775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                                                                                                                                                }
                                                                                                                                                                                break block85;
                                                                                                                                                                                break;
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        var3_11 ^= var3_11 >>> (-(-1847050488 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (409766919 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-859373269 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ -1729488737);
                                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block103;
                                                                                                                                                                        throw null;
lbl59:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while (true) {
                                                                                                                                                                            v0 = -1452239925 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                                                                                            var3_11 = var3_11 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(13136572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)((v0 >>> (139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v0 << (139217773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (414060108 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                            v1 = 1863522945 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block86;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
lbl65:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while (true) {
                                                                                                                                                                            v2 = (722192982 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1632230887 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1610123039 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block87;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        while (true) {
                                                                                                                                                                            var3_11 = var3_11 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(13136572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            var3_11 ^= var3_11 >>> (-((45429242 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (139217743 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (-1285797278 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block88;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
lbl76:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        break block104;
lbl79:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while (true) {
                                                                                                                                                                            var2_10[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139216182 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (var7_12 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | var8_13) - ~var7_12);
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block89;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
lbl83:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while ((var10_5 ^ var9_4 ^ (-2138270514 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            AmethystEspModule.v6 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        break block105;
                                                                                                                                                                    }
                                                                                                                                                                    v3 = (-961135869 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (139217851 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                        while (true) {
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block90;
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    break block106;
                                                                                                                                                                }
                                                                                                                                                                var3_11 ^= var3_11 >>> ((v1 << (139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v1 >>> 17) * (139217861 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-758517227 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                break block107;
                                                                                                                                                                while (true) {
                                                                                                                                                                    v4 = -(353590725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + (139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                    var3_11 = var3_11 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)150747468 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)((v4 >>> (139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v4 << (139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (-422516729 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                    break block91;
                                                                                                                                                                    break;
                                                                                                                                                                }
lbl107:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var3_11 ^= var3_11 >>> 31;
                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block92;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl111:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var3_11 = var3_11 * -3372029247567499371L + ((long)(13136572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                    v5 = (974020386 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1379585733 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block93;
                                                                                                                                                                    throw null;
                                                                                                                                                                }
lbl116:
                                                                                                                                                                // 1 sources

                                                                                                                                                                while (true) {
                                                                                                                                                                    var2_10[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(19457 ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    break block94;
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block108;
                                                                                                                                                            throw null;
lbl124:
                                                                                                                                                            // 1 sources

                                                                                                                                                            while (true) {
                                                                                                                                                                var2_10[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(-1193428042 * (968351525 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 1857283155 - (-1379585759 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1854523579 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block95;
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            while (true) {
                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block96;
                                                                                                                                                                throw null;
                                                                                                                                                            }
lbl131:
                                                                                                                                                            // 1 sources

                                                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            break block109;
                                                                                                                                                        }
                                                                                                                                                        v6 = var13_8;
                                                                                                                                                        if ((v6 ^ v6 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block110;
                                                                                                                                                    }
                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block111;
                                                                                                                                                    throw null;
lbl144:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while (true) {
                                                                                                                                                        break block97;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    while (true) {
                                                                                                                                                        v7 = ((var16_1 ^ (93846005 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0 ? -865787468 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 : -196222646 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                                                                        break block98;
                                                                                                                                                        break;
                                                                                                                                                    }
lbl149:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    break block112;
lbl152:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while (true) {
                                                                                                                                                        var3_11 ^= var3_11 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block99;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl159:
                                                                                                                                                // 1 sources

                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl149
                                                                                                                                            throw null;
lbl163:
                                                                                                                                            // 1 sources

                                                                                                                                            while (true) {
                                                                                                                                                var3_11 = (long)(1038642069 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.helper8()) & (-4546582176416914697L ^ AmethystEspModule.opaqueSeed34 ^ (-4546582175898411768L ^ AmethystEspModule.opaqueSeed34)) ^ (6307356113084200356L ^ AmethystEspModule.opaqueSeed34);
                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        var3_11 ^= var3_11 >>> (-(-(1758887218 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (1758887231 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        break block113;
                                                                                                                                    }
                                                                                                                                    var3_11 = var3_11 * (-1046138660317844588L ^ (-1589708668788634192L ^ AmethystEspModule.opaqueSeed34)) + ((long)(-941848724 * (139217803 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1910871528 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (-5771611697636444620L ^ AmethystEspModule.opaqueSeed34 ^ (-5771611697800541749L ^ AmethystEspModule.opaqueSeed34))) + (long)(139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                    v8 = var13_8;
                                                                                                                                    ** while ((v8 ^ v8 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0)
lbl176:
                                                                                                                                    // 1 sources

                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                v7 = -2141617729 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                break block98;
                                                                                                                            }
                                                                                                                            var2_10[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139191633 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                            var3_11 = var3_11 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(13136572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                            v9 = var13_8;
                                                                                                                            ** while (v9 - v9 == 0)
lbl189:
                                                                                                                            // 1 sources

                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            throw null;
lbl192:
                                                                                                                            // 1 sources

                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ** GOTO lbl76
lbl195:
                                                                                                                            // 1 sources

                                                                                                                            while (true) {
                                                                                                                                var2_10[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139223923 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var3_11 & ((978415328 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1379585767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + -27 ^ (978390439 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                break block100;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        var3_11 = var3_11 * (6604329132465332111L ^ (4840292455478802859L ^ AmethystEspModule.opaqueSeed34)) + ((long)(13136572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (2926912921230497594L ^ (-2224434595745373836L ^ AmethystEspModule.opaqueSeed34))) + (long)(139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                        ** while (true)
                                                                                                                    }
                                                                                                                    var3_11 = var3_11 * (1768619485524993572L ^ AmethystEspModule.opaqueSeed34) + ((long)(13136572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34)) + (long)(139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                    var3_11 ^= var3_11 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block114;
                                                                                                                    throw null;
lbl208:
                                                                                                                    // 1 sources

                                                                                                                    while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    break block115;
                                                                                                                }
                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl131
                                                                                                                throw null;
                                                                                                            }
                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                            break block116;
                                                                                                        }
                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                            throw null;
                                                                                                        }
                                                                                                        break block117;
                                                                                                    }
                                                                                                    var3_11 = var3_11 * (5192108207814411457L ^ AmethystEspModule.opaqueSeed34 ^ (-7405545458993861804L ^ AmethystEspModule.opaqueSeed34)) + ((long)((-1126464217 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1379585741 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + (-1379585757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (139217839 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ 999459468) & (-7818691105394630645L ^ AmethystEspModule.opaqueSeed34 ^ (-7818691104537206796L ^ AmethystEspModule.opaqueSeed34))) + (long)(139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                        throw null;
lbl226:
                                                                                                        // 1 sources

                                                                                                        while (true) {
                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                            throw null;
                                                                                                        }
lbl229:
                                                                                                        // 1 sources

                                                                                                        while (true) {
                                                                                                            var2_10[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)((v2 << (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v2 >>> 31) ^ (1250939022 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                            v10((Runnable)var0 /* !! */ , new String(var2_10));
                                                                                                            var1_14 = v10;
                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                            break block101;
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    break block118;
                                                                                                }
                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                    throw null;
lbl240:
                                                                                                    // 1 sources

                                                                                                    while (true) {
                                                                                                        var8_13 = 139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                        var7_12 = (int)var3_11;
                                                                                                        ** continue;
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                break block119;
                                                                                            }
                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl208
                                                                                            throw null;
                                                                                        }
                                                                                        var3_11 = var3_11 * (-3771418215665318686L ^ AmethystEspModule.opaqueSeed34 ^ (1917722407642475383L ^ AmethystEspModule.opaqueSeed34)) + ((long)(-(-365487619 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-488955582 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (5842915902019501926L ^ (-7446290490142865112L ^ AmethystEspModule.opaqueSeed34))) + (long)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl251:
                                                                                        // 1 sources

                                                                                        throw null;
lbl252:
                                                                                        // 1 sources

                                                                                        while (true) {
                                                                                            var2_10[139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139219277 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (var7_12 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | var8_13) - (var7_12 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)));
                                                                                            if ((var10_5 ^ var9_4 ^ -2000659526) == 0) ** continue;
                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                throw null;
                                                                                            }
                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                throw null;
                                                                                            }
                                                                                            throw new VerifyError(AmethystEspModule.stringPool17[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                                                        }
                                                                                    }
                                                                                    var3_11 ^= var3_11 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl263:
                                                                                    // 1 sources

                                                                                    throw null;
                                                                                }
                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                    throw null;
                                                                                }
                                                                                break block120;
                                                                            }
                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl83
                                                                            throw null;
                                                                        }
                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                            throw null;
                                                                        }
                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                            throw null;
                                                                        }
                                                                        ** while ((var14_3.length ^ (139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0)
lbl277:
                                                                        // 1 sources

                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                            throw null;
                                                                        }
                                                                        AmethystEspModule.v7 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                        throw null;
                                                                    }
                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl283:
                                                                    // 1 sources

                                                                    throw null;
                                                                }
                                                                var2_10[6] = (char)(139193646 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl287:
                                                                // 1 sources

                                                                throw null;
                                                            }
                                                            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl290:
                                                            // 1 sources

                                                            throw null;
                                                        }
                                                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl293:
                                                        // 1 sources

                                                        throw null;
                                                    }
                                                    v11 = var13_8;
                                                    ** while ((v11 ^ v11 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0)
lbl297:
                                                    // 1 sources

                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    AmethystEspModule.v8 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                    throw null;
                                                }
                                                var1_14.setDaemon((boolean)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                break block121;
                                            }
                                            var2_10[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(22702 ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                            ** while (true)
                                        }
                                        var3_11 ^= var3_11 >>> ((v5 << (139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v5 >>> (139217773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) * (-1379585771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1002368915 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl310:
                                        // 1 sources

                                        throw null;
                                    }
                                    var2_10[139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139226662 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (int)var3_11 & (139211017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                    v12 = var13_8;
                                    ** while ((v12 ^ v12 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0)
lbl315:
                                    // 1 sources

                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    throw null;
                                }
                                var8_13 = (v3 << (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v3 >>> 31) ^ (2074562298 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                var7_12 = (int)var3_11;
                                ** while (true)
                            }
                            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl326:
                            // 1 sources

                            throw null;
                        }
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl192
                        throw null;
                    }
                    ** while ((var14_3.length ^ (139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0)
lbl332:
                    // 1 sources

                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    throw new VerifyError(AmethystEspModule.stringPool18[139217768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                }
                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl337:
                // 1 sources

                throw null;
lbl338:
                // 1 sources

                while (true) {
                    var5_15 = var1_14;
                    ((Object[])ModuleHelper009.helper2((int)1763649881, null, null, (int)(-1141455457 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))[-2089994531 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1644872472 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (584337789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = var5_15;
                    return;
                }
                while (true) {
                    v7 = -537260493;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    break block98;
                    break;
                }
            }
            var1_14.setPriority(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl350:
            // 1 sources

            throw null;
lbl351:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl354:
            // 1 sources

            while (true) {
                var2_10 = new char[139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl358:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch (v7 * 626725981 ^ (1516267522 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
            case 1: {
                ** continue;
            }
            case 0: 
            case 2: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ Set helper4(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        return amethystEspModule.state21;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void a() {
        block94: {
            block93: {
                if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                }
                var7_1 = (int)System.nanoTime();
                var6_2 = new int[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                var1_3 = System.identityHashCode(var6_2);
                var2_4 = var1_3 + (-417602670 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                var3_5 = System.identityHashCode(var6_2) ^ (1018550935 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                var4_6 = var3_5 + (-1807545378 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                }
                var5_7 = System.identityHashCode(var6_2) + (-1742550973 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((var2_4 - var1_3 - (-417602670 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) break block93;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                }
                v0 = 985253761 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                ** GOTO lbl233
            }
            if (((var7_1 ^ -444773604) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block94;
            v0 = -1799586165;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl233
        }
        v0 = 825183712 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
        throw null;
        while (true) {
            v0 = 181936080 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
            throw null;
        }
        while (true) {
            block95: {
                if (((var7_1 ^ -468983994) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block95;
                v0 = -336155543 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl233
            }
            v0 = -1209196398 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
            throw null;
        }
        while (true) {
            var8_8 = this;
            v1 = 50155063 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl182
            throw null;
        }
        while (true) {
            v0 = -1986213185 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
            throw null;
            while (true) {
                v0 = 423305998 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                throw null;
            }
            while (true) {
                v0 = -1467335340 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                throw null;
                while (true) {
                    v0 = 1993257593 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                }
                break;
            }
            while (true) {
                v0 = -1113114602 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                throw null;
            }
            while (true) {
                block96: {
                    var8_8 = this;
                    if (((var7_1 ^ (1629346794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block96;
                    v1 = -970623214 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    ** GOTO lbl182
                }
                v1 = 1590335444 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl182
                throw null;
                while (true) {
                    v0 = -1619018701 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                    while (true) {
                        var8_8 = this;
                        v1 = -829925296 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl182
                        throw null;
                        while (true) {
                            v1 = -1762673514 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            ** GOTO lbl182
                            while (true) {
                                block97: {
                                    var9_9 = AmethystEspModule.helper5(var8_8).get();
                                    if (((var7_1 ^ -2084045021) & 1) == 0) break block97;
                                    v2 = 1907056181 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    ** GOTO lbl-1000
                                }
                                v2 = 1210122294 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl-1000
                                throw null;
                            }
                            break;
                        }
                        while (true) {
                            v0 = 1467204357 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                            throw null;
                        }
                        break;
                    }
                    break;
                }
                while (true) {
                    v0 = 583812770 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                }
                break;
            }
            while (true) {
                v1 = -230947149 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl182
                throw null;
                while (true) {
                    var9_9 = AmethystEspModule.helper12(var8_8).isEmpty();
                    v2 = 2119646595 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl-1000
                    throw null;
                }
                while (true) {
                    v0 = 1858353368 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                }
                break;
            }
            break;
        }
        {
            v0 = -803422987 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
            throw null;
            while (true) {
                v0 = 2081632542 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                throw null;
            }
            while (true) {
                v0 = 46507183 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                throw null;
            }
            while (true) {
                v1 = -354867339 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                ** GOTO lbl182
                while (true) {
                    v2 = -223762529;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl-1000
                    throw null;
                }
                while (true) {
                    v2 = -779331504 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl-1000
                    throw null;
                }
lbl150:
                // 3 sources

                while (true) {
                    v0 = 1208532935 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                }
                while (true) {
                    v0 = 1340162916 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                }
                while (true) {
                    v0 = 1090405926 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                    while (true) {
                        v0 = 1582904730 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        ** GOTO lbl233
                        while (true) {
                            v0 = 1176560064;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                            throw null;
                        }
                        break;
                    }
                    break;
                }
                while (true) {
                    v0 = 710330947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                }
                while (true) {
                    v0 = -467785652 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                    throw null;
                }
                break;
            }
            {
                block98: {
                    v0 = 296788973 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block98;
                    throw null;
                    while (true) {
                        v1 = 1511451121 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
lbl182:
                        // 8 sources

                        switch (v1 * (219922409 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1680915137 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                            case 4: {
                                if (var4_6 - var3_5 - (-1807545378 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) == 0) ** continue;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 7: {
                                v3 = var8_8;
                                AmethystEspModule.v9 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                throw null;
                            }
                            case 0: {
                                var9_9 = var8_8.isActive();
                                v2 = -2526334 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                ** break;
                            }
                            case 1: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 3: 
                            case 5: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 6: {
                                v4 = var8_8;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool19[139217778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                throw null;
                            }
                            case 2: {
                                v5 = var8_8;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool22[139217773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                throw null;
                            }
                            default: {
                                throw null;
                            }
                        }
                        break;
                    }
                    break block98;
lbl-1000:
                    // 6 sources

                    {
                        switch (v2 * (576908675 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ 1307173915) {
                            case 0: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 1: 
                            case 4: {
                                if (var9_9) ** GOTO lbl150
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 5: {
                                if (!var9_9) ** GOTO lbl150
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 2: {
                                if (var9_9) ** continue;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 3: {
                                v6 = var9_9;
                                AmethystEspModule.v10 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                throw null;
                            }
                        }
                        throw null;
                    }
                }
                block80: while (true) {
                    switch (v0 * (602756585 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1612514893 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                        case 23: {
                            v7 = var5_7;
                            if ((v7 | v7 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) != 0) ** break;
                            ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 7: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 18: {
                            AmethystEspModule.v11 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            throw null;
                        }
                        case 25: {
                            AmethystEspModule.helper17(this).submit((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$enqueueFullScan$0(), ()V)((AmethystEspModule)this));
                            if ((var4_6 - var3_5 - (-1807545378 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 11: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 9: {
                            if (AmethystEspModule.helper5(this).compareAndSet((boolean)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), (boolean)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 1: {
                            v0 = -949258671;
                            continue block80;
                        }
                        case 4: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 3: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 12: {
                            if (((var7_1 ^ (1117087792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                            v0 = -594303189 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            continue block80;
                        }
                        case 17: {
                            v0 = 1676391739 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            continue block80;
                        }
                        case 30: {
                            if (var2_4 - var1_3 - (-417602670 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) == 0) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 22: 
                        case 29: {
                            throw null;
                        }
                        case 14: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 21: {
                            return;
                        }
                        case 2: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool20[35]);
                            throw null;
                        }
                        case 6: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 16: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 26: {
                            if ((var5_7 | 1450326438 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (var5_7 & 1445656162) - (var5_7 + (1450326438 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                            v0 = -1302158991 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block80;
                            throw null;
                        }
                        case 28: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool21[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                            throw null;
                        }
                        case 20: 
                        case 31: {
                            v8 = var5_7;
                            if ((v8 - v8 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 19: {
                            return;
                        }
                        case 27: {
                            throw null;
                        }
                        case 15: {
                            if (var2_4 - var1_3 - (-417602670 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) == 0) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 0: 
                        case 13: {
                            v9 = var5_7;
                            if ((v9 ^ v9 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) continue block78;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 10: {
                            return;
                        }
                        case 5: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block65;
                            throw null;
                        }
                        case 8: {
                            v0 = -1955189156 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block80;
                            throw null;
                        }
                        case 24: {
                            v0 = -209639542 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) ** break;
                            continue block80;
                            throw null;
                        }
                    }
                    break;
                }
            }
        }
        throw null;
    }

    public static /* synthetic */ AtomicBoolean helper5(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        return amethystEspModule.state20;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void h(Object[] var1_1) {
        block127: {
            block126: {
                block124: {
                    block125: {
                        if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                        }
                        var22_2 = (int)System.nanoTime();
                        var21_3 = var1_1;
                        var20_4 = new int[5];
                        var15_5 = System.identityHashCode(var20_4);
                        var16_6 = var15_5 ^ (1989711423 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        var17_7 = System.identityHashCode(var20_4) ^ (2054428304 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        var18_8 = var17_7 + (1873232456 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        var19_9 = System.identityHashCode(var20_4) + (-505317993 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        var12_10 = var1_1;
                        var1_1 = var12_10[0];
                        var2_11 = (class_2818)var12_10[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        v0 = 458480373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block124;
                        throw null;
                        while (true) {
                            if (((var22_2 ^ (-1259414775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                v0 = 1646231571 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                break block124;
                            }
                            v0 = 1739717690 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block124;
                            throw null;
                        }
                        while (true) {
                            block128: {
                                v1 = var19_9;
                                if ((v1 - v1 ^ 1) == 0) {
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    AmethystEspModule.v12 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    throw null;
                                }
                                if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                                }
                                v2 = var10_19.method_27852(class_2246.field_27160);
                                if (var21_3 != var21_3) {
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    v3 = 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                } else {
                                    v3 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                }
                                if (v3 != 0) {
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw null;
                                    throw null;
                                }
                                if (!v2) break block128;
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                if ((var18_8 - var17_7 - (1873232456 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool24[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                    throw null;
                                }
                                ** GOTO lbl85
                            }
                            ++var8_17;
                            break block125;
                            break;
                        }
                        while (true) {
                            if (((var22_2 ^ (-2055670606 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                v4 = 1378428994 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                break block126;
                            }
                            v4 = -280241059 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block126;
                            throw null;
                        }
                        while (true) {
                            block129: {
                                if (((var19_9 | -884922133 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (var19_9 & (-884922133 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (var19_9 + (-884922133 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw null;
                                    throw null;
                                }
                                if (!var10_19.method_27852(class_2246.field_27159)) break block129;
lbl85:
                                // 2 sources

                                var11_24 = var9_18;
                                ((Object[])ModuleHelper009.helper2((int)(846396164 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), null, null, (int)(-2093430218 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))[-1113947395 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1046171037 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (72514525 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = var11_24;
                                return;
                            }
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                    }
                    while (true) {
                        if (((var22_2 ^ (-69885990 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                            v5 = -705833192 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                        } else {
                            v5 = 1306397412 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        }
                        ** GOTO lbl220
                        while (true) {
                            var24_23 = var5_14;
                            var23_22 = var8_17;
                            v6 = 560786138 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl156
                            throw null;
                        }
                        break;
                    }
lbl110:
                    // 2 sources

                    while (true) {
                        v4 = -1658157060;
                        break block126;
                        while (true) {
                            v4 = 1142628355;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block126;
                            throw null;
                            while (true) {
                                v4 = 367495928 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block126;
                                throw null;
                                while (true) {
                                    v4 = 831355303 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    break block126;
                                    break;
                                }
                                while (true) {
                                    v4 = 22314189;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block126;
                                    throw null;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    }
                    while (true) {
                        block130: {
                            if (((var22_2 ^ (1207707514 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block130;
                            v7 = 251881911 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            ** GOTO lbl249
                        }
                        v7 = -2000958408 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl249
                        throw null;
                    }
                    while (true) {
                        v0 = 859397838 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block124;
                        throw null;
                    }
                    while (true) {
                        v5 = -1343624149 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl220
                        throw null;
                    }
                    while (true) {
                        block131: {
                            if (((var22_2 ^ (-1886446128 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block131;
                            v6 = 1331504232 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            ** GOTO lbl156
                        }
                        v6 = -1436218975 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if (true) ** GOTO lbl156
                        block62: while (true) {
                            var24_23 = (var13_20 ^ var14_21) + (139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (var13_20 & var14_21);
                            v6 = -1267355629 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
lbl156:
                            // 4 sources

                            switch (v6 * (-850816623 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-643807963 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                                case 0: {
                                    if (var23_22 >= var24_23) ** continue;
                                    v5 = 1775638666 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    ** GOTO lbl220
                                }
                                case 1: {
                                    v8 = var23_22;
                                    v9 = var24_23;
                                    throw new VerifyError(AmethystEspModule.stringPool23[2]);
                                }
                                case 2: 
                                case 3: {
                                    v10 = -59163919 * -63;
                                    var14_21 = (v10 << 1 | v10 >>> (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (139217851 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1814048369 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                    var13_20 = var24_23;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block62;
                                    throw null;
                                }
                                default: {
                                    throw null;
                                }
                            }
                            break;
                        }
                        break;
                    }
                    while (true) {
                        v5 = -337511983 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl220
                        throw null;
                    }
                    while (true) {
                        v5 = -980753813;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl220
                        throw null;
                    }
                    while (true) {
                        v0 = -691220471;
                        break block124;
                        break;
                    }
lbl186:
                    // 2 sources

                    while (true) {
                        v11 = 266196667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        var14_21 = (v11 >>> (139217781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v11 << (139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) * (-323420085 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (175366275 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        var13_20 = var4_13;
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        if (var7_16 < var13_20 - (var14_21 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            v12 = -1797624749 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            break block127;
                        }
                        v12 = -855379058 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block127;
                        throw null;
                    }
                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                    while (true) {
                        v12 = -1096798776 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block127;
                        throw null;
                    }
                    while (true) {
                        v12 = 2079093616 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block127;
                        throw null;
                        while (true) {
                            v12 = -1424408838 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block127;
                            throw null;
                        }
                        break;
                    }
                    {
                        v5 = 300279102 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
lbl220:
                        // 7 sources

                        switch (v5 * (2141400611 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-2003095338 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                            case 0: {
                                var9_18 = new class_2338(var7_16, var6_15, var8_17);
                                var10_19 = var1_1.method_8320(var9_18);
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 5: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block71;
                                throw null;
                            }
                            case 2: 
                            case 6: {
                                if (var18_8 - var17_7 - (1873232456 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) == 0) ** continue;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 4: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 1: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 3: {
                                ++var7_16;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl186
                                throw null;
                            }
                        }
                    }
                    throw null;
                    while (true) {
                        v4 = -843357098 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        break block126;
                        break;
                    }
lbl247:
                    // 1 sources

                    while (true) {
                        v7 = 1514828115;
lbl249:
                        // 3 sources

                        switch (v7 * (379508231 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (2047231031 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                            case 0: 
                            case 1: {
                                var5_14 = var3_12.method_8328();
                                var6_15 = ~(-216208091 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1379585787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (-216208158 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl110
                                throw null;
                            }
                            case 2: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool25[139217771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                throw null;
                            }
                        }
                        throw null;
                    }
                    while (true) {
                        v0 = 196013892;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block124;
                        throw null;
                        while (true) {
                            v0 = -550015952;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block124;
                            throw null;
                        }
                        break;
                    }
                    while (true) {
                        v12 = 1937290175 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block127;
                        throw null;
                    }
                    while (true) {
                        v12 = 1128459829 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                            while (true) {
                                v12 = 458173572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                } else {
                                    ** GOTO lbl-1000
                                }
                                break;
                            }
                        }
                        break block127;
lbl-1000:
                        // 2 sources

                        {
                            break block127;
                        }
                        break;
                    }
                }
                block79: while (true) {
                    switch (v0 * (-1583230597 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1899909528 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                        case 3: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 4: {
                            if ((var16_6 ^ var15_5 ^ (1989711423 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 8: {
                            AmethystEspModule.v13 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            throw null;
                        }
                        case 1: 
                        case 6: {
                            throw null;
                        }
                        case 2: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 5: {
                            var3_12 = var2_11.method_12004();
                            var4_13 = var3_12.method_8326();
                            if (var18_8 - var17_7 - (1873232456 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) == 0) ** continue;
                            ** continue;
                        }
                        case 7: {
                            if ((var16_6 ^ var15_5 ^ (1989711423 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                            v0 = 1222328713 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            continue block79;
                        }
                        case 0: {
                            v0 = -261177936 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) ** break;
                            continue block79;
                            throw null;
                        }
                    }
                    break;
                }
                throw null;
            }
            block80: while (true) {
                switch (v4 * (-1913135115 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1952687831 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                    case 0: 
                    case 3: {
                        var11_25 = null;
                        ((Object[])ModuleHelper009.helper2((int)(1651564466 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), null, null, (int)(-1017080484 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))[611272996 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1644016986 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-2115679739 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = var11_25;
                        return;
                    }
                    case 6: {
                        AmethystEspModule.v14 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        throw null;
                    }
                    case 1: {
                        if ((var19_9 ^ (-2126678208 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + ((var19_9 & (-2126678208 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) << (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (var19_9 + (-2126678208 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 2: {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 4: {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 5: {
                        if (var6_15 > ((-139894634 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (139217827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-139894465 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 7: {
                        var7_16 = var4_13;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 8: {
                        v4 = 1859588849 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block80;
                        throw null;
                    }
                }
                break;
            }
            throw null;
        }
        block81: while (true) {
            switch (v12 * (856393109 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-485200320 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                case 1: {
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                    throw null;
                }
                case 4: {
                    throw null;
                }
                case 2: {
                    if (((var22_2 ^ (-282472738 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                    v12 = -458916151 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    continue block81;
                }
                case 0: {
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                    throw null;
                }
                case 5: 
                case 8: {
                    var8_17 = var5_14;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                    throw null;
                }
                case 6: {
                    ++var6_15;
                    if (((var19_9 ^ (1864491886 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + ((var19_9 & (1864491886 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) << (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (var19_9 + (1864491886 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** break;
                    ** continue;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                    throw null;
                }
                case 7: {
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                    throw null;
                }
                case 3: {
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                    throw null;
                }
            }
            break;
        }
        throw null;
    }

    public static /* synthetic */ int[][] helper6() {
        if ((opaqueSeed32 | 1) == 0) {
        }
        return state16;
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void onRender3d(Render3DEvent var1_1) {
        block67: {
            block69: {
                block88: {
                    block87: {
                        block93: {
                            block92: {
                                block96: {
                                    block64: {
                                        block102: {
                                            block84: {
                                                block105: {
                                                    block91: {
                                                        block106: {
                                                            block73: {
                                                                block79: {
                                                                    block72: {
                                                                        block70: {
                                                                            block99: {
                                                                                block81: {
                                                                                    block82: {
                                                                                        block104: {
                                                                                            block103: {
                                                                                                block63: {
                                                                                                    block86: {
                                                                                                        block100: {
                                                                                                            block101: {
                                                                                                                block78: {
                                                                                                                    block80: {
                                                                                                                        block98: {
                                                                                                                            block77: {
                                                                                                                                block74: {
                                                                                                                                    block97: {
                                                                                                                                        block94: {
                                                                                                                                            block76: {
                                                                                                                                                block65: {
                                                                                                                                                    block95: {
                                                                                                                                                        block85: {
                                                                                                                                                            block83: {
                                                                                                                                                                block75: {
                                                                                                                                                                    block68: {
                                                                                                                                                                        block66: {
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                                                                                                                                                                            }
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block83;
                                                                                                                                                                            throw null;
lbl6:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) == 0) break block63;
                                                                                                                                                                                break block63;
                                                                                                                                                                                break;
                                                                                                                                                                            }
                                                                                                                                                                            while (true) {
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                                                                                                                                                                                }
                                                                                                                                                                                var12_16 = var8_8.method_8328();
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block64;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            while (true) {
                                                                                                                                                                                var17_19 = var9_9.size();
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block65;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl22:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            return;
lbl24:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                if (this.mc.field_1687 == null) break block66;
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block67;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            while (true) {
                                                                                                                                                                                var1_1.renderer.line(var3_3.field_1352, var3_3.field_1351, var3_3.field_1350, var11_14, var13_17, var15_18, var5_5);
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block68;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl32:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                }
                                                                                                                                                                                var11_14 = 0.0;
                                                                                                                                                                                var13_17 = 0.0;
                                                                                                                                                                                var15_18 = 0.0;
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block69;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl41:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block84;
lbl44:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block85;
lbl47:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (this.state5.isEmpty()) {
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                break block66;
                                                                                                                                                                            }
                                                                                                                                                                            break block86;
lbl52:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block87;
lbl55:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (var10_10++ >= (139217656 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                                                                                                                                                                                break block70;
                                                                                                                                                                            }
                                                                                                                                                                            break block88;
lbl58:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while (true) {
                                                                                                                                                                                block71: {
                                                                                                                                                                                    block90: {
                                                                                                                                                                                        block89: {
                                                                                                                                                                                            var21_24 = 139217896 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                                                                                                            var20_23 = AmethystEspModule.state17;
                                                                                                                                                                                            var19_22 = this;
                                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block89;
                                                                                                                                                                                            throw null;
                                                                                                                                                                                            while (true) {
                                                                                                                                                                                                v0(var20_23.r, var20_23.g, var20_23.b, Math.min(var21_24, 139217929 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block71;
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
lbl68:
                                                                                                                                                                                            // 1 sources

                                                                                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
                                                                                                                                                                                            break block90;
                                                                                                                                                                                        }
                                                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl68
                                                                                                                                                                                        throw null;
                                                                                                                                                                                    }
                                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                var5_5 = v0;
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block72;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
lbl81:
                                                                                                                                                                            // 1 sources

                                                                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block91;
                                                                                                                                                                            while (true) {
                                                                                                                                                                                var15_18 /= (double)var17_19;
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            while (true) {
                                                                                                                                                                                var1_1.renderer.box(var10_11, 55.0, var12_16, var10_11 + 16.0, 55.05, var12_16 + 16.0, var4_4, AmethystEspModule.state15, ShapeMode.Both, 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                break block73;
                                                                                                                                                                                break;
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        return;
                                                                                                                                                                        while (true) {
                                                                                                                                                                            var11_14 += (double)var18_21.method_10263() + 0.5;
                                                                                                                                                                            break block74;
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                        while (true) {
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
lbl102:
                                                                                                                                                                        // 1 sources

                                                                                                                                                                        while (var11_13.hasNext()) {
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block75;
                                                                                                                                                                        }
                                                                                                                                                                        break block70;
                                                                                                                                                                        while (true) {
                                                                                                                                                                            var7_7 = var6_6.next();
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            break block76;
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                    }
lbl113:
                                                                                                                                                                    // 2 sources

                                                                                                                                                                    while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    break block92;
lbl116:
                                                                                                                                                                    // 2 sources

                                                                                                                                                                    while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl102
lbl119:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl44
lbl122:
                                                                                                                                                                    // 1 sources

                                                                                                                                                                    while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    break block93;
                                                                                                                                                                }
                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                break block94;
                                                                                                                                                            }
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            break block95;
                                                                                                                                                        }
                                                                                                                                                        if (!((Boolean)this.state2.get()).booleanValue()) break block73;
                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                            throw null;
lbl137:
                                                                                                                                                            // 1 sources

                                                                                                                                                            while (true) {
                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                break block77;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block96;
                                                                                                                                                    }
                                                                                                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl146:
                                                                                                                                                    // 1 sources

                                                                                                                                                    throw null;
                                                                                                                                                    while (true) {
                                                                                                                                                        if (!var17_20.hasNext()) ** continue;
                                                                                                                                                        break block78;
                                                                                                                                                        break;
                                                                                                                                                    }
lbl150:
                                                                                                                                                    // 1 sources

                                                                                                                                                    while (true) {
                                                                                                                                                        var15_18 += (double)var18_21.method_10260() + 0.5;
                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl41
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break block97;
                                                                                                                                            }
                                                                                                                                            var8_8 = (class_1923)var7_7.getKey();
                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                throw null;
lbl162:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            break block98;
                                                                                                                                        }
                                                                                                                                        var12_15 = (class_2338)var11_13.next();
                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl55
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    break block99;
                                                                                                                                }
                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block100;
                                                                                                                                throw null;
lbl177:
                                                                                                                                // 1 sources

                                                                                                                                while (true) {
                                                                                                                                    if (this.mc.field_1724 == null) ** continue;
                                                                                                                                    ** GOTO lbl47
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block101;
                                                                                                                            throw null;
lbl183:
                                                                                                                            // 1 sources

                                                                                                                            while (true) {
                                                                                                                                var13_17 += (double)var18_21.method_10264() + 0.5;
                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block79;
                                                                                                                                throw null;
                                                                                                                            }
lbl187:
                                                                                                                            // 1 sources

                                                                                                                            while (true) {
                                                                                                                                var11_13 = var9_9.iterator();
                                                                                                                                ** GOTO lbl116
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        var9_9 = (Set)var7_7.getValue();
                                                                                                                        break block102;
lbl193:
                                                                                                                        // 1 sources

                                                                                                                        while (true) {
                                                                                                                            var1_1.renderer.box((double)var12_15.method_10263(), (double)var12_15.method_10264(), (double)var12_15.method_10260(), (double)(var12_15.method_10263() + (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)), (double)(var12_15.method_10264() + (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)), (double)(var12_15.method_10260() + (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)), var4_4, var5_5, ShapeMode.Both, 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block80;
                                                                                                                            throw null;
                                                                                                                        }
lbl197:
                                                                                                                        // 1 sources

                                                                                                                        while (true) {
                                                                                                                            var10_11 = var8_8.method_8326();
                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl116
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                var18_21 = (class_2338)var17_20.next();
                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl122
                                                                                                                throw null;
                                                                                                            }
                                                                                                            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl210:
                                                                                                            // 1 sources

                                                                                                            throw null;
                                                                                                        }
                                                                                                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl213:
                                                                                                        // 1 sources

                                                                                                        throw null;
lbl214:
                                                                                                        // 1 sources

                                                                                                        while (true) {
                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                            break block81;
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    var2_2 = this.mc.field_1773.method_19418();
                                                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl221:
                                                                                                    // 1 sources

                                                                                                    throw null;
                                                                                                }
                                                                                                var3_3 = var2_2.method_71156();
                                                                                                var21_24 = 139217740 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                                                var20_23 = AmethystEspModule.state17;
                                                                                                var19_22 = this;
                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block103;
                                                                                                throw null;
lbl229:
                                                                                                // 1 sources

                                                                                                while (true) {
                                                                                                    v1(var20_23.r, var20_23.g, var20_23.b, Math.min(var21_24, 139217929 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block82;
                                                                                                    throw null;
                                                                                                }
lbl233:
                                                                                                // 1 sources

                                                                                                while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                    throw null;
                                                                                                }
                                                                                                break block104;
                                                                                            }
                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl233
                                                                                            throw null;
                                                                                        }
                                                                                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl241:
                                                                                        // 1 sources

                                                                                        throw null;
                                                                                    }
                                                                                    var4_4 = v1;
                                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl245:
                                                                                    // 1 sources

                                                                                    throw null;
                                                                                }
                                                                                var13_17 /= (double)var17_19;
                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                    throw null;
                                                                                }
                                                                                break block105;
                                                                            }
                                                                            var11_14 /= (double)var17_19;
                                                                            break block106;
                                                                        }
                                                                        if (!((Boolean)this.state18.get()).booleanValue()) ** GOTO lbl113
                                                                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl257:
                                                                        // 1 sources

                                                                        throw null;
                                                                    }
                                                                    var6_6 = this.state5.entrySet().iterator();
                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                        throw null;
                                                                    }
                                                                    break block92;
                                                                }
                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl81
                                                                throw null;
                                                            }
lbl267:
                                                            // 2 sources

                                                            while (true) {
                                                                var10_10 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                                ** continue;
                                                                break;
                                                            }
                                                        }
                                                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl272:
                                                        // 1 sources

                                                        throw null;
                                                    }
                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl275:
                                                    // 1 sources

                                                    throw null;
                                                }
                                                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl278:
                                                // 1 sources

                                                throw null;
lbl279:
                                                // 1 sources

                                                while (true) {
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                    throw null;
                                                }
                                            }
lbl283:
                                            // 2 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
lbl286:
                                            // 1 sources

                                            while (true) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
                                        }
                                        if (!var9_9.isEmpty()) ** GOTO lbl119
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        break block92;
                                    }
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl52
                                    throw null;
                                }
                                ** while (!this.state11.contains((Object)var8_8))
lbl299:
                                // 1 sources

                                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl300:
                                // 1 sources

                                throw null;
                            }
                            ** while (!var6_6.hasNext())
lbl303:
                            // 1 sources

                            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl304:
                            // 1 sources

                            throw null;
lbl305:
                            // 1 sources

                            while (true) {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                        }
                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl310:
                        // 1 sources

                        throw null;
                    }
                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl313:
                    // 1 sources

                    throw null;
                }
                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl316:
                // 1 sources

                throw null;
            }
            var17_20 = var9_9.iterator();
            ** while (true)
        }
        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl322:
        // 1 sources

        throw null;
    }

    public static /* synthetic */ Map helper7(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed33 & 0) != 0) {
        }
        return amethystEspModule.state5;
    }

    public static /* synthetic */ int helper8() {
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        return state28;
    }

    public static /* synthetic */ Setting helper9(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        return amethystEspModule.state30;
    }

    public static /* synthetic */ ThreadLocal helper10() {
        if ((opaqueSeed32 | 1) == 0) {
        }
        return threadState26;
    }

    public static /* synthetic */ Set helper11(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed33 & 0) != 0) {
        }
        return amethystEspModule.state11;
    }

    public static /* synthetic */ LinkedBlockingQueue helper12(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        return amethystEspModule.state25;
    }

    private static /* synthetic */ Thread helper13(Runnable runnable) {
        if ((opaqueSeed33 & 0) != 0) {
        }
        Runnable runnable2 = runnable;
        Object[] objectArray = new Object[139217799 + opaqueSeed33 ^ opaqueSeed32];
        objectArray[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = runnable2;
        Object[] objectArray2 = objectArray;
        ModuleHelper009.helper2(-894424964, null, objectArray2, -1675466889 + opaqueSeed33 ^ opaqueSeed32);
        return (Thread)((Object[])ModuleHelper009.helper2(-101545735 + opaqueSeed33 ^ opaqueSeed32, null, null, 555476857 + opaqueSeed33 ^ opaqueSeed32))[1760419918 + opaqueSeed33 ^ opaqueSeed32 ^ (-425703659 + opaqueSeed33 ^ opaqueSeed32) ^ (-2043025857 + opaqueSeed33 ^ opaqueSeed32)];
    }

    /*
     * Unable to fully structure code
     */
    public static void helper14() {
        block102: {
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            }
            AmethystEspModule.flowTable12 = new int[(-527438440 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1399241527 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)];
            AmethystEspModule.flowTable12[(-2014498124 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (774129740 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (641906275 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1985980209 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            AmethystEspModule.flowTable12[983172958 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (983172977 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (7939132 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-16600062 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            v0 = 1214815002 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            break block102;
            while (true) {
                v0 = -222238115 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl15:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                }
                v0 = 1132940759 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl22:
            // 1 sources

            while (true) {
                v0 = -117280541 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
lbl25:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                }
                v0 = -1340479292 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
            while (true) {
                v0 = -1449842864 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 903540840;
                break block102;
                break;
            }
            while (true) {
                v0 = -1598302195 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl42:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                }
                v0 = -1422290047 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl49:
            // 1 sources

            while (true) {
                v0 = 1028040529 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
            while (true) {
                v0 = -808071722 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
lbl55:
            // 1 sources

            while (true) {
                v0 = 398349429 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1342506699 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
lbl62:
            // 1 sources

            while (true) {
                v0 = -1122538916 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -822772589 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
            while (true) {
                v0 = 209563631 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl73:
            // 1 sources

            while (true) {
                v0 = 1319942664 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
lbl76:
            // 1 sources

            while (true) {
                v0 = 1840333349 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl80:
            // 1 sources

            while (true) {
                v0 = -1183106553 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -1032275041 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
            while (true) {
                v0 = -1638168886 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl91:
            // 1 sources

            while (true) {
                v0 = -734586087 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -431746711 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl99:
            // 1 sources

            while (true) {
                v0 = 1419711738;
                break block102;
                break;
            }
            while (true) {
                v0 = 100659963 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
            while (true) {
                v0 = -1018105630 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
lbl108:
            // 1 sources

            while (true) {
                v0 = -417046868 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl112:
            // 1 sources

            while (true) {
                v0 = 182469694 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
            while (true) {
                v0 = -56646216 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 358483250 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -505232858 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block102;
                break;
            }
            while (true) {
                v0 = 1109851284 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block102;
                throw null;
            }
lbl130:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[-247779962 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-247779936 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1436839322 * (339050789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[180025862 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (180025607 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1743353373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (165167712 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl135:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(1128404397 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (314926693 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (592252648 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1199026617 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1210028847 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1210028609 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-897032236 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-112042119 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl140:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(1314556781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1314550023 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1568433014 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1365457333 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1190042165 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1930241859 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1543615693 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1131941830 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl145:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(811616524 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (77459241 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (765066842 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 829844153;
                AmethystEspModule.flowTable12[(159051127 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1794723213 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1065301641 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1424924434 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl149:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(1113741131 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1113742532 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-976475018 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 1122751663;
                AmethystEspModule.flowTable12[-1535976585 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -467038203] = (-1003410361 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2071957124 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl153:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1398710297 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (158342302 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (57347713 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1227927974 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1442158928 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1442158764 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -249770452 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-98203783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl158:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-331077388 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-909290780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1507168303 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (558290731 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(152005232 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1487038739 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1655171313 - (921574947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl163:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1948887942 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1948888325 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1509328291 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (379021087 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1421505958 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (119004567 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1730743425 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1505473433 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl167:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1196349529 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 157904001] = (1079175416 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (517729471 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(2044483823 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 1282402577] = (1517412925 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1310915555 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl171:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1663629448 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -326253679] = (-1809778516 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (54183027 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[350843346 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (350843252 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2011964258 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (658751443 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl176:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-643464859 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-596903141 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 968830876 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (90139106 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(459685037 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1700053191 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1609785463 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 1483059629;
                ** continue;
                break;
            }
lbl180:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1189992674 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1189992705 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1809815370 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-632008334 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-879984830 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-866207549 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1712021433 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 1963879849;
                ** continue;
                break;
            }
lbl184:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[-1311754017 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1311754097 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1484123482 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-2003222745 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1932068146 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1932067961 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-181563439 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1754015099 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl189:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(80842947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1321211088 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 329063630 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (855620123 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-119763449 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 814760570] = (-587598739 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-88403850 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl194:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1036728094 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1036727889 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1941043605 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + -972412504;
                AmethystEspModule.flowTable12[674611824 ^ (-528544279 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1533146222 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1224068462 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl199:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-749267235 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-491100702 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1989417301 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-325740593 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[447911376 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (447911355 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-947554115 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1601920914 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl204:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(500063685 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 1871057084] = 755954013 * (-532473115 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-488297766 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-488297789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-420167001 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (767998023 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl208:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(2063371866 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (991227021 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -644159094 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-410461337 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[325068720 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (325068672 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -404950258 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (552079665 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl212:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[2015573297 * (416398931 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -65114535 - (1281745944 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1611141842 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 1447241455] = 765222707 ^ (-1533723558 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl217:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(1168739373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1168732374 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1334461421 ^ (1837337347 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-2133732161 + (762733885 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (186900555 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 801051171;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl222:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1658785324 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1658786094 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1137161009 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (392457519 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1406348930 - (1551375276 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1368937243 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (752556058 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1641281541 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -1417104207] = (-987021698 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-327036687 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1175047303 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1175047567 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-434170644 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 554346560;
                AmethystEspModule.flowTable12[(1177748484 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1876849663 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1206085879 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (434724210 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(171071378 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1411439406 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1441910193 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1840596312 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(281526162 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1521894119 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-242350904 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 289197353;
                AmethystEspModule.flowTable12[(-2139358952 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -213246595] = -1996282795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (2076853004 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1854663382 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1199935634 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1547386925 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1883304128 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1625312463 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1625312682 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-249244427 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-383289327 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(507996743 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-564507393 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1345149064 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1013959525 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(891559311 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (891558694 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (166380763 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-715556570 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(780361415 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-933989569 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1049321115 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-152140616 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(430971372 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (430971256 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 174060994 - 1417281190;
                AmethystEspModule.flowTable12[(531046561 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (531046864 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1096017321 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1814019267 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1148217710 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1148217094 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-635144848 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1936975270 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1848107722 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1143135161 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 880309483 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1918218544 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1678175550 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1678175646 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 328121863 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1830942237 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1323671200 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1323671079 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (4131266 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-2026887725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(2089919790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 85212663] = -506869729 + (-41155742 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1955444568 * (1737472323 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (161242657 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1107611754 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-268363894 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-268364096 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2082948397 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1662034845 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(55347028 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1295715018 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-824401781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (323204396 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-31588619 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-31588733 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1584210200 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (256688638 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[2116793631 - (779155397 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (834476809 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (443746682 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1197041958 ^ (1894635957 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (916374768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (252029934 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[328858143 * (-946952537 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1552092811 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-181618157 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1673600697 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1673600937 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1673211924 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1973389358 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1285308340 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + -1557138349] = (-74649458 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -864791203;
                AmethystEspModule.flowTable12[(-85761022 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-78256391 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1487456864 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-145272991 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(736230880 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (736230744 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1872717669 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1892512485 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-525470767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-525469493 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1038498895 ^ (-970981149 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1769387665 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 314722069 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1201089038 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-346723174 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-346723238 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -501507299 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 668609985;
                AmethystEspModule.flowTable12[1266257559 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1266257549 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -52246378 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-2030456368 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1716140217 - (638743404 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (134466993 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-395993618 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(371945104 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1612313128 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (730418016 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1814043155 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(868394885 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2108764497 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2088841071 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-989914779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-459709160 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (858382287 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-2069409757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-583899370 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1204696795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1204696671 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-456949936 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2108610874 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[164811770 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (164811507 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1211354312 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 1786994802;
                AmethystEspModule.flowTable12[(597472133 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 1708160956] = (1760252777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (220190219 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1590548250 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -1366911890] = 339337274 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1674365713 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1864726729 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1864727028 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (950484266 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -3639743;
                AmethystEspModule.flowTable12[(-360026999 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-360026961 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-642445176 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (919789068 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1900988171 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (660619866 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1209083980 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-641816727 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[986347202 ^ (-225265418 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 935085331 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1815396245 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1753195657 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1753202521 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-435125337 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (2142202143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-693982270 ^ (-689314678 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-2070786148 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1720460075 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(886768984 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2127136432 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1529096005 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-2133985705 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1939455965 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (100328729 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (974296161 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2016622846 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(927294476 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1472510735 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-229023905 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-754928757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-274130844 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-966237384 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1889715112 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1944800715 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[2044364272 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (2044364346 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -25738678 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 313987068;
                AmethystEspModule.flowTable12[-788140545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-788140563 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1670797941 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-778554129 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(952258663 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (952259107 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-606926058 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1571702427 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-933285924 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (539102921 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 140548426 ^ (674357728 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(693061439 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (693061300 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1146217869 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-118270746 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1525947302 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -415192231] = (-1834137261 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1405435035 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1385657193 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1811029363 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1948198889 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (283599523 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1175535956 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1622824617 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2121736321 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1284444399 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-464885407 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1173832667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1748694763 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1853431133 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-174561200 ^ (-1276861430 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (523167236 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1189864080 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[922871568 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (922871461 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -996182407 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (634345913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1938149491 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-2063291045 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (248291791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1168147842 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-335250628 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-905117619 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (646601236 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -1577210973;
                AmethystEspModule.flowTable12[(1422740208 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1422740158 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1321678410 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (145995160 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1624295183 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 1935748551] = -1090438389 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1244271416 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-503194583 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-737173331 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (228947666 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1109722912 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-154742076 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1099473819 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 756776990 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1607035375 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(204062287 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (497883291 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-375507649 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1762208948 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1144410508 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1144410247 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1718085881 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (2117617781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(798665901 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2039034214 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1346584703 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1014314514 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1342498793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1712099215 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1874877229 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-102689780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1298681990 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-2064566657 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-746119596 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-332181009 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(482924782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1616861401 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1691843569 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (617782249 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1129331981 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1129331656 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1617142228 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1003722002 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1619707298 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1619707380 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1388971124 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1116255163 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-488295086 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-752072326 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (983944192 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (854254275 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-9881184 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 571008657] = (-1571837392 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1984519615 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[459281412 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (459281292 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1442248683 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (660436889 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-672941420 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-672941421 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (548044970 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-423657491 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2083204324 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (842836389 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-265630913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-517230268 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(419213320 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 954556745] = 221121925 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 1469108321;
                AmethystEspModule.flowTable12[(-1044672380 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-195695803 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -626878754 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1526613484 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[439211237 + (-1550162679 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1277293764 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1718694949 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1498958673 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 966997739] = (-121973363 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1883811868 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(610053420 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + -1678795581] = -1412490641 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1992977532 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1445889771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1445889784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1818945328 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-737497928 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-11409779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1551995271 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1406619673 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1275617050 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1360193181 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -1557740383] = (825046279 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (447796867 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-2024989183 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-2024989118 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 257080952 ^ (-1623712449 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2112417232 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-984491155 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -810782175 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-657221717 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(220267360 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (220268870 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-511288989 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1673890545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1639528338 * (2142400829 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2027346879 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1837983787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2072860531 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-2072860298 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1730875489 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1947285213 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1999072724 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1999072897 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1037629501 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -153506191;
                AmethystEspModule.flowTable12[(912001899 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1985889299 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (184280586 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2041805693 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(602502435 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-760098823 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1929008297 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1842616921 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-130836469 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-678495167 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-11067437 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1783257545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(188192909 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (188193256 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1315121486 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1687908342 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[809193535 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (809193469 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (211493496 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (909847629 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1154829376 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 849184982] = 1597902598 ^ (-1901067583 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1003965769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1673039701 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1733426854 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1940657789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-258846593 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-258846904 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1207482197 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1624386958 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[417785658 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (417785576 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (858795430 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-341469593 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-774378264 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-774378235 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1367387695 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-725368387 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1773311589 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 1777916463] = -1435943936 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1117850222 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-530944462 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-709423389 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1419025817 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-409239111 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1876923711 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1876923813 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-255767283 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (163939758 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1679000566 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-2138485389 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-543385780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1635248003 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(834545931 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 2079778714] = (-1303711609 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2042793216 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1243593182 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (3225390 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1562334981 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1097500947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2070759723 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (830391601 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1992038317 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-2115490497 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1960905720 * (-804211977 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (575740728 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1107178343 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(479837225 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1884028681 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1368767365 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (169088056 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1345726182 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1345726361 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1630850827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + -506148571;
                AmethystEspModule.flowTable12[(776379325 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2016740313 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -38032515 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1816394263 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-968644843 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1346575803 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1443597505 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-872861109 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1356890784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (116523385 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1539257283 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1602260629 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-506489652 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (464219797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1626976140 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-197475567 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1382424759 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (461986415 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1058146212 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (427970371 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1782747265 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1782747579 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 795981913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (744021645 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1061696373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1061698000 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-250592019 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-941307757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1689513725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (449145479 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-358453915 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (850264903 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1347778610 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (107409385 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1349222924 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1770710364 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-480560408 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-480560540 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1950087765 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1568835348 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1063935353 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1063934956 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -914090282 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1556628496 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[2066723148 + (-2070117940 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (638614613 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1664409359 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[554117934 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (554118174 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-267690418 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 2146611133;
                AmethystEspModule.flowTable12[(724199108 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (695059825 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-2088224119 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2031062344 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(226954306 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1146480199 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1799677545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-294979073 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1225036667 - (1062198028 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1818766256 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1483609791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1954032507 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1420679149 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1499684971 * (-271955845 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-997385130 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 993537623] = (1546895955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (494123745 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1463619589 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (838912121 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1834654843 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (700209106 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(234957273 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (234956471 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1567410672 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1206986527 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1430330518 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -487216986] = (-2018375744 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-503100955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(646619204 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1886987122 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-201732067 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1917244513 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(10402589 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1250770833 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1096670113 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1827182270 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[197821861 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (197822004 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1331581995 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-608747480 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1298082707 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1143057867 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1869681347 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1855533725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1042873311 + (-945993677 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -978409149 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-207044773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1653530858 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1606672015 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1241048558 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1248618407 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-272657263 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-272657059 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2144093947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1180059 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-478164315 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-762203956 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1126560844 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1465383058 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(384272387 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 379405083] = 513540484 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -1575413232;
                AmethystEspModule.flowTable12[634592835 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (634592647 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1668930508 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2092588647 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1131193805 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1131194148 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (394748259 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1084583322 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(920016803 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (475800425 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2013527637 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (329339309 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1265444486 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1789153154 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1841042283 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -1708317594;
                AmethystEspModule.flowTable12[(428057070 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1441417577 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-706825544 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -1332799564;
                AmethystEspModule.flowTable12[-1638765162 * (185014841 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -751935623 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-301599506 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-531363951 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-531362685 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1921322228 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-524882826 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1290565151 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1290564246 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-675489350 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 655987203;
                AmethystEspModule.flowTable12[(1960271601 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1094327875 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (473375371 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (847608486 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1183664304 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1183664571 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -575793081 + (-288967606 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1531493162 * (-1001465461 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (872381625 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-443914853 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-730078453 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-730078221 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -389049473 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-158490030 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[851238213 + (-1157009858 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (678541679 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (521604729 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(438278119 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-311870977 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1225542472 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1826651461 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1009902896 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2044696533 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1344861801 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-2017088617 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1966102529 ^ (863802335 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-163873779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1667562743 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(566229453 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (566228704 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-837010144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1715960498 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1087468056 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1967131416 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1718510679 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1667520751 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-27367782 * (632190203 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 462487856 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1161719477 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(414884612 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (493602071 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -131956684 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (16091722 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(199177380 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1652651057 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1315830846 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-996747792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1285067507 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1769531802 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-698005334 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1336143394 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-683030594 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-683030601 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1289136522 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-741063907 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1583372079 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (343004116 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1104285358 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (786006943 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-760343187 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-760343509 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1643197347 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (299593811 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1014229860 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1014223398 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1867277863 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1733161477 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1393025650 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1661573227 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1028626585 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1905648015 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1480930298 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 44887415] = 1989886032 * 374660191;
                AmethystEspModule.flowTable12[1808355402 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -1115480390] = -1010328943 ^ (212977592 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-192957554 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1510128197 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 145810890 - (-176895708 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-514342633 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-726025197 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -2116318820 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-530701633 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[28032985 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (28032748 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (599989736 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-256746808 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(519592069 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (899675341 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -755779815 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -1510283798;
                AmethystEspModule.flowTable12[(1465876470 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1465877689 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1642650973 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (728367312 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-76033926 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (2089441381 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1023617051 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1451803974 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1707195743 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1707195470 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1365798975 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2053592431 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1153075642 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1153075377 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2079542510 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (733794545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[103630891 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (103630679 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1797789936 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 1619574441;
                AmethystEspModule.flowTable12[(1941470081 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1113136108 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1690406892 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2005280484 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-282436687 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-282443609 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1860451796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (167449793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[337314594 ^ (341920973 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1738957976 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1253770934 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(352848377 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-283679617 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1473913092 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1128521172 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(2111667180 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 1885917213] = (1715406447 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1460164794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-964632157 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-275735064 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1925141905 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1780889658 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1104983041 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1949614974 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1067577399 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-806231349 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-719768506 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -682362901] = (-592027844 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1139053442 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1944193606 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -1672037567] = (-1498649501 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (943615466 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1827795061 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1827793819 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1061888863 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1239988383 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[508704849 * (-2005608731 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1872755027 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1385365932 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1312062073 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 1583886688] = (1968732338 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1405024352 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2140772834 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -49388099] = (1909518673 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1677335309 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-19521788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1200249691 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1479445035 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-560970365 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[806851969 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (806852110 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -802357390 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1627683080 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-2118112702 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-2118112712 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1167476337 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1115220033 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(335431088 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (836733535 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1789327546 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-274744038 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[509534544 ^ 509534334] = (-517442378 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1723427666 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1158782134 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1158780468 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1135101155 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-410112067 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[104873030 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (104873013 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-426864707 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -844653437;
                AmethystEspModule.flowTable12[(1998445479 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1056160390 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-587393471 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (774583871 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[466518839 - (295030176 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 4335547 * (-493416985 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(423107822 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-124002715 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1212348779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (135239611 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-837708446 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-837708407 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1438828277 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1701183136 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-353971364 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-886397921 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 965878036 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-404787883 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-671245320 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-569115607 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -863608038 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1754475811 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1367100070 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1367100258 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-2007091568 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2003024790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1090441140 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (697336235 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1866589804 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-940736015 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1166137402 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1166137160 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1390531176 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (282257228 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[652125843 * (477701513 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (963647961 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (880508971 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[630297500 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (630297383 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1880121662 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1766722018 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1857119917 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1857120542 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1632723609 * (2119499501 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2123801622 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-2123808687 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 41376353 * (-911950427 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(317561288 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 447173942] = -1784120410 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1270693137 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-81158211 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-81158569 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-405111684 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1225204146 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(502762625 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (181556139 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-527555214 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-984779253 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-880813556 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-880813863 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (356763536 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-746144913 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-777037519 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-463330643 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-119168240 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1528762695 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1199299195 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-988547697 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-299769955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-804858663 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1233911068 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1358017277 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1196853112 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-248265131 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(41649815 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1627662435 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1710110437 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1490079358 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-838109451 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-838109193 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 915552202 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (356661636 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-52648305 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-52647950 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1404146507 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (296646904 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1813640028 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1240957532 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1744059116 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-15191009 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1810931541 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1481414127 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1610544283 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1220717354 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-728617513 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-511750446 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-322238552 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-668738056 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[793727506 - (-585786595 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (758722043 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (700238760 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1533302746 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1533302727 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1955898587 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (638912206 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1747479080 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (507111832 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1678216240 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2056186527 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-589103988 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -364155013] = (-1078804327 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 1343124691;
                AmethystEspModule.flowTable12[1741586242 ^ (630632633 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 549584492 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1488682244 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(761299984 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2001667796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -8758725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 46867077;
                AmethystEspModule.flowTable12[(-1457824779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (217456898 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 741445630 + (-1765528367 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-29355177 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-29355337 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -892863201 ^ (-1388486964 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(858111296 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2098479502 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (590743107 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2080368241 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(977597486 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2077000695 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1355148695 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1446208630 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1628810705 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -187694855] = (898476248 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (841176999 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-469496827 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-770871019 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -257266415 * (-1123175505 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-411578243 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (399647147 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1223464375 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1749696259 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1075107890 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1075107655 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1739676395 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1006837773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2066327976 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-2066327930 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1151317545 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-135603639 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(685032250 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1925400010 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1642465684 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -1706434160;
                AmethystEspModule.flowTable12[(-1882014744 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (641646818 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1445043085 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1530543467 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-503486628 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-503484907 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 586876970 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (784504623 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-511974176 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-511974208 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1262013985 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (2134598889 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1183585138 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1871014153 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1494250587 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1504435835 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(2096610703 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (257584191 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1806199160 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1200817319 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[154429527 ^ (-8346596 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1844488639 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 1772835019;
                AmethystEspModule.flowTable12[-139280148 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-139280071 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1427465338 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 1451588021;
                AmethystEspModule.flowTable12[(-1119828308 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1119828304 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1565955917 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (921679813 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-194913853 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-194914666 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-941393262 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1899479300 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(874005373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (116379067 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1484163109 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1596043153 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(375791306 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-2116854397 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1110013161 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1767029054 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-160805340 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-334740057 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (856131725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-585444527 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-962691952 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -959040983] = (969325736 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1980103621 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-999136117 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-241231847 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1148827553 ^ (-245457053 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(306676021 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (642725829 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1462844347 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1310293640 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1081553090 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1693776681 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (555297209 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-983705355 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1805633481 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -1110145973] = (661511891 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (948935253 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-978613203 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-978613273 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 355930857 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-18576812 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-12039311 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-12039586 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (303831042 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 1949555321;
                AmethystEspModule.flowTable12[-1063384755 ^ (-924433667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-754457975 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-724088856 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1933018874 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-322546009 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1060342057 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (266116923 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1931356076 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1931356054 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1219258177 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-928899208 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(2066236309 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (2066237513 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -58605622 + (-1818219627 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(2965743 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 1507796173] = (140648902 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1352022049 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-2132384599 ^ (-2001819695 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (988851114 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -1174239322;
                AmethystEspModule.flowTable12[-2053101878 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-2053101600 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1503615415 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (682299637 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1953947391 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-862779947 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-2073028440 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1240289421 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1024862572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (2038822453 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1500753828 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-673406031 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[851232719 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (851232752 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1978295478 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1928929191 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1381839530 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (484997787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1196919544 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (913428878 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-221916468 ^ (-1165026050 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-783510679 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (673855650 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-549200339 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-691166812 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2068150094 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1479395176 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1515685767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1515687420 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1909571713 + (49086888 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1251479672 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1251478305 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1493561788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (523617955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(2082292562 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (2082294063 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (675106000 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-111877859 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1969107232 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1969107497 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1457431594 + (453103825 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1761948140 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (521581054 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1975149746 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1624359909 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[725605186 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (725605336 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-970696298 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1573125129 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-844795929 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (669119915 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 766989355 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -772309562;
                AmethystEspModule.flowTable12[-1501570885 - (1715804403 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -56735171 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1510964660 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1202601692 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1202601689 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1119718276 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1062015395 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1273567670 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1273567540 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-378021170 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-304487057 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1403159486 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1403159615 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -902745995 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-761834438 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-169410798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-169410577 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -65318423 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 1351204010;
                AmethystEspModule.flowTable12[(-1061351831 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-179016483 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -128199566 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-139774484 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-210461373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1029906417 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1415371328 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (180963312 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1313863380 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1055719591 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 511737916 * (1320204641 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-268160522 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-268160762 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (185487922 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (810349413 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1189487451 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -212691987] = (737767510 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1799866147 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-328628073 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-328628147 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-2098930222 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1042795976 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1241646057 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1241652934 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-352344789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-509585238 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1968684828 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1968684884 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1069682474 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1531854252 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(802664879 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (490945345 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-182350516 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1812373788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1822917127 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-294251211 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1040998895 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (714969428 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-65997593 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ 206289812] = -213501006 ^ 723734172;
                AmethystEspModule.flowTable12[-1706847406 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1706847361 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 353666854 - (-164187240 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-941942027 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-941941835 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (857872277 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (834792205 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(103513474 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1343880811 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1659937233 ^ (-363498546 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-895503635 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-347083775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (952576733 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-932589088 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-561787870 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-561788059 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (2103054305 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * 390949247;
                AmethystEspModule.flowTable12[1330243090 - (1024665604 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (568633938 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1256855556 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-711189378 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-529178960 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 165282389 + (-1207750490 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[33788113 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (33788057 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1727634773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (612016546 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1572974841 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - -361357982] = (229471063 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (234528637 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-550283216 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + -694752246] = -953757709 - (513489700 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1387065295 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1387064048 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1654554942 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (715522287 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(967124128 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (967124303 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1996559525 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1693289551 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-87153290 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-87153671 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1624193279 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-2111682304 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1736753566 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1317846527 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-29676209 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1428835689 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1180508420 * (-855458147 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -94242391 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (942770953 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(151904745 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1392271845 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1103941906 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1352183813 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1747158588 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1747158496 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (528122836 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-444211619 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1634309197 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * -824477671] = (1089401880 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1583928065 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1412694815 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1412694844 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -2090711644 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1242127887 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(820084851 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-400036743 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1045386283 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1273425942 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1868438492 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1868438602 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1062706493 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (141438697 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(805271878 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-2045639694 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1801383697 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1945872007 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1405840667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1405840713 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (227891569 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1270752427 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1408361632 - (1505438937 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (116542295 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1447666911 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-1933981744 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1933981737 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 195579988 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-67513785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(106086195 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1346454064 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 2053422850 - (1580129264 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-1938896902 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1252658655 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1433535240 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + 376320058;
                AmethystEspModule.flowTable12[1245168908 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1245168783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1237548413 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1206613104 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1055535981 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1328031247 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1050893894 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-2006971249 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1292641974 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 1598088190] = (1624919758 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-353045540 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1803152622 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (1803152480 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-647088259 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + -1615526200;
                AmethystEspModule.flowTable12[(501547849 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (501549366 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1722964717 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (0x5FBBFBF + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-476518689 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-763849508 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (806909668 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1882379902 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-765409108 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-765408852 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1996269016 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (2020626511 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                return;
            }
lbl560:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-127792961 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-127793061 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1328728312 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (295123036 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(1670312918 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-710918771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-1796524249 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (1352687195 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl565:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[1551095117 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1551095350 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1428330352 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1385153029 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(741579005 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1981947278 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-37279735 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-147093618 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl569:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-129480990 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1110887193 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (613677156 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-483496508 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(971592817 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - 1940068812] = (1281919359 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-547313405 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl573:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-437337771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-803029924 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (260826667 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (521261989 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-648337699 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-664813437 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -2054199020 * (-1116432863 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl578:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1749374887 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1749374550 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -284403464 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1259812630 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[697293402 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (697293640 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (522860714 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-125288521 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl582:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1453796416 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-1831370247 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1659731365 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (-24144995 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-2068398225 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1759189075 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 93398277 * (719635231 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl587:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[-1769789738 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1769789494 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 1965841152 ^ (973733938 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-147786417 ^ (-1250150642 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (1138392014 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1853452373 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl591:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-311535752 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-928833891 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-746528946 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (1242870435 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(451184390 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-1691552486 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-285553869 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (657539719 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl596:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-1377565954 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1377565668 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 195319086 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (1224381223 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[1761407617 + (-1790361085 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-572396023 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-76586199 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl601:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(916344896 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (2138254543 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1047926376 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-2206266 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[-857030790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-857030625 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = -1923716611 - (1533249817 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
lbl605:
            // 1 sources

            while (true) {
                AmethystEspModule.flowTable12[(-247965757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (603387261 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = 825824619 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (2057479702 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                AmethystEspModule.flowTable12[(-343389109 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (-896979176 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = (-769461227 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (-1971681143 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                ** continue;
                break;
            }
        }
        switch (v0 * (320588659 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-2114784262 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
            case 6: {
                ** continue;
            }
            case 26: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
            case 25: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 29: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 21: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 28: {
                ** continue;
            }
            case 23: {
                ** continue;
            }
            case 27: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 31: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 30: {
                ** continue;
            }
            case 24: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ CallSite helper15(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
        }
        var13_3 = (int)System.nanoTime();
        var3_4 = "".toCharArray();
        var4_5 = var3_4.length;
        var5_6 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
        var10_7 = new String[139217795 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
        var11_8 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            throw null;
        }
        block12: while (true) {
            block31: {
                block32: {
                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                    }
                    if (((var13_3 ^ (471837181 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block32;
                    v0 = -1038354400 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    ** GOTO lbl34
                }
                v0 = 1342728722 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl34
                throw null;
                {
                    v0 = 1731924235 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl34
                    throw null;
                    {
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        }
                        v0 = 441360153 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
lbl34:
                        // 5 sources

                        switch (v0 * (-832133167 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (2144418607 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                            case 0: {
                                var6_10 = var3_4[var5_6++];
                                var7_11 = var3_4[var5_6++];
                                var8_12 = var6_10 << (139217784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | var7_11;
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                var9_13 = new char[var8_12];
                                var12_14 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                break block31;
                            }
                            case 2: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block14;
                                throw null;
                            }
                            case 1: 
                            case 3: {
                                if (var5_6 < var4_5) continue block13;
                                Arrays.fill(var3_4, (char)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                                var11_9 = MethodHandles.constant(String[].class, var10_7);
                                return new ConstantCallSite(var11_9);
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block13;
                                throw null;
                            }
                            default: {
                                throw null;
                            }
                        }
                    }
                }
                while (true) {
                    block33: {
                        if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                        }
                        if (((var13_3 ^ (1814458617 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & 1) == 0) break block33;
                        v1 = 1460660321 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        ** GOTO lbl86
                    }
                    v1 = -836277030 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl86
                    throw null;
                }
                while (true) {
                    v1 = 83001607 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    ** GOTO lbl86
                    break;
                }
                while (true) {
                    v1 = -490883916 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    ** GOTO lbl86
                    break;
                }
                {
                }
            }
            block18: while (true) {
                v1 = -1952042437 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if (true) ** GOTO lbl86
                block19: while (true) {
                    v1 = 903552526 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
lbl86:
                    // 6 sources

                    switch (v1 * -1008638885 ^ (1522723369 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                        case 1: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 0: {
                            if (var12_14 >= var8_12) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block19;
                            throw null;
                        }
                        case 4: {
                            var10_7[var11_8++] = new String(var9_13);
                            Arrays.fill(var9_13, (char)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                            var5_6 += var8_12;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 2: 
                        case 5: {
                            var9_13[var12_14] = var3_4[var5_6 + var12_14];
                            ++var12_14;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block18;
                            throw null;
                        }
                        case 3: {
                            continue block12;
                        }
                    }
                    break;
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
    public void onActivate() {
        block20: {
            block21: {
                block22: {
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    }
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block22;
                    throw null;
                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                        }
                        this.state11.clear();
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block20;
                        throw null;
                    }
lbl13:
                    // 1 sources

                    while (true) {
                        this.state25.clear();
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block21;
                        throw null;
                    }
                    while (true) {
                        if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                        }
                        return;
                    }
lbl22:
                    // 1 sources

                    while (true) {
                        block26: {
                            block27: {
                                block24: {
                                    block25: {
                                        block23: {
                                            var1_1 = this;
                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block23;
                                            throw null;
lbl26:
                                            // 1 sources

                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                throw null;
                                            }
                                            break block24;
                                        }
                                        if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                                        }
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block25;
                                        throw null;
lbl37:
                                        // 1 sources

                                        while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        break block26;
                                        while (true) {
                                            var1_1.state19.submit((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$enqueueFullScan$0(), ()V)((AmethystEspModule)var1_1));
                                            ** GOTO lbl37
                                            break;
                                        }
lbl44:
                                        // 1 sources

                                        while (var1_1.isActive()) {
                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl26
                                            throw null;
                                        }
                                        ** GOTO lbl-1000
lbl48:
                                        // 1 sources

                                        while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        break block27;
                                    }
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl44
                                    throw null;
                                }
                                if (var1_1.state20.get()) ** GOTO lbl-1000
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl48
                                throw null;
                            }
                            if (!var1_1.state25.isEmpty()) lbl-1000:
                            // 3 sources

                            {
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                            } else {
                                if (var1_1.state20.compareAndSet(false, (boolean)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))) ** continue;
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                            }
                        }
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl69:
                    // 1 sources

                    while (true) {
                        this.state5.clear();
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl77:
                // 1 sources

                throw null;
            }
            this.state21.clear();
            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl81:
            // 1 sources

            throw null;
        }
        this.state22 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl85:
        // 1 sources

        throw null;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void onBlockUpdateEvent(BlockUpdateEvent var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [85[UNCONDITIONALDOLOOP]], but top level block is 152[SIMPLE_IF_TAKEN]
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
    public void U(class_1937 var1_1, class_2818 var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [86[DOLOOP]], but top level block is 340[SIMPLE_IF_TAKEN]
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

    public static /* synthetic */ AmethystEspModule helper16() {
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        return state31;
    }

    public static /* synthetic */ ExecutorService helper17(AmethystEspModule amethystEspModule) {
        if ((opaqueSeed32 | 1) == 0) {
        }
        return amethystEspModule.state19;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper18(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block29: {
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            }
            var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
            var19_5 = (int)System.nanoTime();
            var14_6 = var0;
            var15_7 = var1_1;
            var16_8 = var2_2;
            var17_9 = var3_3;
            var13_10 = new int[139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
            var8_11 = System.identityHashCode(var13_10);
            var9_12 = var8_11 ^ (663150952 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var10_13 = System.identityHashCode(var13_10) ^ (5763074 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var11_14 = var10_13 + (-1060329327 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var12_15 = System.identityHashCode(var13_10) + (454081202 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var4_16 = var3_3.toCharArray();
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
            }
            var5_17 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
                while (true) {
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ (751365280 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                    v0 = -1617038940 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ var18_4;
                } else {
                    if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                    }
                    v0 = -2126158192 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ var18_4;
                }
                break block29;
                break;
            }
            while (true) {
                if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                }
                v0 = 256493102 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ var18_4;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block29;
                throw null;
            }
            while (true) {
                v0 = 23897247 ^ var18_4;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block29;
                throw null;
            }
lbl50:
            // 1 sources

            while (true) {
                v0 = 1928477466 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ var18_4;
                break block29;
                break;
            }
            while (true) {
                v0 = -119227789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ var18_4;
                break block29;
                break;
            }
            while (true) {
                v0 = 1767851221 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ var18_4;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block29;
                throw null;
            }
lbl60:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl63:
            // 1 sources

            while (true) {
                AmethystEspModule.v15 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                throw null;
            }
lbl66:
            // 1 sources

            while (true) {
                ++var5_17;
                if ((var9_12 ^ var8_11 ^ (663150952 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl71:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = var4_16[v1];
                v3 = (char)((char)((char)((char)((char)((char)((char)((char)((char)(v2 >>> (139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v2 << (139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + v1) ^ v1) ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139192877 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + (139191448 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139204755 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + v1) + (139190782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                var4_16[v1] = (char)((char)(v3 << (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v3 >>> (139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - v1);
                ** continue;
                break;
            }
lbl77:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl80:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch ((v0 ^ var18_4) * (174476821 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1817234460 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
            case 3: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 0: 
            case 4: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onDeactivate() {
        if ((opaqueSeed33 & 0) != 0) {
        }
        if ((opaqueSeed32 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        if ((opaqueSeed32 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        if ((opaqueSeed32 | 1) == 0) {
            throw null;
        }
        this.state25.clear();
        if ((opaqueSeed32 | 1) == 0) {
            throw null;
        }
        this.state21.clear();
        if ((opaqueSeed32 ^ opaqueSeed32) != 0) {
        }
        this.state5.clear();
        if ((opaqueSeed32 | 1) == 0) {
            throw null;
        }
        this.state11.clear();
        if ((opaqueSeed32 | 1) != 0) {
            return;
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public void G() {
        block178: {
            block177: {
                block176: {
                    block179: {
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        }
                        var7_1 = (int)System.nanoTime();
                        var6_2 = new int[139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                        var1_3 = System.identityHashCode(var6_2);
                        var2_4 = var1_3 ^ -1073527874;
                        var3_5 = System.identityHashCode(var6_2) ^ (-841586391 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        var4_6 = var3_5 + (1895044909 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        var5_7 = System.identityHashCode(var6_2) + (2027900133 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                        if ((var6_2.length ^ (139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            v0 = 165681186 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
lbl19:
                                // 1 sources

                                while (true) {
                                    if (((var7_1 ^ (1730263497 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                        v0 = 1538803030 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        break block176;
                                    }
                                    v0 = -1636700849 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                    throw null;
                                }
                                while (true) {
                                    var8_8 = this;
                                    if (((var7_1 ^ (-1362261439 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                        v1 = -958065674 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        break block177;
                                    }
                                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                    }
                                    v1 = 127023609 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block177;
                                    throw null;
                                }
lbl41:
                                // 1 sources

                                while (true) {
                                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                    }
                                    var9_9 = (int)v2;
                                    v3 = -1607132191 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    break block178;
                                    break;
                                }
                                while (true) {
                                    if (((var7_1 ^ (-100226054 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                        v3 = -1884670168 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                    } else {
                                        v3 = -731993076 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    }
                                    break block178;
                                    break;
                                }
                                while (true) {
                                    var9_9 = (int)v2;
                                    v3 = 1239540511 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block178;
                                    throw null;
                                }
lbl61:
                                // 2 sources

                                while (true) {
                                    if (v4 == 0) break block179;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    var9_9 = v5;
                                    v3 = -1289817386;
                                    break block178;
                                    break;
                                }
lbl68:
                                // 1 sources

                                while (true) {
                                    v3 = -1286143898 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block178;
                                    throw null;
lbl72:
                                    // 1 sources

                                    while (true) {
                                        var9_9 = (int)AmethystEspModule.helper12(var8_8).isEmpty();
                                        v3 = -13798853 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block178;
                                        throw null;
                                    }
                                    while (true) {
                                        v0 = 778648128;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
lbl81:
                                    // 1 sources

                                    while (true) {
                                        if (((var7_1 ^ (-1400719639 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                            v0 = 1555752306 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                throw null;
                                            }
                                            break block176;
                                        }
                                        v0 = 182630462 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
                                    while (true) {
                                        if (((var7_1 ^ (-1129553559 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                            v0 = -712097640 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                throw null;
                                            }
                                            break block176;
                                        }
                                        v0 = -695148364 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
lbl99:
                                    // 1 sources

                                    while (true) {
                                        var8_8 = this;
                                        v1 = 1157323076 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block177;
                                        throw null;
                                    }
                                    while (true) {
                                        v1 = 1087754920 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        break block177;
                                        break;
                                    }
                                    while (true) {
                                        if (((var7_1 ^ 1070051417) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                            v0 = 132929498 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                            break block176;
                                        }
                                        v0 = -903802811 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
                                    while (true) {
                                        var8_8 = this;
                                        v1 = -2049084401 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block177;
                                        throw null;
                                    }
                                    throw new VerifyError(AmethystEspModule.stringPool32[139217764 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                    while (true) {
                                        v0 = 273672337 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
lbl125:
                                    // 1 sources

                                    while (true) {
                                        v0 = 1121520849;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
                                    while (true) {
                                        v0 = -658477172;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
lbl133:
                                    // 1 sources

                                    while (true) {
                                        v0 = -617212572 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                        throw null;
                                    }
                                    while (true) {
                                        v0 = -498797768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        break block176;
                                        break;
                                    }
                                    while (true) {
                                        v0 = 357730477 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        break block176;
                                        break;
                                    }
                                    while (true) {
                                        v0 = -1576309953 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        break block176;
                                        break;
                                    }
                                    break;
                                }
                            }
                        } else {
                            v0 = 469220701 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        }
                        break block176;
                        while (true) {
                            v0 = 324978789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            break block176;
                            break;
                        }
                        while (true) {
                            v0 = 486104441 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                        }
                        while (true) {
                            v0 = -1669386873 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                        }
lbl162:
                        // 2 sources

                        while (true) {
                            var9_9 = v6;
                            v3 = 816892110 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            break block178;
                            break;
                        }
                        while (true) {
                            v0 = 1342795914 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            break block176;
                            break;
                        }
lbl169:
                        // 1 sources

                        while (true) {
                            v0 = -599739008 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                            while (true) {
                                v0 = -1990399952 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                                throw null;
                            }
                            break;
                        }
                        while (true) {
                            var9_9 = (int)v7;
                            v3 = 618287993 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block178;
                            throw null;
                        }
                        while (true) {
                            v0 = -920752087 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                        }
lbl186:
                        // 1 sources

                        while (true) {
                            v0 = -953438239 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                        }
                        while (true) {
                            v0 = 1649001286 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                        }
                        while (true) {
                            v0 = -1752729751;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                        }
                        while (true) {
                            v0 = -1972926516 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            break block176;
                            break;
                        }
                        while (true) {
                            v1 = 66368349 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            break block177;
                            break;
                        }
lbl204:
                        // 1 sources

                        while (true) {
                            var9_9 = (int)v7;
                            v3 = -2054584779;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block178;
                            throw null;
                        }
                        while (true) {
                            v3 = 369442120;
                            break block178;
                            break;
                        }
                        while (true) {
                            v1 = -896886254 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            break block177;
                            break;
                        }
                    }
                    var9_9 = v5;
                    v3 = -353798843 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block178;
                    throw null;
                    while (true) {
                        v0 = 281364725 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                        throw null;
                    }
                    while (true) {
                        v0 = -1764271941 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                        throw null;
                    }
                    while (true) {
                        v0 = -1796958093 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                        throw null;
                    }
                    while (true) {
                        v0 = 1202053075 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                        throw null;
                    }
lbl238:
                    // 1 sources

                    while (true) {
                        v0 = 1639809806 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        break block176;
                        while (true) {
                            v0 = -1686336149 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block176;
                            throw null;
                        }
                        break;
                    }
                    while (true) {
                        v1 = -1979516757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        break block177;
                        break;
                    }
lbl248:
                    // 1 sources

                    throw new VerifyError(AmethystEspModule.stringPool33[139217766 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
lbl250:
                    // 3 sources

                    while (true) {
                        v0 = 1427378342 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        break block176;
                        break;
                    }
                    while (true) {
                        v0 = -1865737981 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        break block176;
                        break;
                    }
                    while (true) {
                        v0 = -1376675950 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        break block176;
                        break;
                    }
lbl259:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl262:
                    // 1 sources

                    while (true) {
                        v8 = var5_7;
                        if ((v8 ^ v8) == 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl267:
                    // 1 sources

                    throw null;
lbl269:
                    // 1 sources

                    while (true) {
                        if (var9_9 == 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl273:
                    // 1 sources

                    while (true) {
                        AmethystEspModule.v16 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        throw null;
                    }
lbl276:
                    // 1 sources

                    while (true) {
                        v6 = 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl162
                        throw null;
                    }
lbl280:
                    // 1 sources

                    throw null;
lbl282:
                    // 1 sources

                    while (true) {
                        AmethystEspModule.helper17(this).submit((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$drainScanQueue$0(), ()V)((AmethystEspModule)this));
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl287:
                    // 1 sources

                    while (true) {
                        v9 = var8_8;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl291:
                    // 1 sources

                    while (true) {
                        v10 = var5_7;
                        if ((v10 ^ v10 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl296:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl299:
                    // 1 sources

                    return;
lbl301:
                    // 1 sources

                    while (true) {
                        if (var9_9 != 0) ** GOTO lbl250
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl305:
                    // 1 sources

                    while (true) {
                        v2 = AmethystEspModule.helper5(var8_8).get();
                        if (var6_2 == var6_2) ** continue;
                        ** continue;
                        break;
                    }
lbl309:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl250
                        throw null;
                    }
lbl312:
                    // 1 sources

                    while (true) {
                        if (AmethystEspModule.helper5(this).compareAndSet((boolean)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), (boolean)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))) ** continue;
                        ** continue;
                        break;
                    }
lbl315:
                    // 1 sources

                    while (true) {
                        v11 = var5_7;
                        if (((v11 | v11 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) + 1 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                        ** continue;
                        break;
                    }
lbl319:
                    // 1 sources

                    while (true) {
                        if (var6_2 == var6_2) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl323:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl326:
                    // 1 sources

                    while (true) {
                        if ((var2_4 ^ var1_3 ^ -1073527874) == 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl330:
                    // 1 sources

                    while (true) {
                        v5 = var9_9;
                        v4 = 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl61
                        throw null;
                    }
lbl335:
                    // 1 sources

                    while (true) {
                        v12 = var8_8;
                        ** continue;
                        break;
                    }
lbl338:
                    // 1 sources

                    while (true) {
                        AmethystEspModule.v17 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        throw null;
                    }
lbl341:
                    // 1 sources

                    while (true) {
                        if (var9_9 == 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl345:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl348:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl351:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl354:
                    // 1 sources

                    while (true) {
                        v13 = var8_8;
                        AmethystEspModule.v18 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        throw null;
                    }
lbl358:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl361:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl364:
                    // 1 sources

                    while (true) {
                        v14 = var9_9;
                        AmethystEspModule.v19 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        throw null;
                    }
lbl368:
                    // 1 sources

                    while (true) {
                        if (var9_9 != 0) ** break;
                        ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl373:
                    // 1 sources

                    while (true) {
                        v6 = 0;
                        ** continue;
                        break;
                    }
lbl376:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl379:
                    // 1 sources

                    return;
lbl381:
                    // 1 sources

                    while (true) {
                        v15 = var9_9;
                        throw null;
                    }
lbl384:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl387:
                    // 1 sources

                    return;
lbl389:
                    // 1 sources

                    while (true) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl392:
                    // 1 sources

                    while (true) {
                        v16 = var5_7;
                        if (v16 - v16 == 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl397:
                    // 1 sources

                    while (true) {
                        v7 = var8_8.isActive();
                        v17 = var5_7;
                        if ((v17 ^ v17 ^ 1) != 0) ** continue;
                        ** continue;
                        break;
                    }
lbl402:
                    // 1 sources

                    throw null;
lbl404:
                    // 1 sources

                    while (true) {
                        v5 = var9_9;
                        v4 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
lbl409:
                    // 1 sources

                    while (true) {
                        if ((var4_6 - var3_5 - (1895044909 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                        throw null;
                    }
                }
                switch (v0 * (578892333 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (14456885 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                    case 24: {
                        ** continue;
                    }
                    case 37: {
                        ** continue;
                    }
                    case 19: {
                        ** continue;
                    }
                    case 13: {
                        ** continue;
                    }
                    case 32: {
                        ** continue;
                    }
                    case 4: {
                        ** continue;
                    }
                    case 6: {
                        ** continue;
                    }
                    case 16: 
                    case 21: {
                        ** continue;
                    }
                    case 33: {
                        ** continue;
                    }
                    case 22: {
                        ** continue;
                    }
                    case 36: {
                        ** continue;
                    }
                    case 12: {
                        ** continue;
                    }
                    case 5: {
                        ** continue;
                    }
                    case 20: {
                        ** continue;
                    }
                    case 30: {
                        ** continue;
                    }
                    case 3: 
                    case 15: {
                        ** continue;
                    }
                    case 26: {
                        ** continue;
                    }
                    case 0: {
                        ** continue;
                    }
                    case 35: {
                        ** continue;
                    }
                    case 25: {
                        ** continue;
                    }
                    case 7: {
                        ** continue;
                    }
                    case 34: {
                        ** continue;
                    }
                    case 1: 
                    case 29: {
                        ** continue;
                    }
                    case 14: {
                        ** continue;
                    }
                    case 23: {
                        ** continue;
                    }
                    case 17: {
                        ** continue;
                    }
                    case 8: {
                        ** continue;
                    }
                    case 27: {
                        ** continue;
                    }
                    case 18: {
                        ** continue;
                    }
                    case 31: {
                        ** continue;
                    }
                    case 10: {
                        ** continue;
                    }
                    case 28: {
                        ** continue;
                    }
                    case 11: {
                        ** continue;
                    }
                    case 2: 
                    case 9: {
                        ** continue;
                    }
                }
                throw null;
            }
            switch (v1 * (-1841133601 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1897133144 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                case 1: {
                    ** continue;
                }
                case 2: 
                case 7: {
                    ** continue;
                }
                case 6: {
                    ** continue;
                }
                case 5: {
                    ** continue;
                }
                case 4: {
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
        switch (v3 * (291215395 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (349813406 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
            case 8: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 6: 
            case 10: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 2: {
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
            case 7: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public void y(Object[] var1_1) {
        block35: {
            block36: {
                if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                }
                var12_2 = (int)System.nanoTime();
                var11_3 = var1_1;
                var10_4 = new int[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                var5_5 = System.identityHashCode(var10_4);
                var6_6 = var5_5 ^ (1532024555 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                var7_7 = System.identityHashCode(var10_4) ^ (1296826891 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                var8_8 = var7_7 + (-888286646 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                var9_9 = System.identityHashCode(var10_4) + (-1699320269 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                var4_10 = var1_1;
                var1_1 = (Color)var4_10[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                var2_11 = (Integer)var4_10[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                v0 = 162563304 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                break block35;
                while (true) {
                    v0 = 2131268397 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    break block35;
                    break;
                }
                throw new VerifyError(AmethystEspModule.stringPool34[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                while (true) {
                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                    }
                    v1(v2, v3, v4, v5);
                    var3_12 = v1;
                    ((Object[])ModuleHelper009.helper2((int)(-294024771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), null, null, (int)(708070181 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))[-1942430043 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-134981448 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1537275223 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = var3_12;
                    return;
                }
lbl32:
                // 1 sources

                while (true) {
                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                    }
                    v2 = var1_1.r;
                    v3 = var1_1.g;
                    v4 = var1_1.b;
                    if ((var8_8 - var7_7 - (-888286646 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        AmethystEspModule.v20 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        throw null;
                    }
                    v6 = -2100130606 ^ (139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                    v7 = (v6 >>> (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v6 << (139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) * (1187451585 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                    v5 = Math.min(var2_11, (v7 >>> (139217771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | v7 << (139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (-619726512 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                    v8 = var9_9;
                    if ((v8 ^ v8 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    AmethystEspModule.v21 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    throw null;
                }
                while (true) {
                    if (((var12_2 ^ (1044316583 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                        v0 = 8224019 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        break block35;
                    }
                    v0 = -862047105 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block35;
                    throw null;
                }
lbl62:
                // 1 sources

                while (true) {
                    v0 = 266380146 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    break block35;
                    break;
                }
lbl65:
                // 1 sources

                while (true) {
                    v0 = 636830404 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block35;
                    throw null;
                }
                while (true) {
                    v0 = 1223357403 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block35;
                    throw null;
                }
lbl73:
                // 2 sources

                while (true) {
                    if (v9 == 0) break block36;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    v0 = -226027649;
                    break block35;
                    break;
                }
lbl79:
                // 1 sources

                throw new VerifyError(AmethystEspModule.stringPool35[139217761 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
            }
            v0 = 1939006870 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            break block35;
lbl84:
            // 1 sources

            while (true) {
                v9 = 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                ** GOTO lbl73
                break;
            }
lbl87:
            // 1 sources

            while (true) {
                v10 = var9_9;
                if ((v10 ^ v10) == 0) ** continue;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl92:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
lbl95:
            // 1 sources

            while (true) {
                if (var11_3 == var11_3) ** continue;
                ** continue;
                break;
            }
lbl98:
            // 1 sources

            while (true) {
                v9 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) ** break;
                ** continue;
                throw null;
            }
        }
        switch (v0 * (259005487 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ 209066661) {
            case 1: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 4: 
            case 8: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Exception decompiling
     */
    public static /* synthetic */ void J() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [55[UNCONDITIONALDOLOOP]], but top level block is 109[SIMPLE_IF_TAKEN]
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
    public /* synthetic */ void lambda$enqueueFullScan$0() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 85[TRYBLOCK] [41 : 2771->2783)] java.lang.Throwable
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
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public /* synthetic */ void lambda$drainScanQueue$0() {
        class_638 class_6382;
        block36: {
            block37: {
                if ((opaqueSeed33 & 0) != 0) {
                }
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((opaqueSeed33 & 0) != 0) {
                }
                class_6382 = this.mc.field_1687;
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if (class_6382 != null) break block36;
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((opaqueSeed32 | 1) != 0) break block37;
            }
            this.state20.set((139217800 + opaqueSeed33 ^ opaqueSeed32) != 0);
            if ((opaqueSeed32 | 1) != 0) return;
            throw null;
        }
        try {
            block38: {
                do {
                    long[] lArray;
                    if ((opaqueSeed33 & 0) != 0) {
                    }
                    if ((lArray = (long[])this.state25.poll()) == null) break block38;
                    if ((opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    if (!this.isActive()) {
                        if ((opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        break block38;
                    }
                    int n = (int)lArray[139217800 + opaqueSeed33 ^ opaqueSeed32];
                    int n2 = (int)lArray[139217799 + opaqueSeed33 ^ opaqueSeed32];
                    if ((opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    int n3 = n2;
                    int n4 = n;
                    if ((opaqueSeed32 | 1) == 0) throw null;
                    if ((opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    if ((opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    if ((opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    this.state21.remove((long)n4 << (139217768 + opaqueSeed33 ^ opaqueSeed32) | (long)n3 & (0xC9BF434E10F0364EL ^ opaqueSeed34));
                    if ((opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    class_2818 class_28182 = class_6382.method_2935().method_12126(n, n2, (139217800 + opaqueSeed33 ^ opaqueSeed32) != 0);
                    if ((opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    if (class_28182 == null) continue;
                    this.U((class_1937)class_6382, class_28182);
                    if ((opaqueSeed32 | 1) != 0) continue;
                    throw null;
                } while ((opaqueSeed32 | 1) != 0);
                throw null;
            }
            this.state20.set((139217800 + opaqueSeed33 ^ opaqueSeed32) != 0);
            if ((opaqueSeed32 | 1) != 0) return;
        }
        catch (Exception exception) {
            try {
                char[] cArray = new char[139217764 + opaqueSeed33 ^ opaqueSeed32];
                if ((opaqueSeed32 | 1) == 0) throw null;
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                long l = (long)(-827414306 + opaqueSeed33 ^ opaqueSeed32 ^ state28) & (0xC9BF434E10F0364EL ^ opaqueSeed34) ^ (0x57883AF79045B5A4L ^ opaqueSeed34);
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217800 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139243070 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)-27179284 & 0xFFFFFFFFL) + (long)(139217799 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139192577 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217798 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139232809 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217797 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139201400 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & 0xFFFFFFFFL) + (long)(139217796 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139224236 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217795 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[5] = (char)(139193315 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)-27179284 & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217794 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139242085 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & 0xFFFF);
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217793 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217793 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139243847 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)8;
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217792 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139210465 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217791 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217791 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139246797 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217790 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139233189 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)-27179284 & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217789 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> 31;
                cArray[139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139229769 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217788 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> 31;
                cArray[139217788 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139227586 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217787 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> 31;
                cArray[139217787 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139245933 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217786 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217786 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139204551 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217785 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217785 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(0xA24E ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)16;
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217784 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139239784 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * -3372029247567499371L + ((long)-27179284 & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217783 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139199692 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217782 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(0xE9D3 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217781 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217781 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139231996 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)20;
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217780 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139197832 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * -3372029247567499371L + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217779 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217779 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139183779 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217778 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217778 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139242322 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)23;
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[23] = (char)(139216365 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217776 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217776 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139204216 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & 0xFFFF);
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217775 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217775 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139231430 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217774 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217774 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139224242 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217773 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217773 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139196488 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)28;
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217772 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(0x842 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217771 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217771 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139210033 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217770 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217770 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139194939 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217769 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217769 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139209572 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217768 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139214035 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217767 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217767 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139206575 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)-27179284 & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)(139217766 + opaqueSeed33 ^ opaqueSeed32);
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217766 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(139185827 + opaqueSeed33 ^ opaqueSeed32 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                l = l * (0x188B660D318D2624L ^ opaqueSeed34) + ((long)(-1372878308 + opaqueSeed33 ^ opaqueSeed32) & (0xC9BF434E10F0364EL ^ opaqueSeed34)) + (long)35;
                l ^= l >>> (139217769 + opaqueSeed33 ^ opaqueSeed32);
                cArray[139217765 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = (char)(0x54C2 ^ (int)l & (139211017 + opaqueSeed33 ^ opaqueSeed32));
                MeteorClient.LOG.error(new String(cArray), (Throwable)exception);
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state20.set((139217800 + opaqueSeed33 ^ opaqueSeed32) != 0);
            }
            catch (Throwable throwable) {
                if ((opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                this.state20.set((139217800 + opaqueSeed33 ^ opaqueSeed32) != 0);
                if ((opaqueSeed32 | 1) != 0) throw throwable;
                throw null;
            }
        }
        throw null;
        if ((opaqueSeed32 | 1) == 0) throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public static void w() {
        block25: {
            if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
            }
            var7 = (int)System.nanoTime();
            var6_1 = new int[139217782 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
            var1_2 = System.identityHashCode(var6_1);
            var2_3 = var1_2 ^ (1824826270 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var3_4 = System.identityHashCode(var6_1) ^ (-737329198 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            var4_5 = var3_4 + (-1803154650 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            var5_6 = System.identityHashCode(var6_1) + (1130233849 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
            if (var6_1 == var6_1) break block25;
            v0 = -413222931 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl53
        }
        if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
        }
        v0 = -1036481010 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl53
        throw null;
        while (true) {
            v0 = 898361676 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if (true) ** GOTO lbl53
            break;
        }
        block11: while (true) lbl-1000:
        // 3 sources

        {
            block26: {
                if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                }
                if ((v1 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) break block26;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                v0 = 325187350 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl53
            }
            v0 = 965368495 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl53
            throw null;
            while (true) {
                v0 = -1104013013 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl53
                throw null;
            }
            {
                v0 = -480296310 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl53
                throw null;
                {
                    v0 = 2076130079;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
lbl53:
                    // 9 sources

                    block15: while (true) {
                        switch (v0 * (-1907474711 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (382502082 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                            case 3: {
                                if (((var7 ^ (20049400 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) ** continue;
                                v0 = -634150840 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                continue block15;
                            }
                            case 2: 
                            case 6: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                }
                                v1 = 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl-1000
                                throw null;
                            }
                            case 7: {
                                var0_7 = AmethystEspModule.helper16();
                                ((Object[])ModuleHelper009.helper2((int)(945740348 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), null, null, (int)(1191330974 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))[1462685332 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ -1551259537 ^ (-1162316178 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = var0_7;
                                return;
                            }
                            case 4: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block14;
                                throw null;
                            }
                            case 8: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 5: {
                                throw null;
                            }
                            case 1: {
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block13;
                                throw null;
                            }
                            case 0: {
                                v1 = 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block11;
                                throw null;
                            }
                        }
                        break;
                    }
                }
            }
            break;
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void onRender2D(Render2DEvent var1_1) {
        block18: {
            block19: {
                block21: {
                    block17: {
                        block20: {
                            if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
                            }
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
lbl6:
                                // 1 sources

                                return;
                            }
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            }
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            var2_2 = var1_1.drawContext;
                            break block20;
                            while (true) {
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                }
                                if (var3_3.field_1772 != null) break block17;
                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl29
                                throw null;
                            }
lbl22:
                            // 1 sources

                            while (true) {
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                }
                                if (var3_3 != null) {
                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                    throw null;
                                }
lbl29:
                                // 3 sources

                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block18;
                                throw null;
                            }
lbl31:
                            // 2 sources

                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            break block18;
                            while (true) {
                                var3_3 = class_310.method_1551();
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                break block19;
                                break;
                            }
                        }
                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block21;
                        throw null;
lbl44:
                        // 1 sources

                        while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                            throw null;
                        }
                        break block18;
lbl47:
                        // 1 sources

                        while (true) {
                            if (AmethystEspModule.state31.isActive()) ** continue;
                            ** GOTO lbl31
                            break;
                        }
lbl50:
                        // 1 sources

                        while (true) {
                            var2_2.method_51433(var3_3.field_1772, var4_4, 139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32, 139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32, -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32, (boolean)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32));
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl44
                            throw null;
                        }
                    }
                    var5_5 = AmethystEspModule.state31.state5.size();
                    var4_4 = AmethystEspModule.stringPool45[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] + var5_5 + AmethystEspModule.stringPool46[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl58:
                    // 1 sources

                    throw null;
                }
                if (AmethystEspModule.state31 == null) ** GOTO lbl31
                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl62:
                // 1 sources

                throw null;
            }
            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl65:
            // 1 sources

            throw null;
        }
        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl68:
        // 1 sources

        throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void G(Object[] var1_1) {
        if ((AmethystEspModule.opaqueSeed32 ^ AmethystEspModule.opaqueSeed32) != 0) {
        }
        var19_2 = (int)System.nanoTime();
        var18_3 = var1_1;
        var17_4 = new int[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
        var12_5 = System.identityHashCode(var17_4);
        var13_6 = var12_5 ^ (607602190 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
        var14_7 = System.identityHashCode(var17_4) ^ (1586886180 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
        var15_8 = var14_7 + -1714097639;
        var16_9 = System.identityHashCode(var17_4) + (-1512643981 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
        var9_10 = var1_1;
        var1_1 = var9_10[0];
        var2_11 = (Integer)var9_10[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
        var3_12 = (Integer)var9_10[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
        var4_13 = (Integer)var9_10[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            throw null;
        }
        v0 = -972068364 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl159
        throw null;
        while (true) {
            block62: {
                block58: {
                    block63: {
                        block60: {
                            block61: {
                                block59: {
                                    block57: {
                                        block56: {
                                            if ((var16_9 | -1782269837 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (var16_9 & (-1782269837 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (var16_9 + -1745324267) != 0) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool47[139217789 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                throw null;
                                            }
                                            if (((var16_9 | -1229185613) + (var16_9 & (1997033173 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (var16_9 + (1997033173 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                    throw null;
                                                }
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool49[139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                                                throw null;
                                            }
                                            if (var7_18.method_26215()) break block57;
                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                throw null;
                                            }
                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                throw null;
                                            }
                                            v1 = var16_9;
                                            if ((v1 ^ v1 ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                    throw null;
                                                }
                                            } else {
                                                v2 = var16_9;
                                                if ((v2 & (v2 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                                                    if ((var16_9 + (-1982826216 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - var16_9 - (-1982826216 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw null;
                                                        throw null;
                                                    }
                                                    break block56;
                                                } else {
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    AmethystEspModule.v22 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                                    throw null;
                                                }
                                            }
                                            AmethystEspModule.v23 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                                            throw null;
                                        }
                                        if (var7_18.method_27852(class_2246.field_27161)) break block57;
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                            throw null;
                                        }
                                        break block58;
                                    }
                                    if ((System.identityHashCode(var18_3) ^ System.identityHashCode(var18_3)) == 0) break block59;
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    break block60;
                                }
                                if (((var16_9 | 1247263790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (var16_9 & (1247263790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (var16_9 + (1247263790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) {
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                        throw null;
                                    }
                                    AmethystEspModule.v24 ^= -1;
                                    throw null;
                                }
                                if (((var1_1.method_22336().method_22363(var6_17, 139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) - (139217796 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) * (var16_9 | 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (var13_6 ^ var12_5 ^ (607602190 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))) != 0) break block61;
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                break block62;
                            }
                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                throw null;
                            }
                            break block63;
                        }
                        AmethystEspModule.v25 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                        throw null;
                    }
                    var11_20 = 139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    var10_19 = var5_14;
                    v3 = var16_9;
                    if ((v3 ^ v3) == 0) {
                        var8_16 = (139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) * (var10_19 & (var11_20 ^ (-1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))) - (var10_19 ^ var11_20);
                        ((Object[])ModuleHelper009.helper2((int)(1806378201 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), null, null, (int)(1344224409 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)))[-1052348865 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1671039963 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ 660642350] = var8_16;
                        return;
                    }
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    AmethystEspModule.v26 ^= -1379585783 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    throw null;
                }
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) {
                    var8_15 = var5_14;
                    ((Object[])ModuleHelper009.helper2((int)(-703217165 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), null, null, (int)-1667822659))[-1531892571 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32 ^ (-1116288433 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-510743126 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)] = var8_15;
                    return;
                }
                throw null;
            }
            ++var5_14;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl-1000
            throw null;
        }
        while (true) {
            var5_14 = (var10_19 | var11_20) + (var10_19 & var11_20);
            if ((var17_4.length ^ (139217797 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                v4 = 526332693 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
            } else if (((var19_2 ^ (2111510853 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) {
                v4 = -439215105 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
            } else {
                v4 = 1075619402 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
            }
            switch (v4 * (-507606619 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (1713526285 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                case 2: {
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool48[139217777 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                    throw null;
                }
                case 0: 
                case 1: {
                    var6_17 = new class_2338(var2_11, var3_12, var5_14);
                    var7_18 = var1_1.method_8320(var6_17);
                    if (((var16_9 | 2094193955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) + (var16_9 & (2094193955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) - (var16_9 + (2094193955 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) ^ 1) != 0) ** continue;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw null;
                    throw null;
                }
            }
            throw null;
        }
        while (true) {
            block64: {
                if (((var19_2 ^ (-1026182994 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) & (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) == 0) break block64;
                v0 = -1522670198 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl159
            }
            v0 = -690100087;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl159
            throw null;
        }
        {
            v0 = -1336565867 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl159
            throw null;
            {
                v0 = 1666772446 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl159
                throw null;
                {
                    v0 = -1246993249;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
lbl159:
                    // 7 sources

                    switch (v0 * (-819368533 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-1824398015 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
                        case 0: {
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) throw new VerifyError(AmethystEspModule.stringPool50[139217757 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                            throw null;
                        }
                        case 4: {
                            throw new VerifyError(AmethystEspModule.stringPool51[139217786 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32]);
                        }
                        case 5: {
                            if ((var15_8 - var14_7 - (-1885323921 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) != 0) ** continue;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block16;
                            throw null;
                        }
                        case 1: 
                        case 2: {
                            if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                            }
                            var11_20 = 1;
                            var10_19 = var4_13;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                            throw null;
                        }
                        case 3: {
                            v5 = var16_9;
                            if ((v5 ^ v5) == 0) continue block15;
                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) continue block14;
                            throw null;
                        }
                    }
                }
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void onTick(TickEvent.Post var1_1) {
        block93: {
            block82: {
                block105: {
                    block106: {
                        block112: {
                            block107: {
                                block108: {
                                    block109: {
                                        block84: {
                                            block81: {
                                                block83: {
                                                    block80: {
                                                        block73: {
                                                            block104: {
                                                                block67: {
                                                                    block65: {
                                                                        block103: {
                                                                            block89: {
                                                                                block79: {
                                                                                    block88: {
                                                                                        block95: {
                                                                                            block100: {
                                                                                                block102: {
                                                                                                    block101: {
                                                                                                        block99: {
                                                                                                            block78: {
                                                                                                                block98: {
                                                                                                                    block96: {
                                                                                                                        block77: {
                                                                                                                            block94: {
                                                                                                                                block97: {
                                                                                                                                    block75: {
                                                                                                                                        block76: {
                                                                                                                                            block74: {
                                                                                                                                                block66: {
                                                                                                                                                    block87: {
                                                                                                                                                        if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                                                                                                                                        }
                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block87;
                                                                                                                                                        throw null;
lbl6:
                                                                                                                                                        // 1 sources

                                                                                                                                                        while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        break block88;
lbl9:
                                                                                                                                                        // 1 sources

                                                                                                                                                        while (this.mc.field_1724 != null) {
                                                                                                                                                            break block65;
                                                                                                                                                        }
                                                                                                                                                        break block89;
lbl12:
                                                                                                                                                        // 1 sources

                                                                                                                                                        while (true) {
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                                                                                                                                            }
                                                                                                                                                            return;
                                                                                                                                                        }
lbl17:
                                                                                                                                                        // 1 sources

                                                                                                                                                        while (true) {
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block66;
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        while (true) {
                                                                                                                                                            var4_4 = -var2_2;
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block67;
                                                                                                                                                            throw null;
                                                                                                                                                        }
lbl24:
                                                                                                                                                        // 2 sources

                                                                                                                                                        while (true) {
                                                                                                                                                            block71: {
                                                                                                                                                                block72: {
                                                                                                                                                                    block70: {
                                                                                                                                                                        block92: {
                                                                                                                                                                            block91: {
                                                                                                                                                                                block69: {
                                                                                                                                                                                    block90: {
                                                                                                                                                                                        block68: {
                                                                                                                                                                                            var6_6 = this;
                                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block90;
                                                                                                                                                                                            throw null;
                                                                                                                                                                                            while (true) {
                                                                                                                                                                                                if (!var6_6.state25.isEmpty()) break block68;
                                                                                                                                                                                                break block69;
                                                                                                                                                                                                break;
                                                                                                                                                                                            }
                                                                                                                                                                                            while (true) {
                                                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block70;
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
lbl34:
                                                                                                                                                                                            // 1 sources

                                                                                                                                                                                            while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
                                                                                                                                                                                            break block91;
                                                                                                                                                                                        }
                                                                                                                                                                                        if (var6_6.state20.compareAndSet((boolean)(139217800 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32), (boolean)(139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32))) break block92;
                                                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                            throw null;
                                                                                                                                                                                        }
                                                                                                                                                                                        break block71;
                                                                                                                                                                                    }
                                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl34
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
lbl46:
                                                                                                                                                                                // 3 sources

                                                                                                                                                                                while (true) {
                                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                                                                                                                                                                                    }
                                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block71;
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
lbl52:
                                                                                                                                                                                // 1 sources

                                                                                                                                                                                while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                break block71;
                                                                                                                                                                                while (true) {
                                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                                    }
                                                                                                                                                                                    if (!v0) ** GOTO lbl46
                                                                                                                                                                                    break block72;
                                                                                                                                                                                    break;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v0 = var6_6.isActive();
                                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        var6_6.state19.submit((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$drainScanQueue$0(), ()V)((AmethystEspModule)var6_6));
                                                                                                                                                                        ** GOTO lbl52
                                                                                                                                                                    }
                                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                                    throw null;
                                                                                                                                                                    while (true) {
                                                                                                                                                                        if (!var6_6.state20.get()) ** break;
                                                                                                                                                                        ** continue;
                                                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block73;
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        while (true) {
                                                                                                                                                            var3_3 = this.mc.field_1724.method_31476();
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        while (true) {
                                                                                                                                                            ++var4_4;
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block67;
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        while (true) {
                                                                                                                                                            ++this.state22;
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            if (this.state22 % (139217790 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) != 0) ** GOTO lbl24
                                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl6
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    break block93;
                                                                                                                                                }
                                                                                                                                                var8_8 = var3_3.field_9180 + var5_5;
                                                                                                                                                var7_7 = var3_3.field_9181 + var4_4;
                                                                                                                                                var6_6 = this;
                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block94;
                                                                                                                                                throw null;
lbl110:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block74;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl113:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block75;
                                                                                                                                                    throw null;
                                                                                                                                                }
lbl116:
                                                                                                                                                // 1 sources

                                                                                                                                                while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break block95;
lbl119:
                                                                                                                                                // 1 sources

                                                                                                                                                while (true) {
                                                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    break block76;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v1[0] = var7_7;
                                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            break block96;
                                                                                                                                        }
                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                            throw null;
lbl131:
                                                                                                                                            // 1 sources

                                                                                                                                            while (true) {
                                                                                                                                                v1[139217799 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32] = var8_8;
                                                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                break block77;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        if (!var6_6.state21.add(var9_10)) break block95;
                                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        break block97;
                                                                                                                                    }
                                                                                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl142:
                                                                                                                                    // 1 sources

                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                v1 = new long[139217798 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                                                                                                                                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl146:
                                                                                                                                // 1 sources

                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            break block98;
                                                                                                                        }
                                                                                                                        var6_6.state25.offer(v1);
                                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl116
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl157:
                                                                                                                    // 1 sources

                                                                                                                    throw null;
                                                                                                                }
                                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block99;
                                                                                                                throw null;
lbl161:
                                                                                                                // 1 sources

                                                                                                                while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                break block100;
lbl164:
                                                                                                                // 1 sources

                                                                                                                while (true) {
                                                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block78;
                                                                                                                    throw null;
                                                                                                                }
lbl167:
                                                                                                                // 1 sources

                                                                                                                while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                break block101;
                                                                                                            }
                                                                                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                                throw null;
                                                                                                            }
                                                                                                            break block102;
                                                                                                        }
                                                                                                        var13_13 = var8_8;
                                                                                                        var12_12 = var7_7;
                                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl167
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl181:
                                                                                                    // 1 sources

                                                                                                    throw null;
lbl182:
                                                                                                    // 1 sources

                                                                                                    while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ** GOTO lbl161
                                                                                                }
                                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl182
                                                                                                throw null;
                                                                                            }
                                                                                            var9_10 = (long)var12_12 << (139217768 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) | (long)var13_13 & (-3909331948963613106L ^ AmethystEspModule.opaqueSeed34);
                                                                                            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl191:
                                                                                            // 1 sources

                                                                                            throw null;
                                                                                        }
                                                                                        if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                                            throw null;
lbl195:
                                                                                            // 2 sources

                                                                                            while (true) {
                                                                                                if (var5_5 > var2_2) ** continue;
                                                                                                break block79;
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        break block103;
                                                                                    }
                                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl9
                                                                                    throw null;
                                                                                }
                                                                                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl204:
                                                                                // 1 sources

                                                                                throw null;
                                                                            }
lbl206:
                                                                            // 2 sources

                                                                            return;
lbl208:
                                                                            // 1 sources

                                                                            while (true) {
                                                                                var2_2 = (Integer)this.state29.get();
                                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                                                throw null;
                                                                            }
                                                                        }
                                                                        ++var5_5;
                                                                        ** GOTO lbl195
                                                                    }
                                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                                        throw null;
lbl218:
                                                                        // 1 sources

                                                                        while (true) {
                                                                            var5_5 = -var2_2;
                                                                            ** continue;
                                                                            break;
                                                                        }
                                                                    }
                                                                    break block104;
                                                                }
                                                                if (var4_4 <= var2_2) ** break;
                                                                ** while (true)
                                                                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl226:
                                                                // 1 sources

                                                                throw null;
                                                            }
                                                            ** while (this.mc.field_1687 != null)
lbl229:
                                                            // 1 sources

                                                            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl230:
                                                            // 1 sources

                                                            throw null;
                                                        }
                                                        var6_6 = this;
                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block105;
                                                        throw null;
                                                        while (true) {
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block80;
                                                            throw null;
                                                        }
                                                        while (true) {
                                                            if (var6_6.mc.field_1724 != null) break block81;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block82;
                                                            throw null;
                                                        }
lbl242:
                                                        // 2 sources

                                                        while (true) {
                                                            if (!var9_11.hasNext()) break block83;
                                                            break block84;
                                                            break;
                                                        }
                                                    }
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block106;
                                                    throw null;
lbl248:
                                                    // 1 sources

                                                    while (true) {
                                                        var9_11 = List.copyOf(var6_6.state5.keySet()).iterator();
                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl242
                                                        throw null;
                                                    }
                                                }
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block82;
                                                throw null;
lbl255:
                                                // 1 sources

                                                while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                    throw null;
                                                }
                                                break block107;
lbl258:
                                                // 1 sources

                                                while ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                    throw null;
                                                }
                                                ** GOTO lbl255
                                            }
                                            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                throw null;
                                            }
                                            break block108;
                                        }
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block109;
                                        throw null;
lbl268:
                                        // 2 sources

                                        while (true) {
                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                            throw null;
                                        }
lbl271:
                                        // 1 sources

                                        while (true) {
                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                            throw null;
                                        }
lbl274:
                                        // 1 sources

                                        while (true) {
                                            block85: {
                                                block110: {
                                                    block111: {
                                                        block86: {
                                                            var13_13 = var10_14.field_9180;
                                                            var12_12 = var10_14.field_9181;
                                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block110;
                                                            throw null;
lbl279:
                                                            // 1 sources

                                                            while (var14_15 == null) {
                                                                break block85;
                                                            }
                                                            break block111;
                                                            while (true) {
                                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) break block86;
                                                                throw null;
                                                            }
lbl285:
                                                            // 1 sources

                                                            while (true) {
                                                                continue;
                                                                break;
                                                            }
                                                        }
                                                        var14_15 = AmethystEspModule.state31;
                                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl279
                                                        throw null;
                                                    }
                                                    var15_16 = new class_1923(var12_12, var13_13);
                                                    ** continue;
                                                    var14_15.state5.remove(var15_16);
                                                    var14_15.state11.remove(var15_16);
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                                        throw null;
                                                    }
                                                    break block85;
                                                }
                                                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                                throw null;
                                            }
                                            if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl268
                                            throw null;
                                        }
                                    }
                                    var10_14 = (class_1923)var9_11.next();
                                    ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl312:
                                    // 1 sources

                                    throw null;
                                }
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
                                }
                                var7_7 = (Integer)var6_6.state29.get() + (139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32);
                                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                                    throw null;
lbl319:
                                    // 1 sources

                                    while (true) {
                                        if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                                        throw null;
                                    }
                                }
                                break block112;
                            }
                            if (Math.max(Math.abs(var10_14.field_9181 - var8_9.field_9181), Math.abs(var10_14.field_9180 - var8_9.field_9180)) > var7_7) ** break;
                            ** while (true)
                            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl327:
                            // 1 sources

                            throw null;
                        }
                        var8_9 = var6_6.mc.field_1724.method_31476();
                        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl331:
                        // 1 sources

                        throw null;
                    }
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** GOTO lbl258
                    throw null;
                }
                ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl337:
                // 1 sources

                throw null;
            }
            ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl340:
            // 1 sources

            throw null;
lbl341:
            // 1 sources

            while (true) {
                if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                throw null;
            }
        }
        ** while ((AmethystEspModule.opaqueSeed32 | 1) != 0)
lbl346:
        // 1 sources

        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public static Object[] helper19() {
        block16: {
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            }
            if ((var0 = (Object[])AmethystEspModule.helper10().get()) == null) {
                if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                    throw null;
                }
            } else {
                while (true) {
                    if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
                    }
                    v0 = 1419273650 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
                    if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                        throw null;
                    }
                    break block16;
                    break;
                }
            }
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
            }
            v0 = -1986842305 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32;
            if ((AmethystEspModule.opaqueSeed32 | 1) == 0) {
                throw null;
lbl22:
                // 1 sources

                while (true) {
                    var0 = new Object[139217794 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32];
                    AmethystEspModule.helper10().set(var0);
                    if ((AmethystEspModule.opaqueSeed32 | 1) != 0) ** continue;
                    throw null;
                }
lbl27:
                // 1 sources

                return var0;
            }
        }
        if ((AmethystEspModule.opaqueSeed33 & 0) != 0) {
        }
        switch (v0 * (810784973 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32) ^ (-388470219 + AmethystEspModule.opaqueSeed33 ^ AmethystEspModule.opaqueSeed32)) {
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
        }
        throw null;
    }

    private static /* synthetic */ int $jdfd9960e(int n) {
        return (n ^ 0xFE3989D1) + 1486753759;
    }

    private static /* synthetic */ int $j26dd4967(int n) {
        return (n ^ 0x3955648B) + -6040256;
    }

    private static /* synthetic */ String[] initStringPool20() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool21() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool22() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool23() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool24() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool25() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool26() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool27() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool28() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool29() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool30() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool31() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool32() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool33() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool34() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool35() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool36() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool37() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool38() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool39() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool40() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool41() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool42() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool43() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool44() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool45() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool46() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool47() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool48() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool49() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool50() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool51() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool52() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool53() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool54() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool55() {
        return new String[]{"hardMode", "\u00a7d[Amethyst ESP] \u00a7f", "ac.threshold", " geodes", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool56() {
        return new String[]{"hardMode", "\u00a7d[Amethyst ESP] \u00a7f", "ac.threshold", " geodes", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool57() {
        return new String[]{"hardMode", "\u00a7d[Amethyst ESP] \u00a7f", "ac.threshold", " geodes", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool58() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool59() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool60() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool61() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool62() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool63() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool64() {
        return new String[]{"hardMode", "\u00a7d[Amethyst ESP] \u00a7f", "ac.threshold", " geodes", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool65() {
        return new String[]{"hardMode", "\u00a7d[Amethyst ESP] \u00a7f", "ac.threshold", " geodes", "minSuspicion"};
    }

    private static /* synthetic */ String[] initStringPool66() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool67() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool68() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool69() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }

    private static /* synthetic */ String[] initStringPool70() {
        return new String[]{"Inconsistent flow at 39761", "Inconsistent flow at 11927", "Inconsistent flow at 31580", "Inconsistent flow at 35640", "Inconsistent flow at 57129", "Inconsistent flow at 23619", "Inconsistent flow at 30547", "Inconsistent flow at 22477", "Inconsistent flow at 15832", "Inconsistent flow at 37528", "Inconsistent flow at 14255", "Inconsistent flow at 50486", "Inconsistent flow at 43889", "Inconsistent flow at 46789", "Inconsistent flow at 32973", "Inconsistent flow at 54543", "Inconsistent flow at 27615", "Inconsistent flow at 40184", "Inconsistent flow at 1735", "Inconsistent flow at 39497", "Inconsistent flow at 52393", "Inconsistent flow at 27234", "Inconsistent flow at 54492", "Inconsistent flow at 64663", "Inconsistent flow at 11276", "Inconsistent flow at 63076", "Inconsistent flow at 24672", "Inconsistent flow at 43075", "Inconsistent flow at 30884", "Inconsistent flow at 21752", "Inconsistent flow at 1094", "Inconsistent flow at 19692", "Inconsistent flow at 5590", "Inconsistent flow at 41207", "Inconsistent flow at 16857", "Inconsistent flow at 14118", "Inconsistent flow at 59849", "Inconsistent flow at 42419", "Inconsistent flow at 14415", "Inconsistent flow at 44841", "Inconsistent flow at 10595", "Inconsistent flow at 24545", "Inconsistent flow at 21351", "Inconsistent flow at 10896", "Inconsistent flow at 5966", "Inconsistent flow at 28108"};
    }
}
