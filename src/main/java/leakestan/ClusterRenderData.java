/*
 * Decompiled with CFR 0.152.
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import leakestan.ChunkRegion;
import leakestan.SusScoreRenderer;

/*
 * Exception performing whole class analysis ignored.
 */
public class ClusterRenderData
extends Record {
    public static ThreadLocal threadState1;
    public Set state2;
    public double state3;
    public static /* synthetic */ int state4;
    public double state5;
    public static /* synthetic */ int state6;
    public List state7;
    private static int[] flowTable8;
    private static final /* synthetic */ int opaqueSeed9;
    private static final /* synthetic */ int opaqueSeed10;
    private static final /* synthetic */ long opaqueSeed11;
    private static /* synthetic */ int opaqueSeed12;
    private static /* synthetic */ int opaqueSeed13;
    private static /* synthetic */ long opaqueSeed14;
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

    public static /* synthetic */ List helper1(ClusterRenderData clusterRenderData) {
        if ((opaqueSeed10 & 0) != 0) {
        }
        return clusterRenderData.state7;
    }

    /*
     * Unable to fully structure code
     */
    private static void helper2() {
        block103: {
            if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) != 0) {
            }
            ClusterRenderData.flowTable8 = new int[(-1939837619 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + 323089279];
            ClusterRenderData.flowTable8[(1458046122 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-944773887 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (876065691 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1754116243 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            ClusterRenderData.flowTable8[-678089056 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-678088944 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1863365217 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1079491743 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            v0 = -798162351 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
                while (true) {
                    if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    }
                    v0 = -34403278;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    if ((ClusterRenderData.opaqueSeed10 & 0) != 0) {
                    }
                    v0 = 870801621 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -777033573 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block103;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) != 0) {
                    }
                    v0 = -8323536 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl36:
                // 1 sources

                while (true) {
                    v0 = 825604468;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1714753047 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl44:
                // 1 sources

                while (true) {
                    v0 = 1721803048 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block103;
                    break;
                }
lbl47:
                // 1 sources

                while (true) {
                    v0 = 86393508 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -1653459111 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 859455231 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = -800860946 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block103;
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v0 = 1728830644 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl65:
                // 1 sources

                while (true) {
                    v0 = -1746811619;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -771602747 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -1754418770;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = -795462856 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -785680468 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl84:
                // 1 sources

                while (true) {
                    v0 = 80962682 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 1719103553 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = -1695659414 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl96:
                // 1 sources

                while (true) {
                    v0 = -1642079985 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 78262163 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl104:
                // 1 sources

                while (true) {
                    v0 = 1726097357 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
                while (true) {
                    v0 = 862154726 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 71267335 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl115:
                // 1 sources

                while (true) {
                    v0 = -1656157706 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl119:
                // 1 sources

                while (true) {
                    v0 = 83695037 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = -1698357885 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl126:
                // 1 sources

                while (true) {
                    v0 = 1741311627 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl130:
                // 1 sources

                while (true) {
                    v0 = 1717451486 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block103;
                    break;
                }
                while (true) {
                    v0 = 869149554 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block103;
                    throw null;
                }
lbl137:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(333654630 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1274028741 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-483485364 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1300135627 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[1776346875 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1776346829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1501821139 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1174943633 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl141:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(1759102678 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-747407920 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1524246218 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (408127018 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1802161014 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1481111529 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1759760082 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (2133611809 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl146:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-1411863253 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (256625811 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1669081254 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (680479200 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(780685463 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (231009306 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (731873729 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * -1069966971;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl151:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[-1658144542 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1658144540 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1502658646 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1037675525 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1926975030 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1334081761 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1246065808 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1765699782 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl156:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(1847847131 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - -847607679] = -962481063 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ 757728913;
                    ClusterRenderData.flowTable8[(-1295088890 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (44056465 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1945625904 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1515870263 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl160:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-362983791 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-2011325699 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1176154356 - (-560058748 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-364355272 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (20763509 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (894796996 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-697297829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl165:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[58399246 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (58399255 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-623108675 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-879198251 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-390038612 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-390038541 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-559005818 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-488022201 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl170:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-1859576435 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1859576510 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1913809678 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1052332810 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(969268711 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1213105455 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 108343761 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1888968125 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl175:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-1802588006 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (413236345 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1542448999 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1525359254 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1565157055 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1718115512 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-487387568 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1724184108 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl179:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[382169882 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (382169835 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1876938364 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1623083800 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1066482509 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1769298231 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-2082836246 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (908621170 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl184:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-1348430080 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1348430168 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1602311248 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-520074899 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(66040975 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (66039819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1193722708 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1834820004 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl189:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(1065821536 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1512193485 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1725464192 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-2075346314 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(355416356 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (355416227 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-11562003 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1865239122 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl194:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-2123201232 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-2123201369 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1987635431 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (740311799 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1661354365 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1661354234 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1028940755 - (-274099068 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl199:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(1140139043 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-128443349 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1478088222 + (-1804053311 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1439067657 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1439067553 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1586785981 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - 704801580;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl204:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[1147372717 ^ (-452270889 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1599827843 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-793350374 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[111290000 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (111289934 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-2079355258 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1486209287 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl208:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-1477963378 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1805309107 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (723179893 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1078080571 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[1789140186 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1789140184 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1079514448 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-546879553 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl213:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-357414814 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1163417633 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1667199310 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-600840366 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(760573364 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-825473455 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-273357388 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (696015169 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl217:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(1890544906 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-878850206 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1965367832 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1814201188 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-164866095 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-164866136 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -858025913 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (24851402 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl221:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-345264627 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1031038475 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 416964310 - (1296719598 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(693389419 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (693389420 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1951403122 - (-1170046937 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl226:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[-533610299 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-533610255 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 630460978 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (2107716110 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[1848038052 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ -762841429] = (835435316 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (348740071 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl230:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[1747168498 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1747168423 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1808851121 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1784371754 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1024205292 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (2035900044 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-300003432 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (226981202 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl235:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[-19501913 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-19501854 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -642543656 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (692461852 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-990611578 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (2002306351 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-88868659 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1046842795 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl240:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[-1110702660 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1110702616 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1700741257 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (827561374 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1633401960 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - 49964853] = 21566888 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ 192940378;
                    ** continue;
                    break;
                }
lbl244:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(875941740 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - -1802964174] = (460672552 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1611985767 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1655637982 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1627634694 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1726482461 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1443961947 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl248:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[-1269043534 * (-413299277 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1400858796 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1835302410 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(248496012 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (248495852 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1630123514 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (569078082 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl252:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(789193599 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1987829683 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1851588080 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * -1137100391;
                    ClusterRenderData.flowTable8[(-124840304 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-124840395 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1634706990 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1933070198 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl257:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[377858914 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (377858945 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1784984521 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ -677999444;
                    ClusterRenderData.flowTable8[(-777358978 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1136160419 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1001487296 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (308713029 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(986398787 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (986397687 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1654651724 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-2087216969 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-97652972 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ 1585484516] = 464590217 + (1192161530 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[50685231 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (50685328 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (775414020 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1009264095 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-2051525966 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - -451520919] = (-2109762355 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-944075403 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[1100205573 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1100205553 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1976666715 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (679950055 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(371582460 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (640112275 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 446252785 - (-790626555 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(353580144 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (353580160 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -73944169 ^ (1086413565 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[576326756 ^ (-1090229159 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -181536197 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1775599464 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-204120812 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * -308234255] = 341176064 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-505824156 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(807295288 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (204399413 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-2562910 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1319519621 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(798950216 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-44784039 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1261815543 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (21540540 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-1484778314 - (1127117919 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (320430342 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1435362722 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1195118941 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1195118910 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1016835711 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + 870602896;
                    ClusterRenderData.flowTable8[(1087555214 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1087556118 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -748781966 - (-1138321735 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-493568840 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (365920399 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (305525787 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-634624022 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-977190908 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1245215731 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1333496799 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1034163331 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-1509334767 * (-261125275 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1669426040 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-555190406 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(497343403 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (497343344 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (610127994 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (183417049 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-230883628 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1242578447 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 429953141 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (952994320 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1592840776 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1592840741 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (84032039 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-551063641 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-2038063411 ^ (573110991 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1072967674 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-665386266 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1907009354 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1376263212 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1806087091 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * -1720149849;
                    ClusterRenderData.flowTable8[334413419 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (334413414 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1903903962 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ -1206633473;
                    ClusterRenderData.flowTable8[(1403504106 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1403504094 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-47609697 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (2086991098 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(2039401285 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * -1101034607] = (-1379995931 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1805874961 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(2145870298 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - -481885876] = (-1224608446 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1174463455 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-756721923 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-756721930 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1993401566 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1943512556 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[441364647 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (441364749 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1297455497 ^ (-1691986344 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1810824747 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1810824892 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1361705376 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1425753258 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-188849343 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-188849385 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-2023310879 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1121202275 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[2055096896 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ -556765623] = (1817886021 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-898005088 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1358935351 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-347240666 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1437841370 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (483330660 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-1485782677 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ 198041870] = 1281235491 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (476551094 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1586847747 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-575152945 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -431791222 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1441280344 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(311328729 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1517382623 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-539695114 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + -1115015727;
                    ClusterRenderData.flowTable8[(1718156273 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-706461636 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -211755007 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (60709964 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1084891933 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-73197336 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (348284310 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1124654347 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(462313459 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (549381260 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1234025088 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1444974323 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[1108419478 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1108419464 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-943198105 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1225257081 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[2005468011 * (-1521787143 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-472488206 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-629392539 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[1472930825 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1472930807 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1083990434 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1862445998 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[1631712177 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1631712240 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1430802799 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (2131975497 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(997172154 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + 1613838423] = (1676040464 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1309519514 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(2099387517 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1087692786 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (978095613 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1819951872 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-704235446 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-704236618 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -1694826617 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (874753257 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1406392228 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1406392165 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-278651568 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-2110236519 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(456274336 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1443993203 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1641171348 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * -219243277;
                    ClusterRenderData.flowTable8[(-339387482 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1217606471 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1030733378 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1620205003 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-898494167 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (1910188869 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-895149023 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (1030362753 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(225674384 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (218427329 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-833302021 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-421935678 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-703616298 * (-1507901333 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-993419689 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - -2010088112;
                    ClusterRenderData.flowTable8[(472623308 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (539071499 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1045687266 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-274288902 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-323824833 + (-1343124164 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 673823489 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1937492452 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1580255894 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1703016747 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-59648092 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1693966463 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(994660474 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1995187313 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1240350038 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1153903177 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(292749468 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (718945259 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -485512792 - (-1530967588 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[-644646775 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-644646856 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1071823227 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1967890034 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(986221206 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (25472603 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-1882328447 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-862502739 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1958180451 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + 736683471] = 338047899 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1506585609 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1753363253 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + 925083980] = (375429123 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (338440442 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(2104979780 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1036956905 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -695140584 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1781902932 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(905478300 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-1274075149 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 612636424 ^ (-675960604 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    return;
                }
lbl323:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-1592961821 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1799985933 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-786389567 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-2130863227 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-936258062 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1430858091 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 386837599 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (1881593521 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl327:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-2030943372 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-1252329231 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-973207019 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-1986988512 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[735346758 ^ (-948313964 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 1050694078 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1579994101 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl332:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(-421970063 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (-421970042 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = 735956368 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-389447951 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1680305824 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-784440241 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (1637716068 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-2036431505 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
lbl336:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[(164316967 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - (164316954 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (-321315710 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (769582263 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(-1184984327 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (-2098288333 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -839961563 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-1542911300 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl341:
                // 1 sources

                while (true) {
                    ClusterRenderData.flowTable8[-1353405712 ^ (1274676918 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = -456375948 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ (-2123776609 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ClusterRenderData.flowTable8[(1146722250 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (1954806519 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)] = (748859129 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) * (-2101798603 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                    ** continue;
                    break;
                }
            }
        }
        switch (v0 * (2116447597 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (248023277 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
            case 26: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
            case 30: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 23: {
                ** continue;
            }
            case 25: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 24: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 21: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 27: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 31: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 29: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 28: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    public static Object[] helper3() {
        block13: {
            if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) != 0) {
            }
            if ((var0 = (Object[])ClusterRenderData.helper9().get()) == null) {
                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
            } else {
                while (true) {
                    v0 = 503429355 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                        throw null;
                    }
                    break block13;
                    break;
                }
            }
            v0 = 1768710236 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            break block13;
lbl15:
            // 1 sources

            while (true) {
                var0 = new Object[ClusterRenderData.flowTable8[-1599184775 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (83879756 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)];
                ClusterRenderData.helper9().set(var0);
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl20:
            // 1 sources

            return var0;
        }
        if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
        }
        switch (v0 * (756906045 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-457363204 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
            case 0: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public String toString() {
        if ((opaqueSeed9 | 1) == 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) != 0) {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{ClusterRenderData.class, "r;o;i;g", "v1", "v2", "v3", "v4"}, this);
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void G() {
        block26: {
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-1599184833 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (1932409941 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var4_5 = System.identityHashCode(var7_2) ^ (1849857737 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var5_6 = var4_5 + (-1215160762 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            if ((ClusterRenderData.opaqueSeed10 & 0) != 0) {
            }
            v0 = var6_7 = System.identityHashCode(var7_2) + (299096924 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            if ((v0 | v0 ^ (-1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) + (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) == 0) break block26;
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
            }
            v1 = 538062936 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            ** GOTO lbl59
        }
        v1 = 1214887185 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl59
        throw null;
        {
            block27: {
                if (((var8_1 ^ (260892322 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) == 0) break block27;
                v1 = -459591310 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                ** GOTO lbl59
            }
            v1 = 80654499 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl59
            throw null;
            while (true) {
                v1 = 1636379294 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl59
                throw null;
            }
            {
                v1 = -2082427017 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl59
                throw null;
                while (true) {
                    v1 = 1045801865 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl59
                    throw null;
                }
                {
                    v1 = 1756181574 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl59
                    throw null;
                    {
                        v1 = -984109507 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        if (true) ** GOTO lbl59
                        block17: while (true) {
                            v1 = -1557909844 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                                throw null;
                            }
lbl59:
                            // 11 sources

                            switch (v1 * (-897269967 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (1254378333 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
                                case 2: 
                                case 5: {
                                    ClusterRenderData.v5 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                                    throw null;
                                }
                                case 4: {
                                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) continue block17;
                                    throw null;
                                }
                                case 8: {
                                    if (((var6_7 | -279329490 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (var6_7 & (-279329490 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) - (var6_7 + (-279329490 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) ** continue;
                                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) continue block16;
                                    throw null;
                                }
                                case 6: {
                                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                                    throw null;
                                }
                                case 1: {
                                    if ((var3_4 ^ var2_3 ^ (1932409941 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) continue block15;
                                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) continue block13;
                                    throw null;
                                }
                                case 7: {
                                    ClusterRenderData.v6 ^= -1;
                                    throw null;
                                }
                                case 3: {
                                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) continue block11;
                                    throw null;
                                }
                                case 9: {
                                    var1_8 = ClusterRenderData.helper1(this);
                                    ((Object[])SusScoreRenderer.helper5((int)(ClusterRenderData.flowTable8[-1599184805 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-1534077668 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)), null, null, (int)(ClusterRenderData.flowTable8[-1599184834 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (118038279 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))))[ClusterRenderData.flowTable8[-1599184835 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-194356457 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (ClusterRenderData.flowTable8[18] ^ (-2009845803 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[-1599184833 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (270963253 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))] = var1_8;
                                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) return;
                                    throw null;
                                }
                                case 0: {
                                    throw null;
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int hashCode() {
        if ((opaqueSeed9 | 1) == 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ClusterRenderData.class, "r;o;i;g", "v1", "v2", "v3", "v4"}, this);
    }

    /*
     * Unable to fully structure code
     */
    public void O() {
        block32: {
            block33: {
                if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) != 0) {
                }
                var8_1 = (int)System.nanoTime();
                var7_2 = new int[-1599184813 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9];
                var2_3 = System.identityHashCode(var7_2);
                var3_4 = var2_3 + (-1367570160 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                var4_5 = System.identityHashCode(var7_2) ^ (729062061 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                var5_6 = var4_5 ^ (869639459 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                var6_7 = System.identityHashCode(var7_2) + (1866960180 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                if ((var5_6 ^ var4_5 ^ (869639459 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) break block33;
                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                }
                v0 = 1677966693 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                break block32;
                throw new VerifyError(ClusterRenderData.stringPool1[-1599184817 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9]);
                while (true) {
                    v0 = ((var8_1 ^ 93900995) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0 ? 747101823 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 : 1213649763 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block32;
                    break;
                }
                while (true) {
                    v0 = 189936910 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block32;
                    break;
                }
                while (true) {
                    if ((ClusterRenderData.opaqueSeed10 & 0) != 0) {
                    }
                    v0 = 1704756568 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block32;
                    throw null;
                }
                while (true) {
                    v0 = -1234199311 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    break block32;
                    break;
                }
                return;
                {
                }
            }
            v0 = -276579382 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
                while (true) {
                    v0 = -2123696580 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block32;
                    throw null;
                }
                while (true) {
                    v0 = -1700748275 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block32;
                    throw null;
                }
lbl54:
                // 1 sources

                while (true) {
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl57:
                // 1 sources

                while (true) {
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl60:
                // 1 sources

                while (true) {
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl63:
                // 1 sources

                while (true) {
                    var1_8 = ClusterRenderData.helper5(this);
                    ((Object[])SusScoreRenderer.helper5((int)(ClusterRenderData.flowTable8[-1599184815 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (552871061 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)), null, null, (int)(ClusterRenderData.flowTable8[-1599184812 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ 328981270)))[ClusterRenderData.flowTable8[-1599184813 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (858066996 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (ClusterRenderData.flowTable8[-1599184810 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (2095527783 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[-1599184811 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (596883821 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))] = var1_8;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl68:
                // 1 sources

                while (true) {
                    ClusterRenderData.v11 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    throw null;
                }
lbl71:
                // 1 sources

                while (true) {
                    ClusterRenderData.v12 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    throw null;
                }
lbl74:
                // 1 sources

                while (true) {
                    v1 = var6_7;
                    if ((v1 | v1 ^ (-1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) + (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) == 0) ** continue;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
lbl79:
                // 1 sources

                while (true) {
                    if (((var6_7 | -1483479127 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) + (var6_7 & (-1483479127 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) - (var6_7 + (-1483479127 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) ** continue;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                    throw null;
                }
            }
        }
        switch (v0 * (403289939 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (1977086355 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
            case 8: {
                ** continue;
            }
            case 7: {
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
            case 1: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 2: 
            case 6: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper4(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block26: {
            if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) != 0) {
            }
            var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
            var19_5 = (int)System.nanoTime();
            var14_6 = var0;
            var15_7 = var1_1;
            var16_8 = var2_2;
            var17_9 = var3_3;
            var13_10 = new int[11];
            var8_11 = System.identityHashCode(var13_10);
            var9_12 = var8_11 ^ (-989355488 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            var10_13 = System.identityHashCode(var13_10) ^ (353505288 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var11_14 = var10_13 ^ (2052574501 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var12_15 = System.identityHashCode(var13_10) + (-1115367797 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var4_16 = var3_3.toCharArray();
            var5_17 = ClusterRenderData.flowTable8[-1599184799 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-1947341553 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
                while (true) {
                    if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    }
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(ClusterRenderData.flowTable8[-1599184789 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-740424207 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ (-212828566 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) {
                    v0 = 2139415015 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ var18_4;
                    break block26;
                }
                v0 = -1313066324 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ var18_4;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = 945927507 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ var18_4;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = -1882170663 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ var18_4;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block26;
                throw null;
            }
            while (true) {
                v0 = -1056493698 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ var18_4;
                break block26;
                break;
            }
lbl48:
            // 1 sources

            while (true) {
                v0 = 120217746 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ var18_4;
                break block26;
                break;
            }
            while (true) {
                v0 = 1704528408 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 ^ var18_4;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block26;
                throw null;
            }
lbl55:
            // 1 sources

            while (true) {
                ++var5_17;
                if (var12_15 + (-1929779848 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - var12_15 - (-1929779848 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) == 0) ** continue;
                ** continue;
                break;
            }
lbl59:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = (char)((char)((char)(-((char)((char)((char)((char)((char)((char)((char)(-((char)((char)(var4_16[v1] - (ClusterRenderData.flowTable8[-1599184796 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-325164598 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) - v1))) ^ (ClusterRenderData.flowTable8[-1599184797 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1715860212 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) ^ (ClusterRenderData.flowTable8[-1599184794 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-322626520 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) + v1) ^ v1) - (ClusterRenderData.flowTable8[-1599184795 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (349782540 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) - (ClusterRenderData.flowTable8[-1599184792 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1339130186 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))))) - (ClusterRenderData.flowTable8[-1599184793 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-591895130 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) + v1);
                var4_16[v1] = (char)((char)(-((char)((char)(v2 << (ClusterRenderData.flowTable8[-1599184790 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-122240005 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) | v2 >>> (ClusterRenderData.flowTable8[-1599184791 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ -240296675)) - v1))) + (ClusterRenderData.flowTable8[-1599184788 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-660071949 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)));
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl65:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl69:
            // 1 sources

            while (true) {
                ClusterRenderData.v13 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                throw null;
            }
lbl72:
            // 1 sources

            while (true) {
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
lbl75:
            // 1 sources

            while (true) {
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch ((v0 ^ var18_4) * (1515709505 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (653227456 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
            case 2: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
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
            case 6: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public ClusterRenderData(Set set, double d, double d2, List list) {
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state2 = set;
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state5 = d;
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state3 = d2;
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        this.state7 = list;
        if ((opaqueSeed9 | 1) != 0) {
            return;
        }
        throw null;
    }

    public static /* synthetic */ double helper5(ClusterRenderData clusterRenderData) {
        if ((opaqueSeed10 & 0) != 0) {
        }
        return clusterRenderData.state5;
    }

    /*
     * Unable to fully structure code
     */
    public static /* synthetic */ void p() {
        block168: {
            block167: {
                block166: {
                    block169: {
                        if ((ClusterRenderData.opaqueSeed10 & 0) != 0) {
                        }
                        var6 = (int)System.nanoTime();
                        var5_1 = new int[-1599184810 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9];
                        var0_2 = System.identityHashCode(var5_1);
                        var1_3 = var0_2 ^ (-101355694 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                        var2_4 = System.identityHashCode(var5_1) ^ (-1500529855 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                        var3_5 = var2_4 ^ (-1371612507 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                        if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                            throw null;
                        }
                        if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                        }
                        var4_6 = System.identityHashCode(var5_1) + (-1757834986 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
                        break block169;
                        while (true) {
                            if (((var6 ^ 837447462) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) {
                                v0 = 2077929683 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                                    throw null;
                                }
                                break block166;
                            }
                            v0 = -1464917675 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var7_7 = ClusterRenderData.stringPool10[ClusterRenderData.flowTable8[-1599184827 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1982450937 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)];
                            v1 = -1151267099 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block167;
                            throw null;
                        }
                        while (true) {
                            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                            }
                            if (((var6 ^ (-353095096 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) {
                                v1 = 1891810167 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                                    throw null;
                                }
                                break block167;
                            }
                            v1 = 698821334 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block167;
                            throw null;
                        }
                        while (true) {
                            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                            }
                            if (((var6 ^ -1620981986) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) {
                                v0 = 72178509 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                                break block166;
                            }
                            v0 = -1938020471 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            var8_8 = (ClusterRenderData.flowTable8[-1599184850 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1229876072 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (ClusterRenderData.flowTable8[-1599184851 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ -422533938)) * (ClusterRenderData.flowTable8[-1599184848 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1657668232 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[35] ^ (1914307958 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                            v2 = ((var6 ^ (41321151 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) & 1) != 0 ? -395390441 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9 : 868095498 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block168;
                            break;
                        }
lbl57:
                        // 1 sources

                        while (true) {
                            v0 = -778742351;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            if (((var6 ^ (142718696 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) {
                                v0 = 1392918609 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                                    throw null;
                                }
                                break block166;
                            }
                            v0 = -1759665633 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            var7_7 = ClusterRenderData.stringPool9[ClusterRenderData.flowTable8[-1599184859 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ -961282381];
                            v1 = -1989475462 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block167;
                            throw null;
                        }
lbl75:
                        // 1 sources

                        while (true) {
                            v0 = 935544453 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
                        throw new VerifyError(ClusterRenderData.stringPool2[-1599184816 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9]);
                        while (true) {
                            v0 = 1025628568 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            var8_8 = -((v3 << (ClusterRenderData.flowTable8[-1599184822 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1184273161 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) | v3 >>> (ClusterRenderData.flowTable8[-1599184823 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-507076477 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) - (ClusterRenderData.flowTable8[-1599184820 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1620230893 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) ^ (ClusterRenderData.flowTable8[-1599184821 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (113950345 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                            v2 = 561733211 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block168;
                            throw null;
                        }
                        throw new VerifyError(ClusterRenderData.stringPool3[-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9]);
                        while (true) {
                            v0 = 44789216 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
                        while (true) {
                            v0 = -1252976629 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
lbl98:
                        // 1 sources

                        while (true) {
                            var7_7 = ClusterRenderData.stringPool6[ClusterRenderData.flowTable8[-1599184837 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-1324798830 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)];
                            v1 = -636922136 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block167;
                            throw null;
                        }
                        while (true) {
                            v0 = -1716546672 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
                        throw new VerifyError(ClusterRenderData.stringPool4[-1599184815 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9]);
                        while (true) {
                            v0 = -206871497 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            var7_7 = ClusterRenderData.stringPool7[ClusterRenderData.flowTable8[-1599184840 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (932848805 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)];
                            v1 = -2116532979 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block167;
                            throw null;
                        }
                        throw new VerifyError(ClusterRenderData.stringPool5[-1599184814 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9]);
                        while (true) {
                            v1 = 2012006706;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block167;
                            throw null;
                        }
                        while (true) {
                            v0 = -116789430 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
lbl127:
                        // 1 sources

                        while (true) {
                            v0 = 2105287108 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            v2 = 1290815925 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block168;
                            throw null;
                        }
lbl135:
                        // 1 sources

                        while (true) {
                            var8_8 = (v4 >>> (ClusterRenderData.flowTable8[-1599184860 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-263498327 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) | v4 << (ClusterRenderData.flowTable8[-1599184861 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1344288780 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) ^ (ClusterRenderData.flowTable8[-1599184858 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-162643782 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                            v2 = -1775268440 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block168;
                            throw null;
                        }
lbl140:
                        // 1 sources

                        while (true) {
                            v0 = 569026500;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            v0 = 256698646 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
                        while (true) {
                            v0 = -1571746234 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            var8_8 = (v5 << (ClusterRenderData.flowTable8[-1599184844 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (793993436 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) | v5 >>> (ClusterRenderData.flowTable8[-1599184845 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-949623880 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))) * (ClusterRenderData.flowTable8[40] ^ (1936565680 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[-1599184843 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (399323084 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                            v2 = 1891279406 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block168;
                            throw null;
                        }
lbl156:
                        // 1 sources

                        while (true) {
                            v0 = 249485827 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
lbl160:
                        // 1 sources

                        while (true) {
                            var7_7 = ClusterRenderData.stringPool11[ClusterRenderData.flowTable8[-1599184824 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-499267345 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)];
                            v1 = -1895971261 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block167;
                            break;
                        }
                        while (true) {
                            v0 = 461395129 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
lbl168:
                        // 1 sources

                        while (true) {
                            var8_8 = (v6 >>> (ClusterRenderData.flowTable8[-1599184857 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1462985533 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) | v6 << (ClusterRenderData.flowTable8[-1599184854 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ 1573549283)) ^ (ClusterRenderData.flowTable8[-1599184855 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1078355437 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                            v2 = -2046993927 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block168;
                            throw null;
                        }
lbl173:
                        // 1 sources

                        while (true) {
                            v0 = -429361004 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
lbl177:
                        // 1 sources

                        while (true) {
                            v0 = -2011292550 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            v0 = 1214563643 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
lbl184:
                        // 1 sources

                        while (true) {
                            v0 = 1893376782 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                            while (true) {
                                v1 = 1106427301;
                                break block167;
                                break;
                            }
                            break;
                        }
                        while (true) {
                            v1 = 1664089358 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block167;
                            break;
                        }
                        while (true) {
                            var7_7 = ClusterRenderData.stringPool8[ClusterRenderData.flowTable8[48] ^ 348101057];
                            v1 = 825880863 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block167;
                            break;
                        }
                        while (true) {
                            v0 = 797516442;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            v0 = -574161570 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            var8_8 = (ClusterRenderData.flowTable8[43] ^ -1391905689) * (ClusterRenderData.flowTable8[-1599184838 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-1004202715 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[-1599184839 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-253552077 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[-1599184836 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-1123000764 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                            v2 = -688510675 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block168;
                            throw null;
                        }
                        while (true) {
                            v0 = 1603778311 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
                        while (true) {
                            v0 = -1074621791 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
                        while (true) {
                            v0 = -1259172612 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                            throw null;
                        }
lbl222:
                        // 2 sources

                        while (true) {
                            var8_8 = v7;
                            v2 = -818110996 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block168;
                            break;
                        }
                        while (true) {
                            v0 = 773966799 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
                        while (true) {
                            v0 = 713054818 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                            break block166;
                            break;
                        }
                    }
                    v0 = -1965377892 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                    throw null;
                    while (true) {
                        v1 = 919384076 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block167;
                        throw null;
                    }
lbl240:
                    // 1 sources

                    while (true) {
                        v0 = 569270220 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        break block166;
                        break;
                    }
                    while (true) {
                        v0 = 363557797 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) break block166;
                        throw null;
                    }
lbl247:
                    // 1 sources

                    while (true) {
                        if ((var3_5 ^ var2_4 ^ (-1371612507 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) ** continue;
                        ** continue;
                        break;
                    }
lbl251:
                    // 1 sources

                    return;
lbl253:
                    // 1 sources

                    while (true) {
                        v8 = (ClusterRenderData.flowTable8[-1599184867 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (367488055 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) + (ClusterRenderData.flowTable8[-1599184864 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (2114367119 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) - (ClusterRenderData.flowTable8[-1599184865 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1328521357 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                        v4 = v8 << (ClusterRenderData.flowTable8[-1599184862 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ -885846802) | v8 >>> (ClusterRenderData.flowTable8[-1599184863 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-2029779895 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                        ** continue;
                        break;
                    }
lbl257:
                    // 1 sources

                    throw null;
lbl259:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl262:
                    // 1 sources

                    while (true) {
                        if (var8_8 == 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl266:
                    // 1 sources

                    while (true) {
                        ClusterRenderData.v14 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        throw null;
                    }
lbl269:
                    // 1 sources

                    while (true) {
                        v9 = var7_7;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl273:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl276:
                    // 1 sources

                    while (true) {
                        v10 = var7_7;
                        throw null;
                    }
lbl279:
                    // 1 sources

                    while (true) {
                        if (var4_6 + (279029925 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - var4_6 - (279029925 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) == 0) ** continue;
                        ** continue;
                        break;
                    }
lbl283:
                    // 1 sources

                    while (true) {
                        if (var4_6 + (1382061170 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) - var4_6 - (1382061170 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) == 0) ** continue;
                        ** continue;
                        break;
                    }
lbl287:
                    // 1 sources

                    while (true) {
                        v5 = -(ClusterRenderData.flowTable8[-1599184846 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (779612275 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) + (ClusterRenderData.flowTable8[-1599184847 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (860752427 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9));
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl291:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl294:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl297:
                    // 1 sources

                    while (true) {
                        ** continue;
                        break;
                    }
lbl300:
                    // 1 sources

                    while (true) {
                        v11 = var4_6;
                        if ((v11 ^ v11) == 0) ** continue;
                        ** continue;
                        break;
                    }
lbl305:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl308:
                    // 1 sources

                    while (true) {
                        v12 = var8_8;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl312:
                    // 1 sources

                    while (true) {
                        if ((var1_3 ^ var0_2 ^ (-101355694 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl316:
                    // 1 sources

                    throw null;
lbl318:
                    // 1 sources

                    while (true) {
                        v6 = -(-(ClusterRenderData.flowTable8[-1599184856 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-1090779318 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)));
                        ** continue;
                        break;
                    }
lbl321:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl324:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl327:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl330:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl334:
                    // 1 sources

                    while (true) {
                        if ((var3_5 ^ var2_4 ^ (-1371612507 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) == 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl338:
                    // 1 sources

                    while (true) {
                        if ((var3_5 ^ var2_4 ^ 312475321) == 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl343:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl346:
                    // 1 sources

                    throw null;
lbl348:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl351:
                    // 1 sources

                    while (true) {
                        v13 = var4_6;
                        if (((v13 | v13 ^ (-1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) + (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl357:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl360:
                    // 1 sources

                    throw null;
lbl362:
                    // 1 sources

                    while (true) {
                        ClusterRenderData.v15 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        throw null;
                    }
lbl365:
                    // 1 sources

                    while (true) {
                        if ((var5_1.length ^ (-1599184810 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) ** continue;
                        ** continue;
                        break;
                    }
lbl368:
                    // 1 sources

                    while (true) {
                        if (var5_1 == var5_1) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl373:
                    // 1 sources

                    while (true) {
                        v3 = ClusterRenderData.flowTable8[-1599184825 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ -1372853423;
                        if ((var3_5 ^ var2_4 ^ (-1371612507 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) == 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl378:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl381:
                    // 1 sources

                    while (true) {
                        if ((var3_5 ^ var2_4 ^ (-1371612507 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) == 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl386:
                    // 1 sources

                    while (true) {
                        v14 = var7_7;
                        ClusterRenderData.v16 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        throw null;
                    }
lbl390:
                    // 1 sources

                    while (true) {
                        v7 = -1599184818 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl222
                        throw null;
                    }
lbl394:
                    // 1 sources

                    while (true) {
                        v7 = -1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl398:
                    // 1 sources

                    while (true) {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
lbl402:
                    // 1 sources

                    while (true) {
                        ** continue;
                        break;
                    }
                }
                switch (v0 * (-1675664497 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (1642210455 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
                    case 6: {
                        ** continue;
                    }
                    case 12: {
                        ** continue;
                    }
                    case 9: {
                        ** continue;
                    }
                    case 17: {
                        ** continue;
                    }
                    case 15: {
                        ** continue;
                    }
                    case 7: {
                        ** continue;
                    }
                    case 3: {
                        ** continue;
                    }
                    case 22: {
                        ** continue;
                    }
                    case 0: {
                        ** continue;
                    }
                    case 29: {
                        ** continue;
                    }
                    case 31: {
                        ** continue;
                    }
                    case 25: {
                        ** continue;
                    }
                    case 10: {
                        ** continue;
                    }
                    case 19: {
                        ** continue;
                    }
                    case 32: {
                        ** continue;
                    }
                    case 2: {
                        ** continue;
                    }
                    case 14: {
                        ** continue;
                    }
                    case 11: {
                        ** continue;
                    }
                    case 5: {
                        ** continue;
                    }
                    case 23: {
                        ** continue;
                    }
                    case 24: {
                        ** continue;
                    }
                    case 13: {
                        ** continue;
                    }
                    case 4: 
                    case 18: {
                        ** continue;
                    }
                    case 33: {
                        ** continue;
                    }
                    case 27: {
                        ** continue;
                    }
                    case 16: 
                    case 30: {
                        ** continue;
                    }
                    case 8: 
                    case 28: {
                        ** continue;
                    }
                    case 21: {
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
                }
                throw null;
            }
            switch (v1 * (-1543186347 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-2042568938 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
                case 1: {
                    ** continue;
                }
                case 8: {
                    ** continue;
                }
                case 4: {
                    ** continue;
                }
                case 9: {
                    ** continue;
                }
                case 5: {
                    ** continue;
                }
                case 3: {
                    ** continue;
                }
                case 10: {
                    ** continue;
                }
                case 2: {
                    ** continue;
                }
                case 0: 
                case 11: {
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
        switch (v2 * (-2078593189 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (376035315 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
            case 1: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 2: 
            case 3: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void I() {
        block17: {
            if ((ClusterRenderData.opaqueSeed10 & 0) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-1599184810 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 ^ (269717920 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var4_5 = System.identityHashCode(var7_2) ^ (-471644525 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var5_6 = var4_5 + (1106015967 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var6_7 = System.identityHashCode(var7_2) + (-2102068431 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            if ((var3_4 ^ var2_3 ^ (269717920 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) != 0) break block17;
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            v0 = -744640745;
            ** GOTO lbl42
        }
        v0 = -2058441428 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl42
        throw null;
        {
            block18: {
                if (((var8_1 ^ (-1409958209 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) & (-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) == 0) break block18;
                v0 = 2069143325 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                ** GOTO lbl42
            }
            v0 = 1630728414 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl42
            throw null;
            while (true) {
                v0 = 1664939753 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl42
                throw null;
                while (true) {
                    v0 = -2024229993 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                    if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl42
                    throw null;
                }
                break;
            }
            while (true) {
                v0 = 1832322392 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl42
                throw null;
            }
            {
                v0 = 2034964786 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
lbl42:
                // 9 sources

                switch (v0 * (-1402456815 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-1254545246 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
                    case 5: {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 2: {
                        if ((var7_2.length ^ (-1599184810 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ 1) != 0) ** continue;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 3: {
                        var1_8 = ClusterRenderData.helper8(this);
                        ((Object[])SusScoreRenderer.helper5((int)(ClusterRenderData.flowTable8[-1599184808 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ 781127700), null, null, (int)(ClusterRenderData.flowTable8[-1599184809 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (1904332292 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))))[ClusterRenderData.flowTable8[-1599184806 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ 1082755686 ^ (ClusterRenderData.flowTable8[-1599184807 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-1883811677 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[14] ^ 1231247985)] = var1_8;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) return;
                        throw null;
                    }
                    case 1: 
                    case 4: {
                        throw null;
                    }
                    case 6: {
                        if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) == 0) continue block13;
                        continue block13;
                    }
                    case 0: {
                        throw null;
                    }
                    case 7: {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) continue block9;
                        throw null;
                    }
                }
            }
        }
        throw null;
    }

    @Override
    public boolean equals(Object object) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 | 1) == 0) {
            throw null;
        }
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ClusterRenderData.class, "r;o;i;g", "v1", "v2", "v3", "v4"}, this, object);
    }

    /*
     * Exception decompiling
     */
    private static /* synthetic */ CallSite helper6(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [16[DOLOOP]], but top level block is 41[SIMPLE_IF_TAKEN]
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

    private static /* synthetic */ CallSite helper7(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        int n;
        if ((opaqueSeed9 | 1) == 0) {
        }
        char[] cArray = "\u0000\u0019Inconsistent flow at 7077\u0000\u001aInconsistent flow at 58478\u0000\u001aInconsistent flow at 24773\u0000\u001aInconsistent flow at 12477\u0000\u0019Inconsistent flow at 8356\u0000\u001aInconsistent flow at 56425".toCharArray();
        int n2 = cArray.length;
        String[] stringArray = new String[-1599184812 + opaqueSeed10 ^ opaqueSeed9];
        int n3 = -1599184818 + opaqueSeed10 ^ opaqueSeed9;
        for (int i = -1599184818 + opaqueSeed10 ^ opaqueSeed9; i < n2; i += n) {
            char c = cArray[i++];
            char c2 = cArray[i++];
            n = c << (-1599184834 + opaqueSeed10 ^ opaqueSeed9) | c2;
            char[] cArray2 = new char[n];
            int n4 = -1599184818 + opaqueSeed10 ^ opaqueSeed9;
            while (true) {
                if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
                }
                if (n4 >= n) break;
                cArray2[n4] = cArray[i + n4];
                ++n4;
            }
            if ((opaqueSeed10 & 0) != 0) {
            }
            stringArray[n3++] = new String(cArray2);
            Arrays.fill(cArray2, (char)(-1599184818 + opaqueSeed10 ^ opaqueSeed9));
            if ((opaqueSeed9 | 1) != 0) continue;
            throw null;
        }
        Arrays.fill(cArray, (char)0);
        MethodHandle methodHandle = MethodHandles.constant(String[].class, stringArray);
        return new ConstantCallSite(methodHandle);
    }

    public static /* synthetic */ double helper8(ClusterRenderData clusterRenderData) {
        if ((opaqueSeed10 & 0) != 0) {
        }
        return clusterRenderData.state3;
    }

    /*
     * Exception decompiling
     */
    public static /* synthetic */ void x() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [8 : 3230->3283)] java.lang.Throwable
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

    public static /* synthetic */ ThreadLocal helper9() {
        if ((opaqueSeed9 | 1) == 0) {
        }
        return threadState1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public void R() {
        block23: {
            if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) != 0) {
            }
            var8_1 = (int)System.nanoTime();
            var7_2 = new int[-1599184828 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9];
            var2_3 = System.identityHashCode(var7_2);
            var3_4 = var2_3 + (900847679 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var4_5 = System.identityHashCode(var7_2) ^ (-1369335694 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            var5_6 = var4_5 ^ (-471916603 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9);
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            var6_7 = System.identityHashCode(var7_2) + -872928459;
            if (var3_4 - var2_3 - -1794312173 == 0) break block23;
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
            if ((ClusterRenderData.opaqueSeed10 & 0) != 0) {
            }
            v0 = -1286311359;
            ** GOTO lbl43
        }
        v0 = 898812960 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl43
        throw null;
        while (true) {
            if (((var8_1 ^ -757559056) & 1) != 0) {
                v0 = 1653559959 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                    throw null;
                }
            } else {
                if ((ClusterRenderData.opaqueSeed9 ^ ClusterRenderData.opaqueSeed9) != 0) {
                }
                v0 = 750798393 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            }
            ** GOTO lbl43
            break;
        }
        while (true) {
            v0 = 996493859 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl43
            throw null;
        }
        {
            v0 = 519948342 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
            if ((ClusterRenderData.opaqueSeed9 | 1) == 0) {
                throw null;
            }
lbl43:
            // 7 sources

            block12: while (true) lbl-1000:
            // 3 sources

            {
                switch (v0 * (-400566503 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9) ^ (-102901668 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) {
                    case 3: {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 6: {
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** continue;
                        throw null;
                    }
                    case 2: {
                        v0 = 1573704852 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) ** GOTO lbl-1000
                        throw null;
                    }
                    case 5: {
                        var1_8 = ClusterRenderData.helper10(this);
                        ((Object[])SusScoreRenderer.helper5((int)(ClusterRenderData.flowTable8[-1599184818 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-796048995 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)), null, null, (int)(ClusterRenderData.flowTable8[-1599184819 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-2055386304 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))))[ClusterRenderData.flowTable8[-1599184816 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ -130424371 ^ (ClusterRenderData.flowTable8[-1599184817 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (971777855 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9)) ^ (ClusterRenderData.flowTable8[-1599184814 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9] ^ (-872797875 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9))] = var1_8;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) {
                            if ((ClusterRenderData.opaqueSeed10 & 0) == 0) return;
                            return;
                        }
                        throw null;
                    }
                    case 4: {
                        v1 = var6_7;
                        if ((v1 ^ v1) == 0) continue block11;
                        v0 = -1450774468;
                        if ((ClusterRenderData.opaqueSeed9 | 1) != 0) continue block12;
                        throw null;
                    }
                    case 1: 
                    case 7: {
                        ClusterRenderData.v21 ^= -1684087829 + ClusterRenderData.opaqueSeed10 ^ ClusterRenderData.opaqueSeed9;
                        throw null;
                    }
                    case 0: {
                        throw null;
                    }
                }
                break;
            }
        }
        throw null;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        stringPool12 = ClusterRenderData.initStringPool22();
        stringPool11 = ClusterRenderData.initStringPool21();
        stringPool10 = ClusterRenderData.initStringPool20();
        stringPool9 = ClusterRenderData.initStringPool19();
        stringPool8 = ClusterRenderData.initStringPool18();
        stringPool7 = ClusterRenderData.initStringPool17();
        stringPool6 = ClusterRenderData.initStringPool16();
        stringPool5 = ClusterRenderData.initStringPool15();
        stringPool4 = ClusterRenderData.initStringPool14();
        stringPool3 = ClusterRenderData.initStringPool13();
        stringPool2 = ClusterRenderData.initStringPool12();
        stringPool1 = ClusterRenderData.initStringPool11();
        opaqueSeed11 = 7740317714128335905L;
        opaqueSeed10 = 1641636323;
        opaqueSeed9 = 42451505;
        ClusterRenderData.helper2();
        threadState1 = new ThreadLocal<T>();
        ClusterRenderData.x();
        state6 = (Integer)ClusterRenderData.helper3()[flowTable8[22] ^ (-339199295 + opaqueSeed10 ^ opaqueSeed9) ^ (flowTable8[-1599184829 + opaqueSeed10 ^ opaqueSeed9] ^ (1571589289 + opaqueSeed10 ^ opaqueSeed9)) ^ (flowTable8[-1599184826 + opaqueSeed10 ^ opaqueSeed9] ^ 0x74300020)];
        state4 = (flowTable8[-1599184831 + opaqueSeed10 ^ opaqueSeed9] ^ (-342864400 + opaqueSeed10 ^ opaqueSeed9)) + ChunkRegion.state1 ^ ChunkRegion.state1 * (flowTable8[-1599184830 + opaqueSeed10 ^ opaqueSeed9] ^ 0x60AB9AEE);
    }

    public static /* synthetic */ Set helper10(ClusterRenderData clusterRenderData) {
        if ((opaqueSeed9 ^ opaqueSeed9) != 0) {
        }
        return clusterRenderData.state2;
    }

    private static /* synthetic */ int $j8910a917(int n) {
        return (n ^ 0xFB341F3F) + 1331390586;
    }

    private static /* synthetic */ String[] initStringPool11() {
        return new String[]{"Inconsistent flow at 7077", "Inconsistent flow at 58478", "Inconsistent flow at 24773", "Inconsistent flow at 12477", "Inconsistent flow at 8356", "Inconsistent flow at 56425"};
    }

    private static /* synthetic */ String[] initStringPool12() {
        return new String[]{"Inconsistent flow at 7077", "Inconsistent flow at 58478", "Inconsistent flow at 24773", "Inconsistent flow at 12477", "Inconsistent flow at 8356", "Inconsistent flow at 56425"};
    }

    private static /* synthetic */ String[] initStringPool13() {
        return new String[]{"Inconsistent flow at 7077", "Inconsistent flow at 58478", "Inconsistent flow at 24773", "Inconsistent flow at 12477", "Inconsistent flow at 8356", "Inconsistent flow at 56425"};
    }

    private static /* synthetic */ String[] initStringPool14() {
        return new String[]{"Inconsistent flow at 7077", "Inconsistent flow at 58478", "Inconsistent flow at 24773", "Inconsistent flow at 12477", "Inconsistent flow at 8356", "Inconsistent flow at 56425"};
    }

    private static /* synthetic */ String[] initStringPool15() {
        return new String[]{"Inconsistent flow at 7077", "Inconsistent flow at 58478", "Inconsistent flow at 24773", "Inconsistent flow at 12477", "Inconsistent flow at 8356", "Inconsistent flow at 56425"};
    }

    private static /* synthetic */ String[] initStringPool16() {
        return new String[]{"scanRadius", "geodeBias", "maxHoleDepth", "minSuspicion", "alertLevel", "region.key"};
    }

    private static /* synthetic */ String[] initStringPool17() {
        return new String[]{"scanRadius", "geodeBias", "maxHoleDepth", "minSuspicion", "alertLevel", "region.key"};
    }

    private static /* synthetic */ String[] initStringPool18() {
        return new String[]{"scanRadius", "geodeBias", "maxHoleDepth", "minSuspicion", "alertLevel", "region.key"};
    }

    private static /* synthetic */ String[] initStringPool19() {
        return new String[]{"scanRadius", "geodeBias", "maxHoleDepth", "minSuspicion", "alertLevel", "region.key"};
    }

    private static /* synthetic */ String[] initStringPool20() {
        return new String[]{"scanRadius", "geodeBias", "maxHoleDepth", "minSuspicion", "alertLevel", "region.key"};
    }

    private static /* synthetic */ String[] initStringPool21() {
        return new String[]{"scanRadius", "geodeBias", "maxHoleDepth", "minSuspicion", "alertLevel", "region.key"};
    }

    private static /* synthetic */ String[] initStringPool22() {
        return new String[]{"Inconsistent flow at 7077", "Inconsistent flow at 58478", "Inconsistent flow at 24773", "Inconsistent flow at 12477", "Inconsistent flow at 8356", "Inconsistent flow at 56425"};
    }
}
