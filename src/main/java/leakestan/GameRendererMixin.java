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
package leakestan;

import leakestan.ChunkAlertRegistry;
import leakestan.LightChunkModule;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.class_310;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_757.class})
public abstract class GameRendererMixin {
    private static /* synthetic */ int opaqueSeed3;
    private static /* synthetic */ long opaqueSeed4;

    @Inject(method={"method_32796"}, at={@At(value="RETURN")}, cancellable=true)
    private void chunkFinder$extendFarPlaneForPersistentMarkers(CallbackInfoReturnable callbackInfoReturnable) {
        LightChunkModule lightChunkModule;
        class_310 class_3102 = class_310.method_1551();
        if (class_3102.field_1724 != null && (lightChunkModule = (LightChunkModule)Modules.get().get(LightChunkModule.class)) != null && lightChunkModule.isActive() && ChunkAlertRegistry.hasAlertedChunks()) {
            float f = ((Float)callbackInfoReturnable.getReturnValue()).floatValue();
            float f2 = ChunkAlertRegistry.requiredFarPlaneDistance(class_3102.field_1724.method_23317(), class_3102.field_1724.method_23321(), f);
            callbackInfoReturnable.setReturnValue((Object)Float.valueOf(f2));
        }
    }

    private static /* synthetic */ int $j47654a5(int n) {
        return (n ^ 0x6C98C0FD) + -17114267;
    }
}
