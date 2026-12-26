/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import leakestan.ChunkPacketClassifier;
import leakestan.ModuleHelper014;

/*
 * Exception performing whole class analysis ignored.
 */
public class BaseSiteDetector {
    public static int[] flowTable1;
    public double state2;
    public double state3;
    public double state4;
    public double state5;
    public double state6;
    public double state7;
    public static /* synthetic */ int state8;
    private static final /* synthetic */ int opaqueSeed9;
    private static final /* synthetic */ int opaqueSeed10;
    private static /* synthetic */ int opaqueSeed11;
    private static /* synthetic */ int opaqueSeed12;
    private static /* synthetic */ int opaqueSeed13;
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

    /*
     * Unable to fully structure code
     */
    public static void helper1() {
        block84: {
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
            }
            BaseSiteDetector.flowTable1 = new int[1098119502 - (-292032567 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)];
            BaseSiteDetector.flowTable1[(-846666547 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * -1346842729] = (162134311 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (851975888 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
            BaseSiteDetector.flowTable1[(380771797 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (380771781 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-942209173 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-649602975 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            if ((BaseSiteDetector.opaqueSeed10 & 0) != 0) {
            }
            v0 = -11609753 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            break block84;
            while (true) {
                v0 = 481028385 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = -1292855795 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
lbl22:
            // 1 sources

            while (true) {
                v0 = -1406605719 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                }
                v0 = -1337351233 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                if ((BaseSiteDetector.opaqueSeed9 ^ BaseSiteDetector.opaqueSeed9) != 0) {
                }
                v0 = 1633902437 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                break block84;
                break;
            }
            while (true) {
                v0 = -2054674981 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
lbl43:
            // 1 sources

            while (true) {
                v0 = -72477455 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = -2125496346;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = 541904279 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                break block84;
                break;
            }
            while (true) {
                v0 = -1103543252 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
lbl58:
            // 1 sources

            while (true) {
                v0 = -678341021 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = 844967538 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                break block84;
                break;
            }
            while (true) {
                v0 = 1148030005 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = 680195874;
                break block84;
                break;
            }
            while (true) {
                v0 = 230585524 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
lbl76:
            // 1 sources

            while (true) {
                v0 = -168605900;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = -375278562 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
lbl84:
            // 1 sources

            while (true) {
                v0 = 291453698 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
lbl88:
            // 1 sources

            while (true) {
                v0 = 1936965912 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                break block84;
                break;
            }
            while (true) {
                v0 = -133748013 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = 177702798 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
            while (true) {
                v0 = -739874243 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                break block84;
                break;
            }
            while (true) {
                v0 = -436810992 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block84;
                throw null;
            }
lbl106:
            // 1 sources

            while (true) {
                v0 = 1450831080 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                break block84;
                break;
            }
lbl109:
            // 1 sources

            while (true) {
                v0 = -1042938758 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                break block84;
                break;
            }
lbl112:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1978437926 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1283438720 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (226273917 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (1851741056 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(1972660959 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-939570312 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1741357048 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (414253946 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl117:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1081793538 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-1081793501 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -735356858 + (-1242382691 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-116445002 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-116445022 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -70635623 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (716530167 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl122:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-192408873 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-192408870 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (210809114 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (1168651009 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-1555765033 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1706111569 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (879473545 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (1778817043 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl126:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1901899346 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-446731971 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1412144439 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-701373667 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-1958179517 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-1924737079 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -2028161985 + (-162902800 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl131:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1851520067 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-1851519758 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -1059776465 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-130322993 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-1992029103 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1269847238 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-203619840 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (621108182 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl136:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-14859395 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (1047950077 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = 1129516431 + (432065088 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(1025294796 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-668995749 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -1925706729 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-1354342892 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl141:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[-32127951 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-32127915 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (651460304 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-1773727221 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[-1294409394 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-1294409387 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1076635615 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (1773119490 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl145:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(2035852566 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1002761886 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1540872558 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (503173259 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(451452591 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (451452620 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = 1428445993 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-1612574066 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl149:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1223451957 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * -1885346369] = (-350390997 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-770886044 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[917891574 - (-690888692 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = 28912885 * (-464421635 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl153:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1952937904 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1308938427 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -1302447052 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-150644145 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[1506832549 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ -1246005215] = -2135512458 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (1047107790 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl158:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(710427143 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-858854337 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-538738546 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-2107326994 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(1519365384 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-545941451 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-2015310629 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (225079615 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl163:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1197078837 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-1315361649 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -1303331311 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-817709344 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(343104835 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (689986133 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (989671726 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (680218619 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl168:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[-681155153 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-681155118 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = 935845483 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-2092996057 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-335973059 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (1369063973 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-573574257 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (840055475 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl173:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1981241099 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1280635472 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-522375059 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1094627999 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-730757305 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-730757515 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-949687175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (2014243845 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl178:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(855230162 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (855229421 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = 1293770950 ^ 369498630;
                BaseSiteDetector.flowTable1[(-1480600798 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (595521645 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -224919937 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ 923527587;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl183:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(795568770 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (237521903 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-1180372175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-432433805 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-1302362639 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1959513944 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -328641902 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-1244130466 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl188:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[1070170505 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (1070170512 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1221478041 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (1157247994 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[1053923922 + (1851614260 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1359261463 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-2026421430 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl192:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1723480979 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (1797396173 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -644624474 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (431081888 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(834217115 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (198873570 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = 2096856037 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-1305786404 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl197:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(696642150 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (403568767 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1299894654 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - 1539863396;
                BaseSiteDetector.flowTable1[-639439989 + (-949299901 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-12924636 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-94649377 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl202:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(1226346457 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (1226346470 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-1956246543 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-353510368 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(885032744 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (885032745 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (663717950 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (836126549 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl206:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(831513923 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (201577034 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-2124861678 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1020977678 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(1604695306 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - -832162614] = (-1238112490 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1165653094 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl210:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-354149055 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-354149239 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = 343933905 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (1946331083 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[1716835764 ^ (129176623 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-109236217 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (800394071 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl215:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[-1137716742 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-1137716736 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-1387133214 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (254941341 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[-36304972 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ 1370603783] = (-609182830 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (638104645 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                ** continue;
                break;
            }
lbl219:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[-1657493435 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-1657493441 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = -535308770 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ -1797485594;
                BaseSiteDetector.flowTable1[(-1464119269 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-1797757333 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (535634356 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (-566557515 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl224:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[(-1383610174 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-1049048293 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (-1342958143 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-1108301713 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                return;
            }
lbl227:
            // 1 sources

            while (true) {
                BaseSiteDetector.flowTable1[-2073716308 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ (-2073716292 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (1999673608 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (857039496 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                BaseSiteDetector.flowTable1[(-1499944098 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - (-1499944044 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)] = (443891839 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) * (-1054295325 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch (v0 * (1492182127 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (554728596 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) {
            case 6: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 23: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 24: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 25: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 21: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ double helper2(BaseSiteDetector baseSiteDetector) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        return baseSiteDetector.state3;
    }

    static {
        stringPool11 = BaseSiteDetector.initStringPool27();
        stringPool10 = BaseSiteDetector.initStringPool26();
        stringPool9 = BaseSiteDetector.initStringPool25();
        stringPool8 = BaseSiteDetector.initStringPool24();
        stringPool7 = BaseSiteDetector.initStringPool23();
        stringPool6 = BaseSiteDetector.initStringPool22();
        stringPool5 = BaseSiteDetector.initStringPool21();
        stringPool4 = BaseSiteDetector.initStringPool20();
        stringPool3 = BaseSiteDetector.initStringPool19();
        stringPool2 = BaseSiteDetector.initStringPool18();
        stringPool1 = BaseSiteDetector.initStringPool17();
        opaqueSeed10 = -516545367;
        opaqueSeed9 = -1900155541;
        BaseSiteDetector.helper1();
        state8 = ModuleHelper014.state1 * (flowTable1[-1383610175 + opaqueSeed10 ^ opaqueSeed9] ^ (-691730322 + opaqueSeed10 ^ opaqueSeed9)) ^ ChunkPacketClassifier.opaqueSeedJ + (flowTable1[-1383610174 + opaqueSeed10 ^ opaqueSeed9] ^ (-1028056937 + opaqueSeed10 ^ opaqueSeed9));
    }

    public BaseSiteDetector() {
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void helper3(BaseSiteDetector baseSiteDetector, double d) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        baseSiteDetector.state5 = d;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public static /* synthetic */ void q() {
        if ((BaseSiteDetector.opaqueSeed10 & 0) != 0) {
        }
        var6 = (int)System.nanoTime();
        var5_1 = new int[-1383610180 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9];
        var0_2 = System.identityHashCode(var5_1);
        var1_3 = var0_2 ^ (1560576453 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        var2_4 = System.identityHashCode(var5_1) ^ (-1059998734 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        var3_5 = var2_4 + -1306357593;
        if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
            throw null;
        }
        var4_6 = System.identityHashCode(var5_1) + (-182504855 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        if ((var4_6 + (-1199324230 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) - var4_6 - 386139400 ^ (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) == 0) {
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            if ((BaseSiteDetector.opaqueSeed10 & 0) != 0) {
            }
            v0 = -1124805988 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
        } else {
            v0 = -1270031913 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
        }
        ** GOTO lbl169
        while (true) {
            block96: {
                if (((var6 ^ (-381901780 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) == 0) break block96;
                v0 = -963417885 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl169
            }
            v0 = -1978353240 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
            throw null;
lbl33:
            // 1 sources

            while (true) {
                v1 = 985864512 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl261
                throw null;
            }
            while (true) {
                if ((BaseSiteDetector.opaqueSeed9 ^ BaseSiteDetector.opaqueSeed9) != 0) {
                }
                v1 = 650192682 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl261
                throw null;
            }
            break;
        }
        while (true) {
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
            }
            v0 = 2017846956 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
            throw null;
            while (true) {
                v0 = ((var6 ^ (-305476171 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0 ? -1031392092 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 : -1748100747 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                ** GOTO lbl169
                break;
            }
            while (true) {
                if (((var6 ^ (-1909236919 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) {
                    v0 = -19629581;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                        throw null;
                    }
                } else {
                    v0 = 159151024;
                }
                ** GOTO lbl169
lbl62:
                // 2 sources

                while (true) {
                    var7_7 = v2;
                    v1 = -1857633644;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl261
                    throw null;
                }
                while (true) {
                    v0 = -555971396;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
                    throw null;
                    while (true) {
                        var7_7 = (v3 >>> (BaseSiteDetector.flowTable1[-1383610171 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-925892040 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v3 << (BaseSiteDetector.flowTable1[-1383610172 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1952140413 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) ^ (BaseSiteDetector.flowTable1[7] ^ 1908444630);
                        v1 = 784155406 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                        ** GOTO lbl261
                        break;
                    }
                    while (true) {
                        v0 = 1958522733 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                        ** GOTO lbl169
                        break;
                    }
                    while (true) {
                        var8_8 = BaseSiteDetector.stringPool8[BaseSiteDetector.flowTable1[15] ^ (1656159415 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)];
                        if (((var6 ^ (1187929041 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) {
                            v4 = 512046144 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
                        } else {
                            v4 = -2091620207 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                        }
                        ** GOTO lbl301
                        break;
                    }
                    break;
                }
                break;
            }
            break;
        }
        while (true) {
            v0 = -2106191830 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
            throw null;
            while (true) {
                var8_8 = BaseSiteDetector.stringPool7[BaseSiteDetector.flowTable1[-1383610159 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (193638497 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)];
                v4 = -1159012524 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl301
                throw null;
            }
            while (true) {
                var7_7 = (v5 << (BaseSiteDetector.flowTable1[-1383610168 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1475205070 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v5 >>> (BaseSiteDetector.flowTable1[-1383610169 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-1377415412 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) * (BaseSiteDetector.flowTable1[-1383610162 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ 80338556) ^ (BaseSiteDetector.flowTable1[-1383610163 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (129505860 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9));
                v1 = -1597754803 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl261
                throw null;
            }
            while (true) {
                v0 = -1722070860 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
                throw null;
                while (true) {
                    v0 = -587414171 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
                    throw null;
                }
                while (true) {
                    var8_8 = BaseSiteDetector.stringPool9[BaseSiteDetector.flowTable1[-1383610160 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (347674546 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)];
                    v4 = -454646355 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl301
                    throw null;
                }
                while (true) {
                    v4 = -729191161 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl301
                    throw null;
                }
                break;
            }
            break;
        }
        while (true) {
            v0 = -2046605719 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
            throw null;
            while (true) {
                v0 = -1568799013 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                ** GOTO lbl169
                break;
            }
            while (true) {
                v0 = 2035505899 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
                throw null;
            }
            break;
        }
        {
            v0 = -1799051466 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
            throw null;
            while (true) {
                v1 = -1397073905 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl261
                throw null;
                while (true) {
                    v1 = -1194846871 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl261
                    throw null;
                }
                break;
            }
            while (true) {
                v0 = -1210709730 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
                throw null;
                while (true) {
                    v0 = -1440962447 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    ** GOTO lbl169
                    break;
                }
                while (true) {
                    v0 = -1355061864 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if (true) ** GOTO lbl169
                    break;
                }
                break;
            }
            block74: while (true) {
                v0 = -496377861;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
                throw null;
                while (true) {
                    v1 = -1531044837 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl261
                    throw null;
                    while (true) {
                        v4 = 916163075 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                        if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl301
                        throw null;
                    }
                    while (true) {
                        v0 = -1415185488 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                        if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl169
                        throw null;
                    }
                    break;
                }
                {
                    v0 = -1184670883 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                        throw null;
                    }
lbl169:
                    // 24 sources

                    block79: while (true) {
                        block97: {
                            switch (v0 * -579607743 ^ (1145921070 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) {
                                case 11: {
                                    v6 = -(BaseSiteDetector.flowTable1[-1383610182 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (0x61F61F6 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9));
                                    v7 = v6 >>> (BaseSiteDetector.flowTable1[-1383610183 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-2080094042 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v6 << (BaseSiteDetector.flowTable1[-1383610184 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (480113513 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9));
                                    var7_7 = (v7 >>> (BaseSiteDetector.flowTable1[11] ^ (-490425896 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v7 << (BaseSiteDetector.flowTable1[-1383610178 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-664820264 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) - (BaseSiteDetector.flowTable1[-1383610179 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1904602926 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) ^ (BaseSiteDetector.flowTable1[-1383610180 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ 1670271238);
                                    if (((var6 ^ (-1630902737 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) == 0) ** continue;
                                    ** continue;
                                }
                                case 9: 
                                case 26: {
                                    v2 = -1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl62
                                    throw null;
                                }
                                case 4: {
                                    if ((var3_5 - var2_4 - (1533630755 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) ** continue;
                                    var8_8 = BaseSiteDetector.stringPool6[BaseSiteDetector.flowTable1[-1383610158 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-1692977203 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)];
                                    v4 = 1849039550 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                    break block97;
                                }
                                case 23: {
                                    v8 = var4_6;
                                    if ((v8 ^ v8) == 0) ** continue;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 6: 
                                case 27: {
                                    throw null;
                                }
                                case 8: {
                                    v9 = var4_6;
                                    if ((v9 & (v9 ^ (-1878266389 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) ^ (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) ** continue;
                                    var7_7 = (BaseSiteDetector.flowTable1[-1383610161 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-1006519077 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (BaseSiteDetector.flowTable1[-1383610154 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-965502003 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) + (BaseSiteDetector.flowTable1[-1383610155 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-456510008 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) ^ (BaseSiteDetector.flowTable1[-1383610156 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-2091759264 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9));
                                    v1 = 582956324 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                    break;
                                }
                                case 25: {
                                    throw null;
                                }
                                case 16: {
                                    v0 = 576305769;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) continue block79;
                                    throw null;
                                }
                                case 24: {
                                    if ((var4_6 ^ (1220480251 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) + ((var4_6 & (1220480251 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) << (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) - (var4_6 + -1488397105) == 0) ** continue;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 18: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 19: {
                                    throw null;
                                }
                                case 10: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 13: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 2: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 1: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 21: {
                                    throw null;
                                }
                                case 14: {
                                    return;
                                }
                                case 0: {
                                    throw new VerifyError(BaseSiteDetector.stringPool1[-1383610170 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9]);
                                }
                                case 20: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) throw new VerifyError(BaseSiteDetector.stringPool4[-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9]);
                                    throw null;
                                }
                                case 22: {
                                    throw null;
                                }
                                case 7: {
                                    v10 = BaseSiteDetector.flowTable1[-1383610157 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (957120647 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                                    v5 = v10 << (BaseSiteDetector.flowTable1[-1383610166 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-26727264 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v10 >>> (BaseSiteDetector.flowTable1[-1383610167 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-1991069433 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9));
                                    if (((var4_6 | -1640665922 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) + (var4_6 & (-1640665922 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) - (var4_6 + (-1640665922 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) ^ 1) != 0) ** continue;
                                    v1 = -1128136649 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                    break;
                                }
                                case 17: {
                                    v3 = (-(BaseSiteDetector.flowTable1[-1383610176 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (412860826 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) ^ (BaseSiteDetector.flowTable1[-1383610177 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-535842925 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) * (BaseSiteDetector.flowTable1[-1383610170 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (771439697 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9));
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 5: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 3: {
                                    v11 = var4_6;
                                    if ((v11 & ~v11) == 0) ** continue;
                                    v4 = 211796386 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                    break block97;
                                }
                                case 12: 
                                case 15: {
                                    v2 = -1383610174 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                default: {
                                    throw null;
                                }
                            }
lbl261:
                            // 10 sources

                            switch (v1 * (181687043 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (-818839619 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) {
                                case 4: {
                                    v12 = var7_7;
                                    BaseSiteDetector.v1 ^= -1;
                                    throw null;
                                }
                                case 6: {
                                    v13 = var4_6;
                                    if ((v13 & (v13 ^ (-1878266389 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) ^ (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) ** continue;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 0: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 9: {
                                    v0 = -647261402 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) continue block79;
                                    throw null;
                                }
                                case 1: {
                                    if ((var7_7 ^ (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) ** continue;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 3: 
                                case 5: {
                                    if (var5_1 == var5_1) ** continue;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 7: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 2: {
                                    if ((var4_6 | 395381882) + (var4_6 & (-1208566680 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) - (var4_6 + (-1208566680 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) == 0) ** continue;
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 8: {
                                    v14 = var7_7;
                                    throw null;
                                }
                            }
                            throw null;
                        }
                        switch (v4 * (914497903 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (255888742 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) {
                            case 3: {
                                v15 = var4_6;
                                if ((v15 ^ v15) == 0) continue block78;
                                v0 = -903562214 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) continue block79;
                                throw null;
                            }
                            case 0: {
                                v16 = var8_8;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) throw new VerifyError(BaseSiteDetector.stringPool2[-1383610171 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9]);
                                throw null;
                            }
                            case 4: {
                                v17 = var8_8;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) throw new VerifyError(BaseSiteDetector.stringPool5[-1383610172 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9]);
                                throw null;
                            }
                            case 6: {
                                v18 = var8_8;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) throw new VerifyError(BaseSiteDetector.stringPool3[-1383610174 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9]);
                                throw null;
                            }
                            case 2: 
                            case 7: {
                                v0 = -1662214925 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                continue block79;
                            }
                            case 5: {
                                v19 = var4_6;
                                if ((v19 & (v19 ^ (-1878266389 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) == 0) continue block74;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 1: {
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) continue block68;
                                throw null;
                            }
                        }
                        break;
                    }
                }
                break;
            }
        }
        throw null;
    }

    public static /* synthetic */ void helper4(BaseSiteDetector baseSiteDetector, double d) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        baseSiteDetector.state2 = d;
    }

    public static /* synthetic */ double helper5(BaseSiteDetector baseSiteDetector) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        return baseSiteDetector.state7;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ CallSite helper6(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        if ((BaseSiteDetector.opaqueSeed10 & 0) != 0) {
        }
        var22_3 = (int)System.nanoTime();
        var19_4 = var0;
        var20_5 = var1_1;
        var21_6 = var2_2;
        var18_7 = new int[-1383610171 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9];
        var13_8 = System.identityHashCode(var18_7);
        var14_9 = var13_8 ^ (1821419222 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        if ((BaseSiteDetector.opaqueSeed9 ^ BaseSiteDetector.opaqueSeed9) != 0) {
        }
        var15_10 = System.identityHashCode(var18_7) ^ (-523041239 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        var16_11 = var15_10 ^ (432693373 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        var17_12 = System.identityHashCode(var18_7) + (2014319987 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        var3_13 = "".toCharArray();
        var4_14 = var3_13.length;
        var5_15 = BaseSiteDetector.flowTable1[30] ^ (216679858 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        var10_16 = new String[BaseSiteDetector.flowTable1[31] ^ (-1200726266 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)];
        if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
            throw null;
        }
        var11_17 = BaseSiteDetector.flowTable1[-1383610206 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (59745762 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
        ** GOTO lbl86
        while (true) {
            block44: {
                if (((var22_3 ^ (-855626749 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) == 0) break block44;
                v0 = 1082380443 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl97
            }
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
            }
            v0 = -1298082104 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl97
            throw null;
        }
lbl38:
        // 2 sources

        while (true) {
            block45: {
                if (((var22_3 ^ (-1023993035 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & 1) == 0) break block45;
                v1 = 671929356 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                ** GOTO lbl119
            }
            v1 = 737558690 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl119
            throw null;
            while (true) {
                v1 = 34842487 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl119
                throw null;
            }
            break;
        }
        while (true) {
            v1 = 1366486470 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl119
            throw null;
            while (true) {
                v1 = -701648731 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                ** GOTO lbl119
                while (true) {
                    v1 = 837512495 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl119
                    throw null;
                    while (true) {
                        v1 = 2111398921 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                        if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl119
                        throw null;
                    }
                    break;
                }
                break;
            }
            break;
        }
        while (true) {
            v1 = 1407790264;
            if (true) ** GOTO lbl119
            break;
        }
        block28: while (true) {
            v1 = -1338471856 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
            if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl119
            throw null;
            while (true) {
                v1 = 1474590596 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if (true) ** GOTO lbl119
                break;
            }
            block30: while (true) {
                v1 = -2083876258 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl119
                throw null;
                {
                    block47: {
                        block46: {
                            if ((v2 ^ 1) != 0) break block46;
                            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
                            v1 = -1438679317 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
                            break block47;
                        }
                        v0 = 1952088893 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                        if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** GOTO lbl97
                        throw null;
                        while (true) {
                            v0 = 1785673612 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                            if (true) ** GOTO lbl97
                            break;
                        }
                        block33: while (true) {
                            v0 = -1631196626 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
lbl97:
                            // 6 sources

                            switch (v0 * (592657073 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (895647468 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) {
                                case 3: {
                                    if (var5_15 >= var4_14) {
                                        Arrays.fill(var3_13, (char)(BaseSiteDetector.flowTable1[-1383610202 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-720017892 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)));
                                        var11_18 = MethodHandles.constant(String[].class, var10_16);
                                        return new ConstantCallSite(var11_18);
                                    }
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 2: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 0: {
                                    if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) continue block33;
                                    throw null;
                                }
                                case 1: 
                                case 4: {
                                    var6_19 = var3_13[var5_15++];
                                    var7_20 = var3_13[var5_15++];
                                    var8_21 = var6_19 << (BaseSiteDetector.flowTable1[33] ^ (-1457770887 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | var7_20;
                                    var9_22 = new char[var8_21];
                                    var12_23 = BaseSiteDetector.flowTable1[-1383610208 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (670704734 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
                                    ** GOTO lbl38
                                }
                            }
                            break;
                        }
                        throw null;
                    }
                    block34: while (true) {
                        switch (v1 * (-165183417 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (152912226 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) {
                            case 5: {
                                v1 = 1266795121 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) continue block34;
                                throw null;
                            }
                            case 6: {
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 0: 
                            case 10: {
                                if (var12_23 >= var8_21) ** continue;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 2: {
                                v2 = -1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9;
                                continue block31;
                            }
                            case 4: {
                                v2 = 0;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) ** break;
                                continue block31;
                                throw null;
                            }
                            case 7: {
                                var9_22[var12_23] = var3_13[var5_15 + var12_23];
                                ++var12_23;
                                if ((System.identityHashCode(var19_4) ^ System.identityHashCode(var19_4)) != 0) ** break;
                                ** continue;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 12: {
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 9: {
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 1: {
                                throw new VerifyError(BaseSiteDetector.stringPool10[-1383610176 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9]);
                            }
                            case 3: {
                                var10_16[var11_17++] = new String(var9_22);
                                Arrays.fill(var9_22, (char)(BaseSiteDetector.flowTable1[-1383610209 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (285228038 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)));
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                                throw null;
                            }
                            case 8: {
                                var5_15 += var8_21;
                                if (var19_4 == var19_4) continue block30;
                                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) continue block28;
                                throw null;
                            }
                            case 11: {
                                throw null;
                            }
                        }
                        break;
                    }
                }
                break;
            }
            break;
        }
        throw null;
    }

    public static /* synthetic */ void helper7(BaseSiteDetector baseSiteDetector, double d) {
        if ((opaqueSeed10 & 0) != 0) {
        }
        baseSiteDetector.state3 = d;
    }

    public static /* synthetic */ void helper8(BaseSiteDetector baseSiteDetector, double d) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        baseSiteDetector.state6 = d;
    }

    private static /* synthetic */ CallSite helper9(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        String[] stringArray;
        char[] cArray;
        block4: {
            if ((opaqueSeed10 & 0) != 0) {
            }
            cArray = "\u0000\u001aInconsistent flow at 36556\u0000\u001aInconsistent flow at 55387\u0000\u001aInconsistent flow at 50309\u0000\u001aInconsistent flow at 50140\u0000\u001aInconsistent flow at 48037\u0000\u0019Inconsistent flow at 2484\u0000\u001aInconsistent flow at 56405".toCharArray();
            int n = cArray.length;
            int n2 = -1383610174 + opaqueSeed10 ^ opaqueSeed9;
            stringArray = new String[-1383610173 + opaqueSeed10 ^ opaqueSeed9];
            int n3 = -1383610174 + opaqueSeed10 ^ opaqueSeed9;
            do {
                if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
                }
                if (n2 >= n) break block4;
                char c = cArray[n2++];
                char c2 = cArray[n2++];
                int n4 = c << (-1383610158 + opaqueSeed10 ^ opaqueSeed9) | c2;
                char[] cArray2 = new char[n4];
                for (int i = -1383610174 + opaqueSeed10 ^ opaqueSeed9; i < n4; ++i) {
                    cArray2[i] = cArray[n2 + i];
                    if ((opaqueSeed9 | 1) != 0) continue;
                    throw null;
                }
                stringArray[n3++] = new String(cArray2);
                Arrays.fill(cArray2, (char)(-1383610174 + opaqueSeed10 ^ opaqueSeed9));
                n2 += n4;
            } while ((opaqueSeed9 | 1) != 0);
            throw null;
        }
        Arrays.fill(cArray, (char)(-1383610174 + opaqueSeed10 ^ opaqueSeed9));
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    public static /* synthetic */ double helper10(BaseSiteDetector baseSiteDetector) {
        if ((opaqueSeed10 & 0) != 0) {
        }
        return baseSiteDetector.state4;
    }

    public static /* synthetic */ void helper11(BaseSiteDetector baseSiteDetector, double d) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        baseSiteDetector.state7 = d;
    }

    public static /* synthetic */ double helper12(BaseSiteDetector baseSiteDetector) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        return baseSiteDetector.state6;
    }

    public static /* synthetic */ double helper13(BaseSiteDetector baseSiteDetector) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        return baseSiteDetector.state5;
    }

    public static /* synthetic */ double helper14(BaseSiteDetector baseSiteDetector) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        return baseSiteDetector.state2;
    }

    public static /* synthetic */ void helper15(BaseSiteDetector baseSiteDetector, double d) {
        if ((opaqueSeed9 | 1) == 0) {
        }
        baseSiteDetector.state4 = d;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper16(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block27: {
            if ((BaseSiteDetector.opaqueSeed9 ^ BaseSiteDetector.opaqueSeed9) != 0) {
            }
            var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
            var19_5 = (int)System.nanoTime();
            var14_6 = var0;
            var15_7 = var1_1;
            var16_8 = var2_2;
            var17_9 = var3_3;
            var13_10 = new int[-1383610157 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9];
            var8_11 = System.identityHashCode(var13_10);
            var9_12 = var8_11 + (1607455328 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            var10_13 = System.identityHashCode(var13_10) ^ (-1053610972 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
            var11_14 = var10_13 + (1970797413 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
            var12_15 = System.identityHashCode(var13_10) + (-287031335 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
            var4_16 = var3_3.toCharArray();
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            var5_17 = BaseSiteDetector.flowTable1[-1383610203 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-2109249937 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9);
            if ((BaseSiteDetector.opaqueSeed9 | 1) == 0) {
                throw null;
                while (true) {
                    if ((BaseSiteDetector.opaqueSeed9 ^ BaseSiteDetector.opaqueSeed9) != 0) {
                    }
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(BaseSiteDetector.flowTable1[52] ^ (-345640499 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ (1819863964 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) & (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) {
                    v0 = -1402498663 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ var18_4;
                    break block27;
                }
                v0 = -83260160 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ var18_4;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block27;
                throw null;
            }
            while (true) {
                v0 = 581318715 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ var18_4;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block27;
                throw null;
            }
            while (true) {
                v0 = -1209481739 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ var18_4;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block27;
                throw null;
            }
            while (true) {
                if ((BaseSiteDetector.opaqueSeed9 ^ BaseSiteDetector.opaqueSeed9) != 0) {
                }
                v0 = 1540198482 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ var18_4;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block27;
                throw null;
            }
            while (true) {
                v0 = -770957836 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9 ^ var18_4;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block27;
                throw null;
            }
lbl58:
            // 1 sources

            while (true) {
                v0 = 2027881667 ^ var18_4;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) break block27;
                throw null;
            }
lbl62:
            // 1 sources

            throw new VerifyError(BaseSiteDetector.stringPool11[-1383610177 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9]);
lbl64:
            // 1 sources

            while (true) {
                ++var5_17;
                if (((var12_15 ^ (-1674237661 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) + ((var12_15 & (-1674237661 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) << 1) - (var12_15 + (-1674237661 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) ^ (-1383610175 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) != 0) ** continue;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl69:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = (char)((char)((char)((char)((char)(-((char)((char)((char)((char)(var4_16[v1] + (BaseSiteDetector.flowTable1[38] ^ (914043889 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) ^ (BaseSiteDetector.flowTable1[-1383610205 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1267015841 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) - (BaseSiteDetector.flowTable1[-1383610214 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1291641680 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) ^ (BaseSiteDetector.flowTable1[-1383610215 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ -1076763143)))) + v1) ^ (BaseSiteDetector.flowTable1[-1383610216 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (242121462 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) + v1) - v1);
                v3 = (char)((char)(v2 >>> (BaseSiteDetector.flowTable1[43] ^ (-218726986 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v2 << (BaseSiteDetector.flowTable1[-1383610210 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-373086750 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9))) ^ (BaseSiteDetector.flowTable1[-1383610211 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-797698357 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)));
                v4 = (char)(v3 >>> (BaseSiteDetector.flowTable1[-1383610212 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1856003416 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v3 << (BaseSiteDetector.flowTable1[-1383610213 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-1917741140 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)));
                v5 = (char)(v4 << (BaseSiteDetector.flowTable1[-1383610190 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-735910089 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v4 >>> (BaseSiteDetector.flowTable1[-1383610191 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1161033212 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)));
                var4_16[v1] = (char)(v5 << (BaseSiteDetector.flowTable1[-1383610192 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (1011190226 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) | v5 >>> (BaseSiteDetector.flowTable1[-1383610193 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9] ^ (-280061282 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)));
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl78:
            // 1 sources

            while (true) {
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl81:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((BaseSiteDetector.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch ((v0 ^ var18_4) * (1962706407 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9) ^ (572459183 + BaseSiteDetector.opaqueSeed10 ^ BaseSiteDetector.opaqueSeed9)) {
            case 3: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 0: 
            case 5: {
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

    private static /* synthetic */ int $j587eb370(int n) {
        return (n ^ 0xDBADA46C) + 1512224449;
    }

    private static /* synthetic */ int $j3965d840(int n) {
        return (n ^ 0xE6D33DFA) + -1695215900;
    }

    private static /* synthetic */ String[] initStringPool17() {
        return new String[]{"Inconsistent flow at 36556", "Inconsistent flow at 55387", "Inconsistent flow at 50309", "Inconsistent flow at 50140", "Inconsistent flow at 48037", "Inconsistent flow at 2484", "Inconsistent flow at 56405"};
    }

    private static /* synthetic */ String[] initStringPool18() {
        return new String[]{"Inconsistent flow at 36556", "Inconsistent flow at 55387", "Inconsistent flow at 50309", "Inconsistent flow at 50140", "Inconsistent flow at 48037", "Inconsistent flow at 2484", "Inconsistent flow at 56405"};
    }

    private static /* synthetic */ String[] initStringPool19() {
        return new String[]{"Inconsistent flow at 36556", "Inconsistent flow at 55387", "Inconsistent flow at 50309", "Inconsistent flow at 50140", "Inconsistent flow at 48037", "Inconsistent flow at 2484", "Inconsistent flow at 56405"};
    }

    private static /* synthetic */ String[] initStringPool20() {
        return new String[]{"Inconsistent flow at 36556", "Inconsistent flow at 55387", "Inconsistent flow at 50309", "Inconsistent flow at 50140", "Inconsistent flow at 48037", "Inconsistent flow at 2484", "Inconsistent flow at 56405"};
    }

    private static /* synthetic */ String[] initStringPool21() {
        return new String[]{"Inconsistent flow at 36556", "Inconsistent flow at 55387", "Inconsistent flow at 50309", "Inconsistent flow at 50140", "Inconsistent flow at 48037", "Inconsistent flow at 2484", "Inconsistent flow at 56405"};
    }

    private static /* synthetic */ String[] initStringPool22() {
        return new String[]{"maxHoleDepth", "scanRadius", "hardMode", "sensitivity_hard"};
    }

    private static /* synthetic */ String[] initStringPool23() {
        return new String[]{"maxHoleDepth", "scanRadius", "hardMode", "sensitivity_hard"};
    }

    private static /* synthetic */ String[] initStringPool24() {
        return new String[]{"maxHoleDepth", "scanRadius", "hardMode", "sensitivity_hard"};
    }

    private static /* synthetic */ String[] initStringPool25() {
        return new String[]{"maxHoleDepth", "scanRadius", "hardMode", "sensitivity_hard"};
    }

    private static /* synthetic */ String[] initStringPool26() {
        return new String[]{"Inconsistent flow at 36556", "Inconsistent flow at 55387", "Inconsistent flow at 50309", "Inconsistent flow at 50140", "Inconsistent flow at 48037", "Inconsistent flow at 2484", "Inconsistent flow at 56405"};
    }

    private static /* synthetic */ String[] initStringPool27() {
        return new String[]{"Inconsistent flow at 36556", "Inconsistent flow at 55387", "Inconsistent flow at 50309", "Inconsistent flow at 50140", "Inconsistent flow at 48037", "Inconsistent flow at 2484", "Inconsistent flow at 56405"};
    }
}
