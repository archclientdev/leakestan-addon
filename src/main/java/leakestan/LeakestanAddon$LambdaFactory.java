/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  meteordevelopment.orbit.listeners.LambdaListener$Factory
 */
package leakestan;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Random;
import leakestan.MarkerDistanceRenderer;
import leakestan.MarkerRenderData;
import leakestan.TeleportMarkerRenderer;
import leakestan.internal.ControlFlowGates;
import leakestan.internal.PoolBootstrap;
import meteordevelopment.orbit.listeners.LambdaListener;

public class LeakestanAddon$LambdaFactory
implements LambdaListener.Factory {
    public static /* synthetic */ int opaqueSeedJ;
    public static int state1;
    public transient int FCAMIzOIFc = 2081505964;
    private static String F;

    /*
     * Recovered potentially malformed switches.  Disable with '--allowmalformedswitch false'
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public LeakestanAddon$LambdaFactory() {
        var1_1 = TeleportMarkerRenderer.slotsArray1();
        var4_2 = 817425371 ^ 2064084106;
        super();
        ** GOTO lbl13
lbl5:
        // 2 sources

        while (true) {
            v0 = 746501482;
            if (var1_1 != null) {
                PoolBootstrap.register(new PoolBootstrap[3]);
            } else {
                var4_2 = v0 ^ var4_2;
                if (var1_1 == null) {
                    return;
                }
lbl13:
                // 3 sources

                v0 = LeakestanAddon$LambdaFactory.zowayotdxzvetrbx(var4_2, 367326001);
            }
            var4_2 = v0;
            v1 = 634290884;
            if (var1_1 == null) ** GOTO lbl23
            ** GOTO lbl24
            break;
        }
        {
            var4_2 = v1 ^ var4_2;
            if (var1_1 == null) ** GOTO lbl5
            block7: while (true) {
                v1 = 2058804924;
                if (var1_1 == null) continue block6;
lbl23:
                // 2 sources

                v2 = v1 ^ (275994642 ^ Integer.parseInt("1810280118"));
lbl24:
                // 2 sources

                var4_2 = v1;
                this.FCAMIzOIFc = 2081505964 ^ LeakestanAddon$LambdaFactory.state1;
                block8: while (true) {
                    switch ((ControlFlowGates.O(var4_2) + 1205324600 - 1446507691 - 1015755956 ^ 686014451) - 1527166343 - 206287203) {
                        case -1288693547: {
                            continue block8;
                        }
                        case -926517147: {
                            ** continue;
                        }
                        case 733169695: {
                            continue block7;
                        }
                    }
                    break;
                }
                break;
            }
        }
        throw new IOException();
    }

    /*
     * Enabled aggressive block sorting
     */
    public MethodHandles.Lookup create(Method method, Class clazz) throws InvocationTargetException, IllegalAccessException {
        Object[] objectArray;
        PoolBootstrap[] poolBootstrapArray = TeleportMarkerRenderer.slotsArray1();
        int n = 2085383099;
        do {
            n = n ^ (0x424F4054 ^ 0x2F63727E);
        } while (poolBootstrapArray != null);
        int n2 = n;
        n2 = 0x1EF2A3B4 ^ n2;
        do {
            objectArray = new Object[2];
        } while (poolBootstrapArray != null);
        objectArray[0] = clazz;
        objectArray[1] = MethodHandles.lookup();
        return (MethodHandles.Lookup)method.invoke(null, objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        if (LeakestanAddon$LambdaFactory.j() != null) {
            LeakestanAddon$LambdaFactory.E("IbvLJb");
        }
        state1 = 0;
        int n = 0x67114194 ^ (0x11A4B72F ^ Integer.parseInt("1810280118"));
        int n2 = new Random(3072745574584681665L).nextInt();
        state1 = 0xCD50222B ^ n2;
        n = 0x49F94FD1 ^ n;
        opaqueSeedJ = 579109395 * MarkerDistanceRenderer.state5 ^ -677501896 + MarkerRenderData.state6;
    }

    /*
     * Handled impossible loop by duplicating code
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ void bootstrapHook() {
        int n;
        int n2;
        block3: {
            PoolBootstrap[] poolBootstrapArray;
            block2: {
                poolBootstrapArray = TeleportMarkerRenderer.slotsArray1();
                n2 = 2056653620;
                if (poolBootstrapArray == null) break block2;
                n = n2;
                n2 = 0xCDC9A20 ^ n;
                if (poolBootstrapArray == null) break block3;
            }
            do {
                int n3 = n2 ^ (0x42FE5B86 ^ 0x537230D2);
                n = n2;
                n2 = 0xCDC9A20 ^ n;
            } while (poolBootstrapArray != null);
        }
        n = n2;
    }

    public static int zowayotdxzvetrbx(int n, int n2) {
        return n ^ n2;
    }

    public static void E(String string) {
        F = string;
    }

    public static String j() {
        return F;
    }
}
