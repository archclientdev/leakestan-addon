/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import leakestan.ChunkHelper001;
import leakestan.ModuleHelper001;

/*
 * Exception performing whole class analysis ignored.
 */
public class ModuleHelper002 {
    public int state1;
    public int state2;
    public int state3;
    public static /* synthetic */ int state4;
    public static int[] flowTable5;
    public int state6;
    private static final /* synthetic */ int opaqueSeed7;
    private static final /* synthetic */ int opaqueSeed8;
    private static /* synthetic */ long opaqueSeed9;
    private static /* synthetic */ int opaqueSeed10;
    private static /* synthetic */ int opaqueSeed11;

    public static /* synthetic */ int helper1(ModuleHelper002 moduleHelper002) {
        if ((opaqueSeed7 | 1) == 0) {
        }
        return moduleHelper002.state6;
    }

    public static /* synthetic */ int helper2(ModuleHelper002 moduleHelper002) {
        if ((opaqueSeed7 | 1) == 0) {
        }
        return moduleHelper002.state2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public ModuleHelper002(int n, int n2, int n3, int n4) {
        if ((opaqueSeed7 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed7 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed7 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed7 | 1) == 0) {
            throw null;
        }
        this.state2 = n;
        if ((opaqueSeed7 | 1) == 0) {
            throw null;
        }
        this.state6 = n2;
        this.state1 = n3;
        if ((opaqueSeed7 | 1) == 0) {
            throw null;
        }
        this.state3 = n4;
    }

    static {
        opaqueSeed8 = -308959071;
        opaqueSeed7 = -458032085;
        ModuleHelper002.helper3();
        state4 = (flowTable5[-149073015 + opaqueSeed8 ^ opaqueSeed7] ^ (-2089205433 + opaqueSeed8 ^ opaqueSeed7)) * ChunkHelper001.opaqueSeedJ ^ ModuleHelper001.state4 + (flowTable5[-149073014 + opaqueSeed8 ^ opaqueSeed7] ^ (1687187550 + opaqueSeed8 ^ opaqueSeed7));
    }

    public static void helper3() {
        if ((opaqueSeed7 | 1) == 0) {
        }
        flowTable5 = new int[(884188098 + opaqueSeed8 ^ opaqueSeed7) + 956583866];
        ModuleHelper002.flowTable5[(-857328169 + ModuleHelper002.opaqueSeed8 ^ ModuleHelper002.opaqueSeed7) + (1475246308 + ModuleHelper002.opaqueSeed8 ^ ModuleHelper002.opaqueSeed7)] = 1632753394 + opaqueSeed8 ^ opaqueSeed7 ^ (9911350 + opaqueSeed8 ^ opaqueSeed7);
        ModuleHelper002.flowTable5[(-464184115 + ModuleHelper002.opaqueSeed8 ^ ModuleHelper002.opaqueSeed7) - (-464184115 + ModuleHelper002.opaqueSeed8 ^ ModuleHelper002.opaqueSeed7)] = (-461704219 + opaqueSeed8 ^ opaqueSeed7) + (-797766174 + opaqueSeed8 ^ opaqueSeed7);
        if ((opaqueSeed7 | 1) == 0) {
            throw null;
        }
    }

    private static /* synthetic */ int $j3e97138(int n) {
        return (n ^ 0x87575CE2) + 84689743;
    }
}
