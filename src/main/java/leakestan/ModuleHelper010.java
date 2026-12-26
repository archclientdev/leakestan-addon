/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2680
 *  net.minecraft.class_2741
 *  net.minecraft.class_2769
 */
package leakestan;

import leakestan.BaseFinderModule;
import leakestan.ModuleHelper014;
import leakestan.RecordData001;
import leakestan.StorageEspModule;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;

/*
 * Exception performing whole class analysis ignored.
 */
public class ModuleHelper010 {
    public static /* synthetic */ int opaqueSeedJ;
    public static /* synthetic */ int opaqueSeedK;

    /*
     * Enabled aggressive block sorting
     */
    public static void helper1(BaseFinderModule baseFinderModule, ModuleHelper014 moduleHelper014, class_2680 class_26802, class_2338 class_23382, boolean bl) {
        block17: {
            block18: {
                block15: {
                    class_2248 class_22482;
                    block16: {
                        block13: {
                            block14: {
                                block10: {
                                    block12: {
                                        block11: {
                                            block9: {
                                                class_22482 = class_26802.method_26204();
                                                if (!((Boolean)baseFinderModule.state56.get()).booleanValue() || class_22482 != class_2246.field_9993 || !class_26802.method_28498((class_2769)class_2741.field_12517)) break block9;
                                                if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12517) != 25 && baseFinderModule.C(class_23382, class_2350.field_11036, class_2246.field_10382)) {
                                                    ++moduleHelper014.state4;
                                                    return;
                                                }
                                                break block10;
                                            }
                                            if (!((Boolean)baseFinderModule.state5.get()).booleanValue() || class_22482 != class_2246.field_28675 || !class_26802.method_28498((class_2769)class_2741.field_12517)) break block11;
                                            if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12517) != 25 && baseFinderModule.k(class_23382, class_2350.field_11033)) {
                                                ++moduleHelper014.state4;
                                                return;
                                            }
                                            break block12;
                                        }
                                        if (((Boolean)baseFinderModule.state32.get()).booleanValue() && class_22482 == class_2246.field_10597) {
                                            baseFinderModule.s(moduleHelper014, class_26802, class_23382);
                                            return;
                                        }
                                        if (!((Boolean)baseFinderModule.state69.get()).booleanValue() || bl) break block13;
                                        break block14;
                                    }
                                    ++moduleHelper014.state3;
                                    return;
                                }
                                ++moduleHelper014.state3;
                                return;
                            }
                            if (class_22482 == class_2246.field_27161) {
                                ++moduleHelper014.state3;
                                return;
                            }
                            if (BaseFinderModule.q(class_22482)) {
                                ++moduleHelper014.state4;
                                return;
                            }
                        }
                        if (((Boolean)baseFinderModule.state42.get()).booleanValue() && class_22482 == class_2246.field_10211 && class_26802.method_28498((class_2769)class_2741.field_12549)) break block15;
                        if (!((Boolean)baseFinderModule.state76.get()).booleanValue() || class_22482 != class_2246.field_10302 || !class_26802.method_28498((class_2769)class_2741.field_12556)) break block16;
                        if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12556) != 2) {
                            ++moduleHelper014.state4;
                            return;
                        }
                        break block17;
                    }
                    if ((Boolean)baseFinderModule.state40.get() == false) return;
                    if (class_22482 != class_2246.field_20421) return;
                    if (!class_26802.method_28498((class_2769)class_2741.field_20432)) return;
                    if ((Integer)class_26802.method_11654((class_2769)class_2741.field_20432) != 5) {
                        ++moduleHelper014.state4;
                        return;
                    }
                    break block18;
                }
                if (baseFinderModule.C(class_23382, class_2350.field_11036, class_2246.field_10211)) return;
                if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12549) == 1) {
                    ++moduleHelper014.state3;
                    return;
                }
                ++moduleHelper014.state4;
                return;
            }
            ++moduleHelper014.state3;
            return;
        }
        ++moduleHelper014.state3;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        opaqueSeedK = ModuleHelper010.opaqueGate();
        opaqueSeedJ = -314980660 + StorageEspModule.state3 ^ -1121995083 * RecordData001.state2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static /* synthetic */ int opaqueGate() {
        long l = -1443473011983610761L;
        for (int i = 0; i < 16; l ^= l >>> 29, ++i) {
            l = l * 2277069287L + (long)i;
        }
        int n = (int)l;
        int n2 = (int)(l >>> 32);
        int n3 = n * 1343826819 ^ n2 + 1046738675;
        n3 = (n * n + n & 1) != 0 ? (n3 -= 7) : ((n2 * n2 + n2 & 1) != 0 ? (n3 += 999) : (n3 ^= n));
        try {
            return (ModuleHelper010.class.getDeclaredMethods().length ^ ModuleHelper010.class.getDeclaredFields().length) * 1343826819 ^ n3;
        }
        catch (Throwable throwable) {
            return n3;
        }
    }
}
