/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2672
 *  net.minecraft.class_2676
 *  net.minecraft.class_634
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package leakestan;

import leakestan.ChunkEventQueue;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_634.class})
public abstract class ClientPlayNetworkHandlerMixin {
    private static /* synthetic */ long opaqueSeed3;

    @Inject(method={"method_11128"}, at={@At(value="HEAD")})
    private void bypass$onChunkData(class_2672 class_26722, CallbackInfo callbackInfo) {
        ChunkEventQueue.offer(class_26722.method_11523(), class_26722.method_11524(), class_26722.method_38599());
    }

    @Inject(method={"method_11143"}, at={@At(value="HEAD")})
    private void bypass$onLightUpdate(class_2676 class_26762, CallbackInfo callbackInfo) {
        ChunkEventQueue.offer(class_26762.method_11558(), class_26762.method_11554(), class_26762.method_38600());
    }

    private static /* synthetic */ int $j12465fe8(int n) {
        return (n ^ 0xB4A77322) + 1285015865;
    }
}
