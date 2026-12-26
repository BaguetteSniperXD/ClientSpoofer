package de.BaguetteSniperXD.clientspoofer.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.debug.DebugRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugRenderer.class)
public class DebugRendererMixin {
    @Inject(method = "emitGizmos", at = @At("HEAD"), cancellable = true, require = 0)
    private void clientspoofer$guardNullConnection(CallbackInfo ci) {
        if (Minecraft.getInstance().getConnection() == null) {
            ci.cancel();
        }
    }
}
