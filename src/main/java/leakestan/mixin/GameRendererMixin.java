/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  meteordevelopment.meteorclient.systems.modules.Modules
 *  net.minecraft.class_310
 *  net.minecraft.class_757
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package leakestan.mixin;

import leakestan.modules.LightChunkModule;
import leakestan.chunk.ChunkAlertRegistry;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.class_310;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_757.class})
public abstract class GameRendererMixin {
    private static final /* synthetic */ int $kaf266bcb;
    private static final /* synthetic */ int $mcfd8090c;
    private static /* synthetic */ int $f48b4a28b;
    private static /* synthetic */ long $f649ff5b6;

    @Inject(method={"method_32796"}, at={@At(value="RETURN")}, cancellable=true)
    private void chunkFinder$extendFarPlaneForPersistentMarkers(CallbackInfoReturnable callbackInfoReturnable) {
        IlIillIiilIi ilIillIiilIi;
        if (($kaf266bcb ^ $kaf266bcb) != 0) {
        }
        class_310 class_3102 = class_310.method_1551();
        if (class_3102.field_1724 != null && (ilIillIiilIi = (IlIillIiilIi)Modules.get().get(IlIillIiilIi.class)) != null && ilIillIiilIi.isActive() && ChunkAlertRegistry.hasAlertedChunks()) {
            float f = ((Float)callbackInfoReturnable.getReturnValue()).floatValue();
            float f2 = ChunkAlertRegistry.requiredFarPlaneDistance(class_3102.field_1724.method_23317(), class_3102.field_1724.method_23321(), f);
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(f2));
        }
    }

    static {
        $mcfd8090c = -820483189;
        $kaf266bcb = 110078417;
    }

    private static /* synthetic */ int $j47654a5(int n) {
        return (n ^ 0x6C98C0FD) + -17114267;
    }
}

