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
package leakestan.modules;

import leakestan.modules.BaseFinderModule;
import leakestan.modules.StorageEspModule;
import leakestan.modules.RecordData001;
import leakestan.modules.ModuleHelper014;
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
    public static /* synthetic */ int $g;
    public static /* synthetic */ int $hk;

    /*
     * Enabled aggressive block sorting
     */
    public static void lIliIiIll(IiIlliIliiIl iiIlliIliiIl, liiiIIllIl liiiIIllIl2, class_2680 class_26802, class_2338 class_23382, boolean bl) {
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
                                                if (!((Boolean)iiIlliIliiIl.liiiiiiiiiii.get()).booleanValue() || class_22482 != class_2246.field_9993 || !class_26802.method_28498((class_2769)class_2741.field_12517)) break block9;
                                                if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12517) != 25 && iiIlliIliiIl.C(class_23382, class_2350.field_11036, class_2246.field_10382)) {
                                                    ++liiiIIllIl2.IIiiillIiiil;
                                                    return;
                                                }
                                                break block10;
                                            }
                                            if (!((Boolean)iiIlliIliiIl.IIIIIIllIIIIIl.get()).booleanValue() || class_22482 != class_2246.field_28675 || !class_26802.method_28498((class_2769)class_2741.field_12517)) break block11;
                                            if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12517) != 25 && iiIlliIliiIl.k(class_23382, class_2350.field_11033)) {
                                                ++liiiIIllIl2.IIiiillIiiil;
                                                return;
                                            }
                                            break block12;
                                        }
                                        if (((Boolean)iiIlliIliiIl.iIIIIIlIlIIIIl.get()).booleanValue() && class_22482 == class_2246.field_10597) {
                                            iiIlliIliiIl.s(liiiIIllIl2, class_26802, class_23382);
                                            return;
                                        }
                                        if (!((Boolean)iiIlliIliiIl.llIIIIlilIIIIl.get()).booleanValue() || bl) break block13;
                                        break block14;
                                    }
                                    ++liiiIIllIl2.liliiliiliil;
                                    return;
                                }
                                ++liiiIIllIl2.liliiliiliil;
                                return;
                            }
                            if (class_22482 == class_2246.field_27161) {
                                ++liiiIIllIl2.liliiliiliil;
                                return;
                            }
                            if (IiIlliIliiIl.q(class_22482)) {
                                ++liiiIIllIl2.IIiiillIiiil;
                                return;
                            }
                        }
                        if (((Boolean)iiIlliIliiIl.IiIIIIlliIIIIl.get()).booleanValue() && class_22482 == class_2246.field_10211 && class_26802.method_28498((class_2769)class_2741.field_12549)) break block15;
                        if (!((Boolean)iiIlliIliiIl.iiIIIIlIIlIIIl.get()).booleanValue() || class_22482 != class_2246.field_10302 || !class_26802.method_28498((class_2769)class_2741.field_12556)) break block16;
                        if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12556) != 2) {
                            ++liiiIIllIl2.IIiiillIiiil;
                            return;
                        }
                        break block17;
                    }
                    if ((Boolean)iiIlliIliiIl.lIlIIIliIlIIIl.get() == false) return;
                    if (class_22482 != class_2246.field_20421) return;
                    if (!class_26802.method_28498((class_2769)class_2741.field_20432)) return;
                    if ((Integer)class_26802.method_11654((class_2769)class_2741.field_20432) != 5) {
                        ++liiiIIllIl2.IIiiillIiiil;
                        return;
                    }
                    break block18;
                }
                if (iiIlliIliiIl.C(class_23382, class_2350.field_11036, class_2246.field_10211)) return;
                if ((Integer)class_26802.method_11654((class_2769)class_2741.field_12549) == 1) {
                    ++liiiIIllIl2.liliiliiliil;
                    return;
                }
                ++liiiIIllIl2.IIiiillIiiil;
                return;
            }
            ++liiiIIllIl2.liliiliiliil;
            return;
        }
        ++liiiIIllIl2.liliiliiliil;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        $hk = ModuleHelper010.$h();
        $g = -314980660 + Iiilliiliiil.llliIllilliIll ^ -1121995083 * Iilllilliill.ililiIlIiiliIl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static /* synthetic */ int $h() {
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
