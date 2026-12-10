package net.bunny.betterdisplays.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.bunny.betterdisplays.util.ItemFrameAccess;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import net.minecraft.world.entity.decoration.ItemFrame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFrameRenderer.class)
public class ItemFrameRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/decoration/ItemFrame;Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;F)V", at = @At("TAIL"))
    private void bunny$copyAttributes(ItemFrame entity, ItemFrameRenderState state, float partialTicks, CallbackInfo ci) {
        ((ItemFrameAccess) state).bunny$setItemScale(((ItemFrameAccess) entity).bunny$getItemScale());
        ((ItemFrameAccess) state).bunny$setItemFrameScale(((ItemFrameAccess) entity).bunny$getItemFrameScale());
    }

    @WrapOperation(
            method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V",
                    ordinal = 1
            )
    )
    private void bunny$scaleItem(PoseStack poseStack, float x, float y, float z, Operation<Void> original, @Local(argsOnly = true) ItemFrameRenderState state) {
        float extra = ((ItemFrameAccess) state).bunny$getItemScale();
        original.call(poseStack, x + extra, y + extra, z + extra);
    }

    @WrapOperation(
            method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V",
                    ordinal = 0
            )
    )
    private void bunny$scaleFrame(PoseStack poseStack, float x, float y, float z, Operation<Void> original, @Local(argsOnly = true) ItemFrameRenderState state) {
        float extra = ((ItemFrameAccess) state).bunny$getItemScale();
        poseStack.scale(1 + extra, 1 + extra, 1.0F);
        original.call(poseStack, x, y, z);
    }
}