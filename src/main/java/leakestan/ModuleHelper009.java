/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  meteordevelopment.meteorclient.events.game.GameJoinedEvent
 *  meteordevelopment.meteorclient.events.game.GameLeftEvent
 *  meteordevelopment.meteorclient.events.packets.PacketEvent$Receive
 *  meteordevelopment.meteorclient.events.render.Render3DEvent
 *  meteordevelopment.meteorclient.events.world.BlockUpdateEvent
 *  meteordevelopment.meteorclient.utils.render.color.Color
 *  net.minecraft.class_1923
 *  net.minecraft.class_1937
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2636
 *  net.minecraft.class_2680
 *  net.minecraft.class_2746
 *  net.minecraft.class_2818
 */
package leakestan;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import leakestan.AmethystEspModule;
import leakestan.BaseFinderModule;
import leakestan.ClusterAnalyzerModule;
import leakestan.FossilRadarModule;
import leakestan.HashReportModule;
import leakestan.LightChunkModule;
import leakestan.MinecartTrackerModule;
import leakestan.ModuleEnum005;
import leakestan.ModuleEnum008;
import leakestan.ModuleHelper001;
import leakestan.ModuleHelper003;
import leakestan.ModuleHelper004;
import leakestan.ModuleHelper006;
import leakestan.ModuleHelper007;
import leakestan.ModuleHelper011;
import leakestan.ModuleHelper012;
import leakestan.ModuleHelper013;
import leakestan.ModuleHelper014;
import leakestan.RecordData001;
import leakestan.RecordData002;
import leakestan.RecordData003;
import leakestan.SpawnerNotifierModule;
import leakestan.StorageEspModule;
import leakestan.TextOverlayModule;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2636;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_2818;

