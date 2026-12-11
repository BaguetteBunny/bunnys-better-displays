package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.util.PaintingPreviewScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
    @Inject(method = "removed", at = @At("HEAD"), cancellable = true)
    private void bunny$keepMenuAfterSwitch(CallbackInfo ci) {
        if (PaintingPreviewScreen.keepAlive == (Object) this) {
            ci.cancel();
        }
    }
}
