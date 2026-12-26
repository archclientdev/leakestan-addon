/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 */
package leakestan;

import leakestan.ChunkEventQueue;
import leakestan.StorageEspModule;
import net.minecraft.class_1799;

/*
 * Exception performing whole class analysis ignored.
 */
public class HudHelper001 {
    public int state1;
    public double state2;
    public static /* synthetic */ int state3;
    public double state4;
    public int state5;
    public String state6;
    public static int[] flowTable7;
    public class_1799 state8;
    public int state9;
    public double state10;
    public String state11;
    public double state12;
    public int state13;
    private static final /* synthetic */ int opaqueSeed14;
    private static final /* synthetic */ int opaqueSeed15;
    private static /* synthetic */ long opaqueSeed16;

    public static /* synthetic */ void helper1(HudHelper001 hudHelper001, class_1799 class_17992) {
        if ((opaqueSeed15 & 0) != 0) {
        }
        hudHelper001.state8 = class_17992;
    }

    public static /* synthetic */ int helper2(HudHelper001 hudHelper001) {
        if ((opaqueSeed15 & 0) != 0) {
        }
        return hudHelper001.state1;
    }

    public static /* synthetic */ void helper3(HudHelper001 hudHelper001, int n) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        hudHelper001.state13 = n;
    }

    public static /* synthetic */ void helper4(HudHelper001 hudHelper001, int n) {
        if ((opaqueSeed15 & 0) != 0) {
        }
        hudHelper001.state9 = n;
    }

    public static /* synthetic */ int helper5(HudHelper001 hudHelper001) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        return hudHelper001.state9;
    }

    public static /* synthetic */ class_1799 helper6(HudHelper001 hudHelper001) {
        if ((opaqueSeed14 ^ opaqueSeed14) != 0) {
        }
        return hudHelper001.state8;
    }

    public static /* synthetic */ int helper7(HudHelper001 hudHelper001) {
        if ((opaqueSeed15 & 0) != 0) {
        }
        return hudHelper001.state5;
    }

    public static /* synthetic */ double helper8(HudHelper001 hudHelper001) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        return hudHelper001.state2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public HudHelper001() {
        if ((opaqueSeed14 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed14 | 1) != 0) {
            return;
        }
        throw null;
    }

    public static void helper9() {
        if ((opaqueSeed14 | 1) == 0) {
        }
        flowTable7 = new int[(288087230 + opaqueSeed15 ^ opaqueSeed14) + 791260178];
        HudHelper001.flowTable7[(-2128470021 + HudHelper001.opaqueSeed15 ^ HudHelper001.opaqueSeed14) * (214164091 + HudHelper001.opaqueSeed15 ^ HudHelper001.opaqueSeed14)] = -688048818 + opaqueSeed15 ^ opaqueSeed14 ^ (84238973 + opaqueSeed15 ^ opaqueSeed14);
        HudHelper001.flowTable7[(-1064535493 + HudHelper001.opaqueSeed15 ^ HudHelper001.opaqueSeed14) + (801708013 + HudHelper001.opaqueSeed15 ^ HudHelper001.opaqueSeed14)] = (1014807721 + opaqueSeed15 ^ opaqueSeed14) - (-817753993 + opaqueSeed15 ^ opaqueSeed14);
        if ((opaqueSeed14 | 1) == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void helper10(HudHelper001 hudHelper001, String string) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        hudHelper001.state6 = string;
    }

    public static /* synthetic */ int helper11(HudHelper001 hudHelper001) {
        if ((opaqueSeed15 & 0) != 0) {
        }
        return hudHelper001.state13;
    }

    public static /* synthetic */ void helper12(HudHelper001 hudHelper001, int n) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        hudHelper001.state1 = n;
    }

    public static /* synthetic */ void helper13(HudHelper001 hudHelper001, String string) {
        if ((opaqueSeed14 ^ opaqueSeed14) != 0) {
        }
        hudHelper001.state11 = string;
    }

    public static /* synthetic */ void helper14(HudHelper001 hudHelper001, double d) {
        if ((opaqueSeed15 & 0) != 0) {
        }
        hudHelper001.state12 = d;
    }

    public static /* synthetic */ void helper15(HudHelper001 hudHelper001, double d) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        hudHelper001.state2 = d;
    }

    public static /* synthetic */ void helper16(HudHelper001 hudHelper001, double d) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        hudHelper001.state4 = d;
    }

    public static /* synthetic */ double helper17(HudHelper001 hudHelper001) {
        if ((opaqueSeed14 ^ opaqueSeed14) != 0) {
        }
        return hudHelper001.state12;
    }

    public static /* synthetic */ String helper18(HudHelper001 hudHelper001) {
        if ((opaqueSeed14 ^ opaqueSeed14) != 0) {
        }
        return hudHelper001.state11;
    }

    public static /* synthetic */ double helper19(HudHelper001 hudHelper001) {
        if ((opaqueSeed14 ^ opaqueSeed14) != 0) {
        }
        return hudHelper001.state4;
    }

    public static /* synthetic */ String helper20(HudHelper001 hudHelper001) {
        if ((opaqueSeed15 & 0) != 0) {
        }
        return hudHelper001.state6;
    }

    public static /* synthetic */ void helper21(HudHelper001 hudHelper001, int n) {
        if ((opaqueSeed14 | 1) == 0) {
        }
        hudHelper001.state5 = n;
    }

    static {
        opaqueSeed15 = 131413739;
        opaqueSeed14 = -908640167;
        HudHelper001.helper9();
        state3 = (flowTable7[-1040053907 + opaqueSeed15 ^ opaqueSeed14] ^ (-517235398 + opaqueSeed15 ^ opaqueSeed14)) * ChunkEventQueue.opaqueSeedJ ^ StorageEspModule.state3 + (flowTable7[-1040053906 + opaqueSeed15 ^ opaqueSeed14] ^ (801148868 + opaqueSeed15 ^ opaqueSeed14));
    }

    public static /* synthetic */ double helper22(HudHelper001 hudHelper001) {
        if ((opaqueSeed14 ^ opaqueSeed14) != 0) {
        }
        return hudHelper001.state10;
    }

    public static /* synthetic */ void helper23(HudHelper001 hudHelper001, double d) {
        if ((opaqueSeed14 ^ opaqueSeed14) != 0) {
        }
        hudHelper001.state10 = d;
    }

    private static /* synthetic */ int $j39f4f1f(int n) {
        return (n ^ 0x6F08EAE7) + -494903109;
    }

    private static /* synthetic */ int $jf3a5188d(int n) {
        return (n ^ 0xA04E4681) + -545915128;
    }
}
