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
import leakestan.render.MarkerRenderData;
import leakestan.render.MarkerDistanceRenderer;
import leakestan.render.TeleportMarkerRenderer;
import meteordevelopment.orbit.listeners.LambdaListener;

public class LeakestanAddon$lIlliIlii
implements LambdaListener.Factory {
    public static /* synthetic */ int $g;
    public static int Qb0qmL86yX;
    public transient int FCAMIzOIFc = 2081505964;
    private static String F;

    /*
     * Recovered potentially malformed switches.  Disable with '--allowmalformedswitch false'
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public LeakestanAddon$lIlliIlii() {
        var1_1 = IliIlllilIi.p();
        var4_2 = 817425371 ^ 2064084106;
        super();
        ** GOTO lbl13
lbl5:
        // 2 sources

        while (true) {
            v0 = 746501482;
            if (var1_1 != null) {
                leakestan.obf.StringDecryptor001.C(new leakestan.obf.StringDecryptor001[3]);
            } else {
                var4_2 = v0 ^ var4_2;
                if (var1_1 == null) {
                    return;
                }
lbl13:
                // 3 sources

                v0 = LeakestanAddon$lIlliIlii.zowayotdxzvetrbx(var4_2, 367326001);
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
                this.FCAMIzOIFc = 2081505964 ^ LeakestanAddon$lIlliIlii.Qb0qmL86yX;
                block8: while (true) {
                    switch ((leakestan.obf.StringDecryptor001.O(var4_2) + 1205324600 - 1446507691 - 1015755956 ^ 686014451) - 1527166343 - 206287203) {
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
        leakestan.obf.StringDecryptor001[] iliIlllilIiArray = IliIlllilIi.p();
        int n = 2085383099;
        do {
            n = n ^ (0x424F4054 ^ 0x2F63727E);
        } while (iliIlllilIiArray != null);
        int n2 = n;
        n2 = 0x1EF2A3B4 ^ n2;
        do {
            objectArray = new Object[2];
        } while (iliIlllilIiArray != null);
        objectArray[0] = clazz;
        objectArray[1] = MethodHandles.lookup();
        return (MethodHandles.Lookup)method.invoke(null, objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        if (LeakestanAddon$lIlliIlii.j() != null) {
            LeakestanAddon$lIlliIlii.E("IbvLJb");
        }
        Qb0qmL86yX = 0;
        int n = 0x67114194 ^ (0x11A4B72F ^ Integer.parseInt("1810280118"));
        int n2 = new Random(3072745574584681665L).nextInt();
        Qb0qmL86yX = 0xCD50222B ^ n2;
        n = 0x49F94FD1 ^ n;
        $g = 579109395 * IilliliilIIi.lIIlIliIIlIl ^ -677501896 + IiIlliIliiIl.liiliiliiiliil;
    }

    /*
     * Handled impossible loop by duplicating code
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ void $p() {
        int n;
        int n2;
        block3: {
            leakestan.obf.StringDecryptor001[] iliIlllilIiArray;
            block2: {
                iliIlllilIiArray = IliIlllilIi.p();
                n2 = 2056653620;
                if (iliIlllilIiArray == null) break block2;
                n = n2;
                n2 = 0xCDC9A20 ^ n;
                if (iliIlllilIiArray == null) break block3;
            }
            do {
                int n3 = n2 ^ (0x42FE5B86 ^ 0x537230D2);
                n = n2;
                n2 = 0xCDC9A20 ^ n;
            } while (iliIlllilIiArray != null);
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