public final class ModuleHelper009 {
    private static int[] flowTable1;
    private static final /* synthetic */ int opaqueSeed2;
    private static final /* synthetic */ int opaqueSeed3;
    private static /* synthetic */ long opaqueSeed4;
    private static /* synthetic */ String[] stringPool1;

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper1(MethodHandles.Lookup var0, String var1_1, MethodType var2_2, String var3_3) {
        block29: {
            if ((ModuleHelper009.opaqueSeed3 & 0) != 0) {
            }
            var18_4 = var1_1.hashCode() ^ System.identityHashCode(var0);
            var19_5 = (int)System.nanoTime();
            var14_6 = var0;
            var15_7 = var1_1;
            var16_8 = var2_2;
            var17_9 = var3_3;
            var13_10 = new int[-1487667807 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2];
            var8_11 = System.identityHashCode(var13_10);
            var9_12 = var8_11 + 824395892;
            if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                throw null;
            }
            if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
            }
            var10_13 = System.identityHashCode(var13_10) ^ (-957861790 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
            var11_14 = var10_13 ^ (18147611 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
            var12_15 = System.identityHashCode(var13_10) + (-1914390119 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
            var4_16 = var3_3.toCharArray();
            if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                throw null;
            }
            if ((ModuleHelper009.opaqueSeed2 ^ ModuleHelper009.opaqueSeed2) != 0) {
            }
            var5_17 = ModuleHelper009.flowTable1[119] ^ (189921963 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
            if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                throw null;
                while (true) {
                    if ((ModuleHelper009.opaqueSeed3 & 0) != 0) {
                    }
                    var6_18 = new String(var4_16);
                    Arrays.fill(var4_16, (char)(ModuleHelper009.flowTable1[-1487667940 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (638234920 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)));
                    var7_19 = MethodHandles.constant(String.class, var6_18);
                    return new ConstantCallSite(var7_19);
                }
            }
            while (true) {
                if (((var19_5 ^ -839840931) & (-1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) != 0) {
                    v0 = -1652681794 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ var18_4;
                    if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                        throw null;
                    }
                    break block29;
                }
                v0 = 1548826410 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ var18_4;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block29;
                throw null;
            }
            while (true) {
                v0 = -342439224 ^ var18_4;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block29;
                throw null;
            }
lbl51:
            // 1 sources

            while (true) {
                v0 = 1304027033 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ var18_4;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block29;
                throw null;
                while (true) {
                    v0 = -315330741 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ var18_4;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block29;
                    throw null;
                }
                break;
            }
            while (true) {
                v0 = 210632453 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ var18_4;
                break block29;
                break;
            }
            while (true) {
                v0 = 776031199 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ var18_4;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block29;
                throw null;
            }
lbl66:
            // 1 sources

            while (true) {
                ModuleHelper009.v1 ^= -399314519 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                throw null;
            }
lbl69:
            // 1 sources

            while (true) {
                v1 = var5_17;
                v2 = (char)((char)((char)(var4_16[v1] ^ (ModuleHelper009.flowTable1[-1487667924 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (865520554 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) ^ (ModuleHelper009.flowTable1[-1487667925 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-1123058617 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) ^ (ModuleHelper009.flowTable1[-1487667922 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (705399576 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)));
                v3 = (char)((char)(v2 >>> (ModuleHelper009.flowTable1[-1487667923 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ -303553427) | v2 << (ModuleHelper009.flowTable1[-1487667928 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-761849007 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) ^ (ModuleHelper009.flowTable1[-1487667929 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (2045260169 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)));
                v4 = (char)((char)((char)(v3 >>> (ModuleHelper009.flowTable1[-1487667926 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (1511312149 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) | v3 << (ModuleHelper009.flowTable1[-1487667927 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-1871122053 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) + v1) - (ModuleHelper009.flowTable1[-1487667932 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-787263672 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)));
                v5 = (char)((char)((char)((char)(v4 << (ModuleHelper009.flowTable1[-1487667933 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-1741310485 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) | v4 >>> (ModuleHelper009.flowTable1[-1487667930 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-1211393344 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) + (ModuleHelper009.flowTable1[-1487667931 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-1843140659 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) ^ v1) ^ v1);
                var4_16[v1] = -((char)((char)((char)((char)(-((char)((char)(v5 >>> (ModuleHelper009.flowTable1[-1487667936 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-47899826 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) | v5 << (ModuleHelper009.flowTable1[-1487667937 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-1932851922 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) - v1))) + v1) ^ (ModuleHelper009.flowTable1[134] ^ (1433315920 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))) + (ModuleHelper009.flowTable1[-1487667935 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-627874979 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2))));
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl78:
            // 1 sources

            while (true) {
                ++var5_17;
                v6 = var12_15;
                if (((v6 | v6 ^ (-399314519 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) + (-1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) ^ (-1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) != 0) ** continue;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl84:
            // 1 sources

            while (true) {
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl87:
            // 1 sources

            while (true) {
                if (var5_17 >= var4_16.length) ** continue;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
        }
        switch ((v0 ^ var18_4) * (1040769365 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) ^ (-1032842547 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) {
            case 4: {
                ** continue;
            }
            case 6: {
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
            case 1: 
            case 5: {
                ** continue;
            }
        }
        throw null;
    }

    public static /* synthetic */ Object helper2(int n, Object object, Object[] objectArray, int n2) {
        if ((opaqueSeed3 & 0) != 0) {
        }
        switch (n ^ n2 * (flowTable1[-1487667804 + opaqueSeed3 ^ opaqueSeed2] ^ (1600095906 + opaqueSeed3 ^ opaqueSeed2))) {
            case -2146484230: {
                MinecartTrackerModule.S(objectArray);
                return null;
            }
            case -2133075242: {
                ((ModuleHelper013)object).S(objectArray);
                return null;
            }
            case -2123917770: {
                if ((opaqueSeed3 & 0) != 0) {
                }
                ((RecordData001)object).dC();
                return null;
            }
            case -2117268846: {
                ((ClusterAnalyzerModule)((Object)object)).s(objectArray);
                return null;
            }
            case -2092469894: {
                if ((opaqueSeed3 & 0) != 0) {
                }
                ((RecordData001)object).jB();
                return null;
            }
            case -2089402711: {
                ((ModuleHelper004)object).D(objectArray);
                return null;
            }
            case -2089297568: {
                ((ModuleHelper012)object).t();
                return null;
            }
            case -2027326937: {
                ((MinecartTrackerModule)((Object)object)).R(objectArray);
                return null;
            }
            case -1949689613: {
                if ((opaqueSeed2 | 1) == 0) {
                }
                ((ClusterAnalyzerModule)((Object)object)).L((List)objectArray[flowTable1[-1487667805 + opaqueSeed3 ^ opaqueSeed2] ^ (-9387192 + opaqueSeed3 ^ opaqueSeed2)], (int)((Integer)objectArray[flowTable1[-1487667802 + opaqueSeed3 ^ opaqueSeed2] ^ 0x13EF082D]));
                return null;
            }
            case -1901749367: {
                return ((StorageEspModule)((Object)object)).getInfoString();
            }
            case -1884750038: {
                ((RecordData003)object).QN();
                return null;
            }
            case -1883783909: {
                ((SpawnerNotifierModule)((Object)object)).u((String)objectArray[flowTable1[-1487667803 + opaqueSeed3 ^ opaqueSeed2] ^ (-4426508 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1865584342: {
                ((BaseFinderModule)((Object)object)).y();
                return null;
            }
            case -1850572262: {
                ((AmethystEspModule)((Object)object)).onBlockUpdateEvent((BlockUpdateEvent)objectArray[flowTable1[-1487667808 + opaqueSeed3 ^ opaqueSeed2] ^ (416870013 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1847188341: {
                ((SpawnerNotifierModule)((Object)object)).y(objectArray);
                return null;
            }
            case -1844655344: {
                ((ClusterAnalyzerModule)((Object)object)).E((class_1937)objectArray[flowTable1[-1487667809 + opaqueSeed3 ^ opaqueSeed2] ^ 0x559DCA9], (class_2818)objectArray[flowTable1[-1487667806 + opaqueSeed3 ^ opaqueSeed2] ^ (-342373040 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -1835352333: {
                ((ModuleHelper013)object).T();
                return null;
            }
            case -1824089547: {
                BaseFinderModule.t();
                return null;
            }
            case -1819977848: {
                ((BaseFinderModule)((Object)object)).o(objectArray);
                return null;
            }
            case -1814625587: {
                return ((SpawnerNotifierModule)((Object)object)).getInfoString();
            }
            case -1805541174: {
                ((HashReportModule)((Object)object)).h(objectArray);
                return null;
            }
            case -1775399099: {
                return ModuleHelper011.helper4();
            }
            case -1771054473: {
                ((ModuleHelper011)object).o();
                return null;
            }
            case -1771040616: {
                ClusterAnalyzerModule.T(objectArray);
                return null;
            }
            case -1747988918: {
                ((SpawnerNotifierModule)((Object)object)).V();
                return null;
            }
            case -1725389059: {
                return RecordData002.helper6();
            }
            case -1721103598: {
                return AmethystEspModule.helper19();
            }
            case -1710767672: {
                ModuleEnum005.f();
                return null;
            }
            case -1703698469: {
                RecordData002.W(objectArray);
                return null;
            }
            case -1703510204: {
                return ((MinecartTrackerModule)((Object)object)).getInfoString();
            }
            case -1703383336: {
                BaseFinderModule.X(objectArray);
                return null;
            }
            case -1701860872: {
                HashReportModule.Z();
                return null;
            }
            case -1685493938: {
                ((RecordData001)object).di();
                return null;
            }
            case -1679306588: {
                return BaseFinderModule.q((class_2248)objectArray[flowTable1[-1487667807 + opaqueSeed3 ^ opaqueSeed2] ^ (1040663773 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -1651400373: {
                RecordData003.P(objectArray);
                return null;
            }
            case -1625686206: {
                ((FossilRadarModule)((Object)object)).H(objectArray);
                return null;
            }
            case -1620123195: {
                ((ModuleHelper001)object).G(objectArray);
                return null;
            }
            case -1610693260: {
                return ModuleEnum008.b();
            }
            case -1609194551: {
                StorageEspModule.x(objectArray);
                return null;
            }
            case -1591350407: {
                ((BaseFinderModule)((Object)object)).M();
                return null;
            }
            case -1587520167: {
                AmethystEspModule.w();
                return null;
            }
            case -1572322940: {
                ((ModuleHelper003)object).M(objectArray);
                return null;
            }
            case -1541468499: {
                return RecordData003.helper3();
            }
            case -1522260067: {
                ((SpawnerNotifierModule)((Object)object)).onGameJoined((GameJoinedEvent)objectArray[flowTable1[-1487667812 + opaqueSeed3 ^ opaqueSeed2] ^ (1553897675 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1484438298: {
                return TextOverlayModule.helper10();
            }
            case -1471112528: {
                ((BaseFinderModule)((Object)object)).k();
                return null;
            }
            case -1370244542: {
                return ((FossilRadarModule)((Object)object)).getInfoString();
            }
            case -1365296957: {
                ((HashReportModule)((Object)object)).Q(objectArray);
                return null;
            }
            case -1358817345: {
                ((BaseFinderModule)((Object)object)).U((class_2680)objectArray[flowTable1[-1487667813 + opaqueSeed3 ^ opaqueSeed2] ^ (1131701027 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1345475100: {
                ((HashReportModule)((Object)object)).L(objectArray);
                return null;
            }
            case -1340298944: {
                FossilRadarModule.p(objectArray);
                return null;
            }
            case -1256436394: {
                ((BaseFinderModule)((Object)object)).C(objectArray);
                return null;
            }
            case -1246650550: {
                return ModuleEnum008.n();
            }
            case -1230129729: {
                AmethystEspModule.lambda$new$0(objectArray);
                return null;
            }
            case -1230114926: {
                ((FossilRadarModule)((Object)object)).onPacketReceive((PacketEvent.Receive)objectArray[flowTable1[10] ^ (982850391 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1192983697: {
                ((AmethystEspModule)((Object)object)).G();
                return null;
            }
            case -1163475399: {
                return RecordData001.helper4();
            }
            case -1154407893: {
                BaseFinderModule.d((class_2680)objectArray[flowTable1[11] ^ (-131120767 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1151930525: {
                return StorageEspModule.helper9();
            }
            case -1143867154: {
                HashReportModule.A(objectArray);
                return null;
            }
            case -1107485373: {
                ((RecordData001)object).dn();
                return null;
            }
            case -1104942259: {
                BaseFinderModule.V();
                return null;
            }
            case -1099952381: {
                AmethystEspModule.U((Integer)objectArray[flowTable1[12] ^ (-264521548 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667817 + opaqueSeed3 ^ opaqueSeed2] ^ (-1300349431 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -1099102132: {
                FossilRadarModule.Y();
                return null;
            }
            case -1072392365: {
                ((RecordData003)object)._W();
                return null;
            }
            case -1061330812: {
                LightChunkModule.Y();
                return null;
            }
            case -1026040095: {
                return ((HashReportModule)((Object)object)).z((Integer)objectArray[flowTable1[-1487667814 + opaqueSeed3 ^ opaqueSeed2] ^ (1029717441 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -1000008949: {
                MinecartTrackerModule.lambda$scan$1(objectArray);
                return null;
            }
            case -987587732: {
                return ModuleEnum008.B();
            }
            case -978454053: {
                ((BaseFinderModule)((Object)object)).r((ModuleHelper014)objectArray[flowTable1[-1487667815 + opaqueSeed3 ^ opaqueSeed2] ^ 0x525AE7DF], (Set)objectArray[flowTable1[-1487667820 + opaqueSeed3 ^ opaqueSeed2] ^ 0xBFF0D1DF], (class_2680)objectArray[flowTable1[-1487667821 + opaqueSeed3 ^ opaqueSeed2] ^ (2045019546 + opaqueSeed3 ^ opaqueSeed2)], (class_2338)objectArray[flowTable1[-1487667818 + opaqueSeed3 ^ opaqueSeed2] ^ (-1212289575 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -961600583: {
                BaseFinderModule.d((Color)objectArray[flowTable1[-1487667819 + opaqueSeed3 ^ opaqueSeed2] ^ (-725924109 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667824 + opaqueSeed3 ^ opaqueSeed2] ^ (520712429 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667825 + opaqueSeed3 ^ opaqueSeed2] ^ (-1243000665 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667822 + opaqueSeed3 ^ opaqueSeed2] ^ (990783370 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667823 + opaqueSeed3 ^ opaqueSeed2] ^ 0xBA2FC776]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -959542878: {
                ((ClusterAnalyzerModule)((Object)object)).O(objectArray);
                return null;
            }
            case -942896516: {
                return ModuleEnum008.V();
            }
            case -933002059: {
                ((RecordData003)object).Qv();
                return null;
            }
            case -927279656: {
                ((RecordData002)object).Ih();
                return null;
            }
            case -897104807: {
                RecordData001.S(objectArray);
                return null;
            }
            case -859343192: {
                ((HashReportModule)((Object)object)).D(objectArray);
                return null;
            }
            case -836600897: {
                ((ModuleHelper011)object).B();
                return null;
            }
            case -814057461: {
                ((BaseFinderModule)((Object)object)).g(objectArray);
                return null;
            }
            case -813131869: {
                return FossilRadarModule.helper11();
            }
            case -811045947: {
                ((BaseFinderModule)((Object)object)).lambda$removeContribution$0((RecordData003)objectArray[flowTable1[-1487667828 + opaqueSeed3 ^ opaqueSeed2] ^ (501942689 + opaqueSeed3 ^ opaqueSeed2)], (class_1923)objectArray[flowTable1[-1487667829 + opaqueSeed3 ^ opaqueSeed2] ^ (-348262315 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -788058204: {
                ((ClusterAnalyzerModule)((Object)object)).v(objectArray);
                return null;
            }
            case -767220741: {
                return MinecartTrackerModule.helper1();
            }
            case -752855219: {
                return ModuleEnum008.C();
            }
            case -748296065: {
                ModuleHelper011.u();
                return null;
            }
            case -696274745: {
                ModuleEnum008.v();
                return null;
            }
            case -662830505: {
                ((BaseFinderModule)((Object)object)).U((Render3DEvent)objectArray[flowTable1[-1487667826 + opaqueSeed3 ^ opaqueSeed2] ^ (-1252115758 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667827 + opaqueSeed3 ^ opaqueSeed2] ^ (1391813266 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667832 + opaqueSeed3 ^ opaqueSeed2] ^ (1659197385 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[29] ^ (1724048914 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667830 + opaqueSeed3 ^ opaqueSeed2] ^ (-921980830 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[31] ^ (-1084098069 + opaqueSeed3 ^ opaqueSeed2)], (Boolean)objectArray[flowTable1[-1487667836 + opaqueSeed3 ^ opaqueSeed2] ^ (-2008067203 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[33] ^ (-1233549561 + opaqueSeed3 ^ opaqueSeed2)], (Long)objectArray[flowTable1[-1487667834 + opaqueSeed3 ^ opaqueSeed2] ^ (1014545287 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -660819794: {
                ((HashReportModule)((Object)object)).d(objectArray);
                return null;
            }
            case -656469236: {
                ((ModuleHelper013)object).u();
                return null;
            }
            case -645261586: {
                return LightChunkModule.helper7();
            }
            case -569499781: {
                ((ClusterAnalyzerModule)((Object)object)).W();
                return null;
            }
            case -555366904: {
                return ModuleEnum008.O();
            }
            case -551650710: {
                ((AmethystEspModule)((Object)object)).Y(objectArray);
                return null;
            }
            case -543119930: {
                ((ModuleHelper013)object).A();
                return null;
            }
            case -504860252: {
                LightChunkModule.y();
                return null;
            }
            case -495425780: {
                ((ClusterAnalyzerModule)((Object)object)).P();
                return null;
            }
            case -479071379: {
                return ModuleEnum008.values();
            }
            case -460358696: {
                ((BaseFinderModule)((Object)object)).N(objectArray);
                return null;
            }
            case -436344103: {
                ((ClusterAnalyzerModule)((Object)object)).R(objectArray);
                return null;
            }
            case -405157467: {
                MinecartTrackerModule.lambda$onActivate$0(objectArray);
                return null;
            }
            case -376998105: {
                ClusterAnalyzerModule.j(objectArray);
                return null;
            }
            case -373076538: {
                MinecartTrackerModule.v(objectArray);
                return null;
            }
            case -359547526: {
                ((HashReportModule)((Object)object)).T((ModuleEnum008)((Object)objectArray[flowTable1[-1487667835 + opaqueSeed3 ^ opaqueSeed2] ^ 0x19CBFEFD]), (Integer)objectArray[flowTable1[-1487667840 + opaqueSeed3 ^ opaqueSeed2] ^ (-1911836156 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case -326598997: {
                ModuleHelper006.o();
                return null;
            }
            case -314953255: {
                return BaseFinderModule.helper22();
            }
            case -289224390: {
                BaseFinderModule.lambda$rebuildScanOrder$0(objectArray);
                return null;
            }
            case -258354483: {
                ((HashReportModule)((Object)object)).M(objectArray);
                return null;
            }
            case -244864960: {
                ((HashReportModule)((Object)object)).B(objectArray);
                return null;
            }
            case -239483692: {
                ((TextOverlayModule)((Object)object)).V(objectArray);
                return null;
            }
            case -226098854: {
                ((ModuleHelper013)object).O();
                return null;
            }
            case -205614494: {
                return ModuleEnum008.O((byte[])objectArray[flowTable1[-1487667841 + opaqueSeed3 ^ opaqueSeed2] ^ (1896420801 + opaqueSeed3 ^ opaqueSeed2)], (byte[])objectArray[flowTable1[-1487667838 + opaqueSeed3 ^ opaqueSeed2] ^ (-48918355 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667839 + opaqueSeed3 ^ opaqueSeed2] ^ (1004456136 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -199055570: {
                return ((HashReportModule)((Object)object)).J((String)objectArray[flowTable1[-1487667844 + opaqueSeed3 ^ opaqueSeed2] ^ 0xF3F15FF3], (Integer)objectArray[flowTable1[-1487667845 + opaqueSeed3 ^ opaqueSeed2] ^ (69814923 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -192052719: {
                ((AmethystEspModule)((Object)object)).i();
                return null;
            }
            case -185917876: {
                ((MinecartTrackerModule)((Object)object)).T(objectArray);
                return null;
            }
            case -184538590: {
                ((ModuleHelper001)object).B(objectArray);
                return null;
            }
            case -177114284: {
                ((BaseFinderModule)((Object)object)).A(objectArray);
                return null;
            }
            case -176649448: {
                ((BaseFinderModule)((Object)object)).q();
                return null;
            }
            case -162063756: {
                ((AmethystEspModule)((Object)object)).y(objectArray);
                return null;
            }
            case -128339087: {
                ((BaseFinderModule)((Object)object)).r((class_1923)objectArray[flowTable1[-1487667842 + opaqueSeed3 ^ opaqueSeed2] ^ (1590012231 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667843 + opaqueSeed3 ^ opaqueSeed2] ^ (481254706 + opaqueSeed3 ^ opaqueSeed2)], (ModuleHelper007)objectArray[flowTable1[-1487667848 + opaqueSeed3 ^ opaqueSeed2] ^ (-2012422153 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case -80507161: {
                ((BaseFinderModule)((Object)object)).e();
                return null;
            }
            case -73519881: {
                return ((HashReportModule)((Object)object)).c((Integer)objectArray[flowTable1[-1487667849 + opaqueSeed3 ^ opaqueSeed2] ^ 0x615DF9FF]);
            }
            case -70650273: {
                MinecartTrackerModule.B();
                return null;
            }
            case -31233004: {
                return ModuleEnum008.valueOf((String)objectArray[flowTable1[-1487667846 + opaqueSeed3 ^ opaqueSeed2] ^ (-1188380322 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case -9344655: {
                return ModuleEnum008.r();
            }
            case -4213329: {
                ((BaseFinderModule)((Object)object)).n(objectArray);
                return null;
            }
            case 2940023: {
                ((BaseFinderModule)((Object)object)).F((class_2680)objectArray[flowTable1[-1487667847 + opaqueSeed3 ^ opaqueSeed2] ^ (468002012 + opaqueSeed3 ^ opaqueSeed2)], (class_2338)objectArray[flowTable1[-1487667852 + opaqueSeed3 ^ opaqueSeed2] ^ (1065057030 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 28422068: {
                BaseFinderModule.H(objectArray);
                return null;
            }
            case 30946074: {
                ((RecordData001)object).dk();
                return null;
            }
            case 55004384: {
                return ModuleEnum008.y();
            }
            case 55518870: {
                ((ClusterAnalyzerModule)((Object)object)).n();
                return null;
            }
            case 134652345: {
                AmethystEspModule.lambda$onBlockUpdate$0((AmethystEspModule)((Object)objectArray[flowTable1[-1487667853 + opaqueSeed3 ^ opaqueSeed2] ^ (1422583740 + opaqueSeed3 ^ opaqueSeed2)]), (class_2338)objectArray[flowTable1[-1487667850 + opaqueSeed3 ^ opaqueSeed2] ^ (-1036089382 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 148987398: {
                return ((ClusterAnalyzerModule)((Object)object)).getInfoString();
            }
            case 160378695: {
                ((BaseFinderModule)((Object)object)).e(objectArray);
                return null;
            }
            case 169358431: {
                ((ClusterAnalyzerModule)((Object)object)).q();
                return null;
            }
            case 216057620: {
                return ModuleEnum008.c();
            }
            case 227802043: {
                ((BaseFinderModule)((Object)object)).V(objectArray);
                return null;
            }
            case 253558950: {
                return ModuleEnum008.X();
            }
            case 266778700: {
                return ModuleHelper013.helper5();
            }
            case 290983911: {
                ((RecordData002)object).Is();
                return null;
            }
            case 315047130: {
                BaseFinderModule.lambda$buildIslandSites$0(objectArray);
                return null;
            }
            case 320858721: {
                return ((BaseFinderModule)((Object)object)).k((class_2338)objectArray[flowTable1[-1487667851 + opaqueSeed3 ^ opaqueSeed2] ^ (490524163 + opaqueSeed3 ^ opaqueSeed2)], (class_2350)objectArray[flowTable1[-1487667856 + opaqueSeed3 ^ opaqueSeed2] ^ (-613375284 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 336483998: {
                ((ClusterAnalyzerModule)((Object)object)).M();
                return null;
            }
            case 348461520: {
                ((StorageEspModule)((Object)object)).N();
                return null;
            }
            case 372002475: {
                ((RecordData003)object).yA();
                return null;
            }
            case 385225202: {
                ModuleHelper003.m(objectArray);
                return null;
            }
            case 395092467: {
                ((ModuleHelper013)object).R(objectArray);
                return null;
            }
            case 398190593: {
                ((ModuleHelper012)object).i();
                return null;
            }
            case 413992000: {
                MinecartTrackerModule.Z();
                return null;
            }
            case 423798001: {
                ((BaseFinderModule)((Object)object)).Y(objectArray);
                return null;
            }
            case 437267751: {
                ((ClusterAnalyzerModule)((Object)object)).E((Integer)objectArray[flowTable1[-1487667857 + opaqueSeed3 ^ opaqueSeed2] ^ (-1009602472 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[54] ^ (-1299614745 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 456510076: {
                ((SpawnerNotifierModule)((Object)object)).S(objectArray);
                return null;
            }
            case 462054941: {
                ((StorageEspModule)((Object)object)).e(objectArray);
                return null;
            }
            case 465650632: {
                ((ModuleHelper004)object).q(objectArray);
                return null;
            }
            case 514766461: {
                ((BaseFinderModule)((Object)object)).i(objectArray);
                return null;
            }
            case 535489565: {
                return ModuleEnum008.I();
            }
            case 537514562: {
                ((BaseFinderModule)((Object)object)).S(objectArray);
                return null;
            }
            case 541573746: {
                ((SpawnerNotifierModule)((Object)object)).N(objectArray);
                return null;
            }
            case 564535629: {
                ((BaseFinderModule)((Object)object)).z();
                return null;
            }
            case 571482030: {
                ((ClusterAnalyzerModule)((Object)object)).q(objectArray);
                return null;
            }
            case 601988887: {
                return HashReportModule.e((int[])objectArray[flowTable1[-1487667855 + opaqueSeed3 ^ opaqueSeed2] ^ (1780204037 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667860 + opaqueSeed3 ^ opaqueSeed2] ^ 0x86716066], (Integer)objectArray[flowTable1[-1487667861 + opaqueSeed3 ^ opaqueSeed2] ^ (907076861 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 608265268: {
                return ModuleEnum008.q();
            }
            case 619505442: {
                ((ModuleHelper004)object).h(objectArray);
                return null;
            }
            case 626584264: {
                ((ClusterAnalyzerModule)((Object)object)).h(objectArray);
                return null;
            }
            case 653325998: {
                return ModuleHelper006.helper6();
            }
            case 659534571: {
                ((BaseFinderModule)((Object)object)).s(objectArray);
                return null;
            }
            case 670729498: {
                ((BaseFinderModule)((Object)object)).F((class_1923)objectArray[flowTable1[-1487667858 + opaqueSeed3 ^ opaqueSeed2] ^ (776478296 + opaqueSeed3 ^ opaqueSeed2)], (RecordData003)objectArray[flowTable1[-1487667859 + opaqueSeed3 ^ opaqueSeed2] ^ (1552954949 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 683687824: {
                RecordData002.c();
                return null;
            }
            case 704814694: {
                ((RecordData002)object).IO();
                return null;
            }
            case 735763905: {
                ((BaseFinderModule)((Object)object)).T((Render3DEvent)objectArray[flowTable1[-1487667864 + opaqueSeed3 ^ opaqueSeed2] ^ (-819058422 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667865 + opaqueSeed3 ^ opaqueSeed2] ^ (215632151 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667862 + opaqueSeed3 ^ opaqueSeed2] ^ (111503118 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667863 + opaqueSeed3 ^ opaqueSeed2] ^ (-299237138 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667868 + opaqueSeed3 ^ opaqueSeed2] ^ (-2076928423 + opaqueSeed3 ^ opaqueSeed2)], (Color)objectArray[flowTable1[-1487667869 + opaqueSeed3 ^ opaqueSeed2] ^ (29743982 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 776365503: {
                ((BaseFinderModule)((Object)object)).U((class_2680)objectArray[flowTable1[-1487667866 + opaqueSeed3 ^ opaqueSeed2] ^ (904833985 + opaqueSeed3 ^ opaqueSeed2)], (class_2746)objectArray[flowTable1[67] ^ (-307230944 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 819699019: {
                return ((ModuleHelper013)object).Q(objectArray);
            }
            case 869729165: {
                ((SpawnerNotifierModule)((Object)object)).u((class_2636)objectArray[flowTable1[-1487667872 + opaqueSeed3 ^ opaqueSeed2] ^ (-1906347994 + opaqueSeed3 ^ opaqueSeed2)], (class_2338)objectArray[flowTable1[-1487667873 + opaqueSeed3 ^ opaqueSeed2] ^ (2126642799 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 872819962: {
                TextOverlayModule.k();
                return null;
            }
            case 890974184: {
                ((AmethystEspModule)((Object)object)).lambda$enqueueFullScan$0();
                return null;
            }
            case 912614185: {
                ((BaseFinderModule)((Object)object)).t(objectArray);
                return null;
            }
            case 917671519: {
                return ModuleHelper012.helper1();
            }
            case 924883098: {
                return ModuleEnum005.valueOf((String)objectArray[flowTable1[-1487667870 + opaqueSeed3 ^ opaqueSeed2] ^ (770544207 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 936546757: {
                ((ModuleHelper001)object).Z(objectArray);
                return null;
            }
            case 954517537: {
                ModuleHelper013.p();
                return null;
            }
            case 958863517: {
                ((RecordData001)object).dG();
                return null;
            }
            case 960018074: {
                ((RecordData001)object).d5();
                return null;
            }
            case 963863857: {
                ((BaseFinderModule)((Object)object)).k(objectArray);
                return null;
            }
            case 985880462: {
                HashReportModule.G(objectArray);
                return null;
            }
            case 993201059: {
                AmethystEspModule.J();
                return null;
            }
            case 1018620128: {
                ((ClusterAnalyzerModule)((Object)object)).j();
                return null;
            }
            case 1022480555: {
                return HashReportModule.j((Integer)objectArray[flowTable1[-1487667871 + opaqueSeed3 ^ opaqueSeed2] ^ (-1663174698 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667876 + opaqueSeed3 ^ opaqueSeed2] ^ (-524082145 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1028541618: {
                ModuleHelper011.A();
                return null;
            }
            case 1083096506: {
                ((AmethystEspModule)((Object)object)).a();
                return null;
            }
            case 1094431777: {
                ((ClusterAnalyzerModule)((Object)object)).f();
                return null;
            }
            case 1107408753: {
                return HashReportModule.helper12();
            }
            case 1109673641: {
                ((AmethystEspModule)((Object)object)).U((class_1937)objectArray[flowTable1[-1487667877 + opaqueSeed3 ^ opaqueSeed2] ^ (-625810645 + opaqueSeed3 ^ opaqueSeed2)], (class_2818)objectArray[flowTable1[-1487667874 + opaqueSeed3 ^ opaqueSeed2] ^ 0x499F1048]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 1123098344: {
                ((BaseFinderModule)((Object)object)).I(objectArray);
                return null;
            }
            case 1132409387: {
                return ClusterAnalyzerModule.helper12();
            }
            case 1153260551: {
                ((ModuleHelper004)object).W(objectArray);
                return null;
            }
            case 1154814033: {
                MinecartTrackerModule.lambda$scan$2(objectArray);
                return null;
            }
            case 1184019225: {
                return ((HashReportModule)((Object)object)).u((Integer)objectArray[flowTable1[-1487667875 + opaqueSeed3 ^ opaqueSeed2] ^ (42623024 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667880 + opaqueSeed3 ^ opaqueSeed2] ^ (1957107341 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1237178636: {
                ((SpawnerNotifierModule)((Object)object)).C(objectArray);
                return null;
            }
            case 1272759605: {
                ((ClusterAnalyzerModule)((Object)object)).L((class_1923)objectArray[flowTable1[-1487667881 + opaqueSeed3 ^ opaqueSeed2] ^ (-1156926884 + opaqueSeed3 ^ opaqueSeed2)], (int)((Integer)objectArray[flowTable1[-1487667878 + opaqueSeed3 ^ opaqueSeed2] ^ (391717241 + opaqueSeed3 ^ opaqueSeed2)]));
                return null;
            }
            case 1278381640: {
                ((HashReportModule)((Object)object)).Y(objectArray);
                return null;
            }
            case 1294067740: {
                return ModuleHelper001.helper2();
            }
            case 1301849102: {
                ((ModuleHelper013)object).D(objectArray);
                return null;
            }
            case 1304728844: {
                ((BaseFinderModule)((Object)object)).lambda$addContribution$0((RecordData003)objectArray[flowTable1[-1487667879 + opaqueSeed3 ^ opaqueSeed2] ^ (-171649794 + opaqueSeed3 ^ opaqueSeed2)], (class_1923)objectArray[flowTable1[-1487667884 + opaqueSeed3 ^ opaqueSeed2] ^ (-1955240452 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 1333268036: {
                return ((BaseFinderModule)((Object)object)).C((class_2338)objectArray[flowTable1[-1487667885 + opaqueSeed3 ^ opaqueSeed2] ^ (-29122612 + opaqueSeed3 ^ opaqueSeed2)], (class_2350)objectArray[flowTable1[-1487667882 + opaqueSeed3 ^ opaqueSeed2] ^ (-1459786194 + opaqueSeed3 ^ opaqueSeed2)], (class_2248)objectArray[flowTable1[83] ^ (-2075599011 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1375462117: {
                ModuleHelper003.A();
                return null;
            }
            case 1387214374: {
                StorageEspModule.P();
                return null;
            }
            case 1399684708: {
                ((BaseFinderModule)((Object)object)).p(objectArray);
                return null;
            }
            case 1428988707: {
                ((BaseFinderModule)((Object)object)).T((Integer)objectArray[flowTable1[-1487667888 + opaqueSeed3 ^ opaqueSeed2] ^ (351340134 + opaqueSeed3 ^ opaqueSeed2)], (Double)objectArray[flowTable1[-1487667889 + opaqueSeed3 ^ opaqueSeed2] ^ (-2082655810 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 1443788344: {
                ((HashReportModule)((Object)object)).c((Integer)objectArray[flowTable1[-1487667886 + opaqueSeed3 ^ opaqueSeed2] ^ 0x8894DB9D]);
                return null;
            }
            case 1457389774: {
                ((ModuleHelper013)object).F(objectArray);
                return null;
            }
            case 1492971397: {
                return ModuleEnum008.K();
            }
            case 1529627895: {
                ((BaseFinderModule)((Object)object)).s((ModuleHelper014)objectArray[flowTable1[-1487667887 + opaqueSeed3 ^ opaqueSeed2] ^ (1080774828 + opaqueSeed3 ^ opaqueSeed2)], (class_2680)objectArray[flowTable1[-1487667892 + opaqueSeed3 ^ opaqueSeed2] ^ (-477274541 + opaqueSeed3 ^ opaqueSeed2)], (class_2338)objectArray[flowTable1[-1487667893 + opaqueSeed3 ^ opaqueSeed2] ^ (2122944461 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 1536093906: {
                ((HashReportModule)((Object)object)).F(objectArray);
                return null;
            }
            case 1543504970: {
                HashReportModule.lambda$homeEntries$2(objectArray);
                return null;
            }
            case 1550518152: {
                ((BaseFinderModule)((Object)object)).q(objectArray);
                return null;
            }
            case 1555280562: {
                ((AmethystEspModule)((Object)object)).G(objectArray);
                return null;
            }
            case 1564942579: {
                ((FossilRadarModule)((Object)object)).j(objectArray);
                return null;
            }
            case 1570135954: {
                ((HashReportModule)((Object)object)).W((String)objectArray[flowTable1[-1487667890 + opaqueSeed3 ^ opaqueSeed2] ^ (686319594 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667891 + opaqueSeed3 ^ opaqueSeed2] ^ (-345067013 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 1574255006: {
                ((FossilRadarModule)((Object)object)).K(objectArray);
                return null;
            }
            case 1583427906: {
                return ((HashReportModule)((Object)object)).x((String)objectArray[flowTable1[-1487667896 + opaqueSeed3 ^ opaqueSeed2] ^ (2143427736 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[93] ^ (579983410 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1594679450: {
                ModuleHelper014.y();
                return null;
            }
            case 1614604387: {
                return ModuleEnum005.values();
            }
            case 1628376194: {
                ((ModuleHelper011)object).m();
                return null;
            }
            case 1631084682: {
                TextOverlayModule.q();
                return null;
            }
            case 1672133361: {
                return ((ModuleHelper013)object).Q(objectArray);
            }
            case 1680006240: {
                ModuleHelper013.m(objectArray);
                return null;
            }
            case 1691380191: {
                return ModuleEnum008.A();
            }
            case 1697538162: {
                return ModuleHelper003.helper6();
            }
            case 1699905388: {
                ((BaseFinderModule)((Object)object)).d((class_1923)objectArray[flowTable1[-1487667894 + opaqueSeed3 ^ opaqueSeed2] ^ (1028634130 + opaqueSeed3 ^ opaqueSeed2)], (RecordData003)objectArray[flowTable1[-1487667895 + opaqueSeed3 ^ opaqueSeed2] ^ (-1330265928 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 1700453639: {
                ModuleHelper012.L();
                return null;
            }
            case 1709751885: {
                ((HashReportModule)((Object)object)).I((Integer)objectArray[flowTable1[-1487667900 + opaqueSeed3 ^ opaqueSeed2] ^ (1284189987 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 1732001187: {
                ((HashReportModule)((Object)object)).a(objectArray);
                return null;
            }
            case 1732444166: {
                ((ClusterAnalyzerModule)((Object)object)).lambda$enqueueFullScan$0();
                return null;
            }
            case 1747589464: {
                ((ModuleHelper001)object).X(objectArray);
                return null;
            }
            case 1748531868: {
                return ((HashReportModule)((Object)object)).R((String)objectArray[flowTable1[-1487667901 + opaqueSeed3 ^ opaqueSeed2] ^ (-1111025246 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667898 + opaqueSeed3 ^ opaqueSeed2] ^ (-1603816701 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1752042269: {
                return ModuleEnum008.t();
            }
            case 1753245125: {
                ((ClusterAnalyzerModule)((Object)object)).onBlockUpdate((BlockUpdateEvent)objectArray[flowTable1[-1487667899 + opaqueSeed3 ^ opaqueSeed2] ^ (1678506400 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 1754408853: {
                return ((HashReportModule)((Object)object)).n((Integer)objectArray[flowTable1[-1487667904 + opaqueSeed3 ^ opaqueSeed2] ^ 0xE1B4781F], (Integer)objectArray[flowTable1[-1487667905 + opaqueSeed3 ^ opaqueSeed2] ^ (846589482 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1758590257: {
                ((TextOverlayModule)((Object)object)).U();
                return null;
            }
            case 1781108451: {
                ((BaseFinderModule)((Object)object)).U();
                return null;
            }
            case 1793797102: {
                ((BaseFinderModule)((Object)object)).o();
                return null;
            }
            case 1828958813: {
                return ModuleEnum005.i();
            }
            case 1843577359: {
                ((AmethystEspModule)((Object)object)).h(objectArray);
                return null;
            }
            case 1867556248: {
                ClusterAnalyzerModule.m();
                return null;
            }
            case 1917940141: {
                return ((HashReportModule)((Object)object)).B((String)objectArray[flowTable1[-1487667902 + opaqueSeed3 ^ opaqueSeed2] ^ (359918314 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[103] ^ (-226907446 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 1923454450: {
                return ModuleEnum008.U();
            }
            case 1929936076: {
                return ModuleEnum008.h();
            }
            case 1969129220: {
                ((BaseFinderModule)((Object)object)).J(objectArray);
                return null;
            }
            case 1987132593: {
                ((BaseFinderModule)((Object)object)).Q(objectArray);
                return null;
            }
            case 2005040664: {
                ModuleHelper006.a(objectArray);
                return null;
            }
            case 2005652419: {
                ((ModuleHelper011)object).a();
                return null;
            }
            case 2016875335: {
                return ModuleEnum008.u();
            }
            case 2030065788: {
                ((LightChunkModule)((Object)object)).B((Integer)objectArray[flowTable1[-1487667906 + opaqueSeed3 ^ opaqueSeed2] ^ (1452571276 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667907 + opaqueSeed3 ^ opaqueSeed2] ^ (1677268304 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            case 2034321857: {
                ((BaseFinderModule)((Object)object)).u(objectArray);
                return null;
            }
            case 2066371253: {
                ((ModuleHelper013)object).j(objectArray);
                return null;
            }
            case 2105457950: {
                ((BaseFinderModule)((Object)object)).h(objectArray);
                return null;
            }
            case 2135247374: {
                ((TextOverlayModule)((Object)object)).j(objectArray);
                return null;
            }
            case 2141338325: {
                ((SpawnerNotifierModule)((Object)object)).onGameLeft((GameLeftEvent)objectArray[flowTable1[-1487667912 + opaqueSeed3 ^ opaqueSeed2] ^ (-430242949 + opaqueSeed3 ^ opaqueSeed2)]);
                return null;
            }
            case 2142317874: {
                ((BaseFinderModule)((Object)object)).z(objectArray);
                return null;
            }
            case 2143323004: {
                ((BaseFinderModule)((Object)object)).U((Integer)objectArray[flowTable1[-1487667913 + opaqueSeed3 ^ opaqueSeed2] ^ 0xBE0AD1B5], (Integer)objectArray[flowTable1[-1487667910 + opaqueSeed3 ^ opaqueSeed2] ^ (-613860716 + opaqueSeed3 ^ opaqueSeed2)]);
                if ((opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                return null;
            }
            default: {
                throw new IllegalArgumentException(stringPool1[flowTable1[-1487667911 + opaqueSeed3 ^ opaqueSeed2] ^ (-424504069 + opaqueSeed3 ^ opaqueSeed2)]);
            }
            case 200038488: {
                return ModuleEnum008.O();
            }
            case -1852074705: {
                return SpawnerNotifierModule.helper9();
            }
            case 1958304352: 
        }
        ((HashReportModule)((Object)object)).I((String)objectArray[flowTable1[-1487667908 + opaqueSeed3 ^ opaqueSeed2] ^ (1283934894 + opaqueSeed3 ^ opaqueSeed2)], (Integer)objectArray[flowTable1[-1487667909 + opaqueSeed3 ^ opaqueSeed2] ^ (1848995184 + opaqueSeed3 ^ opaqueSeed2)]);
        return null;
    }

    static {
        stringPool1 = ModuleHelper009.initStringPool5();
        opaqueSeed3 = 943491161;
        opaqueSeed2 = -544176643;
        ModuleHelper009.helper4();
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ CallSite helper3(MethodHandles.Lookup var0, String var1_1, MethodType var2_2) {
        block68: {
            block67: {
                if ((ModuleHelper009.opaqueSeed3 & 0) != 0) {
                }
                var22_3 = (int)System.nanoTime();
                var19_4 = var0;
                var20_5 = var1_1;
                var21_6 = var2_2;
                var18_7 = new int[-1487667817 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2];
                var13_8 = System.identityHashCode(var18_7);
                var14_9 = var13_8 + (-1383255765 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                }
                var15_10 = System.identityHashCode(var18_7) ^ (343053258 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                var16_11 = var15_10 ^ (1706499041 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                var17_12 = System.identityHashCode(var18_7) + 984617749;
                var3_13 = "".toCharArray();
                if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                if ((ModuleHelper009.opaqueSeed2 ^ ModuleHelper009.opaqueSeed2) != 0) {
                }
                var4_14 = var3_13.length;
                var5_15 = ModuleHelper009.flowTable1[-1487667916 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-959198054 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                var10_16 = new String[ModuleHelper009.flowTable1[-1487667917 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-1615119285 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)];
                var11_17 = ModuleHelper009.flowTable1[-1487667914 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (1099492577 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                    throw null;
                }
                while (true) {
                    if (((var22_3 ^ (673138661 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) & (-1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) != 0) {
                        v0 = 662832734 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                            throw null;
                        }
                        break block67;
                    }
                    v0 = 1835266116 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block67;
                    throw null;
                }
                while (true) {
                    v0 = 461118090 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block67;
                    throw null;
                }
                while (true) {
                    v0 = -1535144087 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    break block67;
                    break;
                }
lbl47:
                // 2 sources

                while (true) {
                    if (((var22_3 ^ (-2007786243 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) & (-1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) != 0) {
                        v1 = -404071038 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                            throw null;
                        }
                        break block68;
                    }
                    v1 = -22621978 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                    throw null;
                }
                while (true) {
                    v1 = -1150330182 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    break block68;
                    break;
                }
lbl59:
                // 1 sources

                while (true) {
                    v1 = 975552333;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                    throw null;
                    while (true) {
                        v1 = 1471954675 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                        throw null;
                    }
lbl67:
                    // 1 sources

                    while (true) {
                        v1 = -1003014725 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                        throw null;
                    }
                    break;
                }
                while (true) {
                    v1 = 487234508 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                    throw null;
                }
lbl75:
                // 1 sources

                while (true) {
                    v1 = 1179523176 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                    throw null;
                    while (true) {
                        v1 = -2130855025 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                        throw null;
                    }
                    break;
                }
                while (true) {
                    v1 = 945319949 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    break block68;
                    break;
                }
                while (true) {
                    v1 = -874743483 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                    throw null;
                }
lbl90:
                // 1 sources

                while (true) {
                    v1 = -493159255 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                    throw null;
                    while (true) {
                        v1 = 1925780272 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                        throw null;
                    }
lbl98:
                    // 2 sources

                    while (true) {
                        if ((v2 ^ (-1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) != 0) ** continue;
                        if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                            throw null;
                        }
                        v1 = -165676575 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block68;
                        throw null;
                    }
                    while (true) {
                        v1 = -1842618850 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                        break block68;
                        break;
                    }
                    break;
                }
                while (true) {
                    Arrays.fill(var3_13, (char)(ModuleHelper009.flowTable1[-1487667918 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ -1340447344));
                    var11_18 = MethodHandles.constant(String[].class, var10_16);
                    return new ConstantCallSite(var11_18);
                }
lbl112:
                // 1 sources

                while (true) {
                    v0 = -360548017 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    break block67;
lbl115:
                    // 1 sources

                    while (true) {
                        var9_22 = new char[var8_21];
                        var12_23 = ModuleHelper009.flowTable1[-1487667920 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ -1303199325;
                        if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** GOTO lbl47
                        throw null;
                    }
lbl120:
                    // 1 sources

                    while (true) {
                        var6_19 = var3_13[var5_15++];
                        var7_20 = var3_13[var5_15++];
                        var8_21 = var6_19 << (ModuleHelper009.flowTable1[-1487667915 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-9117979 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) | var7_20;
                        ** continue;
                        break;
                    }
                    break;
                }
lbl125:
                // 1 sources

                while (true) {
                    if (var12_23 >= var8_21) ** continue;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl129:
                // 1 sources

                while (true) {
                    if (var5_15 >= var4_14) ** continue;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl133:
                // 1 sources

                while (true) {
                    v2 = -1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** GOTO lbl98
                    throw null;
                }
lbl137:
                // 1 sources

                while (true) {
                    var9_22[var12_23] = var3_13[var5_15 + var12_23];
                    ++var12_23;
                    if ((var16_11 ^ var15_10 ^ 1113792967 ^ (-1487667805 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) == 0) ** break;
                    ** continue;
                    ** continue;
                    break;
                }
lbl143:
                // 1 sources

                while (true) {
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl146:
                // 1 sources

                while (true) {
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl149:
                // 1 sources

                while (true) {
                    var10_16[var11_17++] = new String(var9_22);
                    Arrays.fill(var9_22, (char)(ModuleHelper009.flowTable1[-1487667921 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2] ^ (-549850840 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)));
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl154:
                // 1 sources

                while (true) {
                    ModuleHelper009.v2 ^= -399314519 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    throw null;
                }
lbl157:
                // 1 sources

                while (true) {
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl160:
                // 1 sources

                throw null;
lbl162:
                // 1 sources

                while (true) {
                    var5_15 += var8_21;
                    if (var18_7 == var18_7) ** continue;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl167:
                // 1 sources

                while (true) {
                    v2 = -1487667804 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
lbl171:
                // 1 sources

                while (true) {
                    if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                    throw null;
                }
            }
            switch (v0 * (-1612486585 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) ^ (-143923770 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) {
                case 3: {
                    ** continue;
                }
                case 0: 
                case 2: {
                    ** continue;
                }
                case 4: {
                    ** continue;
                }
                case 1: {
                    ** continue;
                }
            }
            throw null;
        }
        switch (v1 * (618274065 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) ^ (1739549497 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) {
            case 1: 
            case 5: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
        }
        throw null;
    }

    /*
     * Unable to fully structure code
     */
    private static void helper4() {
        block102: {
            if ((ModuleHelper009.opaqueSeed3 & 0) != 0) {
            }
            ModuleHelper009.flowTable1 = new int[306141185 ^ (-1787603684 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)];
            ModuleHelper009.flowTable1[-2129479880 + (1765885063 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1737753253 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1004720964 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
            ModuleHelper009.flowTable1[(-1041435957 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1041435832 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -106773893 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (607075826 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
            if ((ModuleHelper009.opaqueSeed2 | 1) == 0) {
                throw null;
            }
            if ((ModuleHelper009.opaqueSeed2 ^ ModuleHelper009.opaqueSeed2) != 0) {
            }
            v0 = -217484774 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
            break block102;
            while (true) {
                v0 = 174262165 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
lbl18:
            // 1 sources

            while (true) {
                v0 = -1181982273;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -971838431 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1323983744;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 2045387781 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1219194839 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
lbl38:
            // 1 sources

            while (true) {
                if ((ModuleHelper009.opaqueSeed2 ^ ModuleHelper009.opaqueSeed2) != 0) {
                }
                v0 = 1771519412 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                break block102;
                break;
            }
lbl44:
            // 1 sources

            while (true) {
                v0 = -1612380842 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 219387400 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
lbl52:
            // 1 sources

            while (true) {
                v0 = -582127208 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                break block102;
                break;
            }
lbl55:
            // 1 sources

            while (true) {
                v0 = 1727965694 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                break block102;
                break;
            }
lbl58:
            // 1 sources

            while (true) {
                v0 = 450159074 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                if ((ModuleHelper009.opaqueSeed3 & 0) != 0) {
                }
                v0 = 1697520515 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 739102066 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                break block102;
                break;
            }
lbl72:
            // 1 sources

            while (true) {
                v0 = 419713895 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -534839281 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -1014869590 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -856061109 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
lbl88:
            // 1 sources

            while (true) {
                v0 = -1565158451 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1449905073 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                break block102;
                break;
            }
            while (true) {
                v0 = -260643937 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 13225452 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                break block102;
                break;
            }
lbl102:
            // 1 sources

            while (true) {
                v0 = -1841124996 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -812901946 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 1017161659 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
lbl114:
            // 1 sources

            while (true) {
                v0 = -1292929187 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = -2045189792 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
lbl122:
            // 1 sources

            while (true) {
                v0 = -13025415 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 846007252;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
            while (true) {
                v0 = 2002228622 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                break block102;
                break;
            }
            while (true) {
                v0 = -1812645901 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) break block102;
                throw null;
            }
lbl137:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(939274192 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (939274231 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (81073574 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1768608967 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(795462775 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (795462791 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1841683322 + (1434315584 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl141:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-1314933151 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1314933102 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (314670340 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (712861788 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-173830688 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-2101506121 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (992014141 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + 92589880;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl146:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-1993160347 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + -520082386] = (826649799 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (973038111 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-2017387480 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-35320311 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1038888718 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1016668679 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl151:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(264842320 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1422400273 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1284055973 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (2129456001 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1866289355 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-20693009 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-601588627 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1601426181 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl156:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-119586623 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-741178405 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1654707481 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1430456492 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1281497674 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1126487224 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-970926931 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + 668022606;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl161:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(213676340 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-2100658742 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1488171165 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1727554181 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1652870168 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1652870168 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -485915109 * (-1749969511 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl166:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(1808614687 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1266682175 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1875656840 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1168622382 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-211901674 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1713565281 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-146905442 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1797305829 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl170:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[-855523032 ^ (-631980927 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1769614835 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - 734743506;
                ModuleHelper009.flowTable1[-978302420 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ 578574159] = (-553962084 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1561486655 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl175:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-738697382 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1148284000 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (2038764437 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (2134793131 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1493573737 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (914411116 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (582336613 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1863371790 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl180:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(48241958 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1935224406 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1585484027 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ -1611474163;
                ModuleHelper009.flowTable1[(1914971892 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (493012944 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1611137530 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1261823051 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl184:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(588473958 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (588473960 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-128815616 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-183722407 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-466839778 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1420142548 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1565491511 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ 1509131329;
                ** continue;
                break;
            }
lbl188:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(345056442 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1527756695 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (468291144 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-965309725 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1920844399 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1920847362 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1120819592 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (321419019 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl193:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-1449926072 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-437056285 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-852248443 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (2082725313 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1661759221 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1661759151 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (294404553 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (43397803 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl198:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[523662493 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (523662405 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-713491690 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (547041039 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(997086553 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1410901383 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-776288345 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-950094073 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl202:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-300662573 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1586319873 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1341703284 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (538779164 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1244935469 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1244935354 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-31757489 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (2094274719 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl207:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[1525801141 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1525801270 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1157427829 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - 483152997;
                ModuleHelper009.flowTable1[1271055493 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1271055429 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1214361449 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1409203042 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl212:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(1967807134 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1637831809 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1883484065 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (695246886 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1438587219 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (969396627 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1535133820 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1710616255 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl216:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-1255204842 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + -855319865] = 904136488 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-818312705 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-725784759 - (-755934494 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1386754398 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1725425914 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl221:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-1548077302 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (390346809 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-520808812 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (2133493201 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(934957637 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1260392373 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (161590755 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * 2079373717;
                ** continue;
                break;
            }
lbl225:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[436455698 + (36711081 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -524910760 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1023805284 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[760937206 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (760937152 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1565335136 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (440347147 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl229:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[-2053869415 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-2053869496 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1130998443 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-545231970 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1081449785 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ 676753098] = 1099133622 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1957448668 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl233:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[-1851111663 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1851111726 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (623755133 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-2066998896 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1692521994 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1692522061 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1562888043 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1470870000 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl238:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(716729756 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1691258239 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1514478744 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-2073163291 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-106222012 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-106221967 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-664322404 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (2125516201 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl243:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[-1283251597 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1283251549 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1592320867 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-642461221 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-600830417 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1286151965 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 711297602 - -183496570;
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl248:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(952262648 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + 1351717484] = (650266665 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (868599851 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1633331478 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1633331569 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1671503764 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (809603084 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
lbl252:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(1428189231 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (979795621 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (137491655 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - 1413663452;
                ModuleHelper009.flowTable1[(-1531897265 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1531897208 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1062421271 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1836020759 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl257:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(712888606 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (712888681 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1990494616 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1862999433 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-637915653 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * 1882483547] = (738055393 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1880069186 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl262:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-1654707546 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1803837689 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (280381802 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-974863718 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1480423085 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1981911957 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-264501580 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1315309633 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl267:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-960898337 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1795002415 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1394131139 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (985767228 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1244238459 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1244238427 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (243334894 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1833212183 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[703749034 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (703749124 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (81679885 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + -946708485;
                ModuleHelper009.flowTable1[(-324952254 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-324952157 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -337703844 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1492967281 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1016491453 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1016491513 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2111103078 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1951862548 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-571921369 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-571921262 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1351652453 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (373273089 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-2029693202 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (142710854 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1214147726 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (33155301 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(550767703 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1857217247 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1896200277 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1877504043 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1890148119 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (3165729 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1216031074 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1288136345 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-527525543 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1359456808 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 955142362 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-313578037 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-521490409 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-521490452 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -467867919 + 1065539163;
                ModuleHelper009.flowTable1[(-384866252 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-866716973 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (352819441 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1971768827 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1563947314 - (1159463679 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1331840148 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1052076897 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-23359197 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-2140946167 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-925289466 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1574683534 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[265256250 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (265256284 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1241432562 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-594857183 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1205946246 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-681036118 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1315087168 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1849463185 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1127272243 + (1684259427 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1628611588 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1224806371 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(2112338533 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (295646315 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1056878581 - 1773898149;
                ModuleHelper009.flowTable1[(1352094268 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (791737495 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1698121382 - (169611398 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(675341713 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1732643239 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1838445714 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (464983076 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(435142154 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (435142222 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1432110205 ^ (1535849385 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[2136098005 * (-1940498253 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1631016029 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1789571282 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[1527446744 - (1281224922 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 2037911143 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-457627596 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1745959667 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1745959544 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1334229913 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (2115562258 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1729390593 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-157591768 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -102610282 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ -592913016;
                ModuleHelper009.flowTable1[(-1883502893 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1883502843 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1004617734 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-411682235 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[1428090427 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1428090479 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (369914023 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1094822477 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1026988760 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-558729583 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 173603770 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1746139400 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1587714443 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - 101280507] = -1588117706 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (665198479 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[120095244 ^ 0x7288277] = (1570140484 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1140368800 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1879570604 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1879570524 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1659924067 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * -1550145943;
                ModuleHelper009.flowTable1[(152482026 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1664908023 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1960518746 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (117100980 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[515748228 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (515748234 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-922642804 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-619908013 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(9417245 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-2129712999 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2143062086 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1743288405 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-618307486 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-618307511 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-589963514 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-213574709 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(632989923 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (632989978 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -1717227438 - (-1729146637 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[524429555 - (-2003426080 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1359619591 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1290932099 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(332625503 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (2075359359 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (527975484 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-424820391 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1732505052 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1732504964 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -23620031 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1169099407 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1363199117 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1363199164 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 285168325 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1743711853 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[1170694828 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1170694854 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1699634425 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-861382175 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1645480602 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1645480638 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1581965145 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-686567338 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1484919632 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1484919538 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1733758923 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (1460959727 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1458843632 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (949141260 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 347803782 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (122157932 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-142787531 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-142787476 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2033386990 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (604078261 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-944120332 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-944120278 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (786861271 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (354088618 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(521273688 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (521274791 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (942295911 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (699953173 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-319704405 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1272702867 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1151769408 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1878681980 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1212586539 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1896811213 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1361432528 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - 1025957591;
                ModuleHelper009.flowTable1[(-649211350 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1237771022 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1038635714 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-992132683 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(715844894 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (980904285 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1295099794 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + 1899404539;
                ModuleHelper009.flowTable1[(-984985763 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-901996624 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1073207785 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1233512098 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1242409013 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * 789771277] = (2010807947 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (2105580340 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1034098246 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-852884170 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1912731755 ^ (-1098266946 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1576872361 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * -544895783] = -1789350182 - (-1136810494 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1517972608 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (890012347 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (405076671 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + -1522975559;
                ModuleHelper009.flowTable1[1687560989 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1687560970 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1467014077 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-175231478 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-653918117 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-653918070 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1260881557 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1193686976 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(2059682933 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (2059683030 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1423499461 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-84673529 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-1353407584 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1353407653 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2013204159 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-183881591 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1571466967 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * 814621987] = 590304612 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1510428559 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[709132757 * (1257146185 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (637706254 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (2040435479 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(2131947700 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (2131947713 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -691964452 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1923156059 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(2132456354 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-793433441 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1923802775 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (2125713263 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(0x67267762 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1158229827 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2077952117 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-84069307 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[1736180525 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1736180584 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -918913339 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-742360461 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-166948731 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-490800095 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1391852072 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + 1950676224;
                ModuleHelper009.flowTable1[5589778 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (5589688 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (269875707 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (1626268653 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-665145754 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-296096461 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2085034153 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (781457772 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1102757086 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1102757029 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1034332147 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-146435379 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[1554202908 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (1554203044 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = -129477224 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (2031540532 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-948799784 * (-48369579 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 1076601237 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-85523234 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(-1068287007 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-1068286884 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1813720316 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (-354492622 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                return;
            }
lbl342:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[7783487 ^ (-1482049163 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2077168044 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1448176715 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(550546279 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (550546325 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1783203485 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (-1316803192 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl347:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-1914703070 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (27720739 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-2020839755 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (819537788 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[(1036556979 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1371427916 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = 100843285 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-1157357378 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                if ((ModuleHelper009.opaqueSeed2 | 1) != 0) ** continue;
                throw null;
            }
lbl352:
            // 1 sources

            while (true) {
                ModuleHelper009.flowTable1[(-450563781 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) * (-1584968245 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (1779188169 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) - (298679333 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ModuleHelper009.flowTable1[-301118001 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2 ^ (-301117976 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)] = (-1956846905 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) + (1242201164 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2);
                ** continue;
                break;
            }
        }
        switch (v0 * (1371697649 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2) ^ (1983683875 + ModuleHelper009.opaqueSeed3 ^ ModuleHelper009.opaqueSeed2)) {
            case 27: {
                ** continue;
            }
            case 23: {
                ** continue;
            }
            case 2: {
                ** continue;
            }
            case 0: {
                ** continue;
            }
            case 3: {
                ** continue;
            }
            case 26: {
                ** continue;
            }
            case 20: {
                ** continue;
            }
            case 15: {
                ** continue;
            }
            case 8: {
                ** continue;
            }
            case 29: {
                ** continue;
            }
            case 17: {
                ** continue;
            }
            case 1: {
                ** continue;
            }
            case 18: {
                ** continue;
            }
            case 5: {
                ** continue;
            }
            case 19: {
                ** continue;
            }
            case 25: {
                ** continue;
            }
            case 21: {
                ** continue;
            }
            case 16: {
                ** continue;
            }
            case 30: {
                ** continue;
            }
            case 14: {
                ** continue;
            }
            case 9: {
                ** continue;
            }
            case 28: {
                ** continue;
            }
            case 31: {
                ** continue;
            }
            case 22: {
                ** continue;
            }
            case 10: {
                ** continue;
            }
            case 4: {
                ** continue;
            }
            case 13: {
                ** continue;
            }
            case 12: {
                ** continue;
            }
            case 6: {
                ** continue;
            }
            case 24: {
                ** continue;
            }
            case 11: {
                ** continue;
            }
            case 7: {
                ** continue;
            }
        }
        throw null;
    }

    private static /* synthetic */ int $jb06b044(int n) {
        return (n ^ 0x859F09CC) + 1740956722;
    }

    private static /* synthetic */ int $j54484eca(int n) {
        return (n ^ 0x2A70FDF5) + 1267390031;
    }

    private static /* synthetic */ String[] initStringPool5() {
        return new String[]{"Unknown dispatcher key"};
    }
}
