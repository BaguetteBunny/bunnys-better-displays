package net.bunny.betterdisplays.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.bunny.betterdisplays.config.ModConfig;
import net.bunny.betterdisplays.util.SignItemAccess;
import net.bunny.betterdisplays.util.SignRenderItemAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.RotationSegment;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSignRenderer.class)
public abstract class AbstractSignRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/SignBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V", at = @At("TAIL"))
    private void bunny$extractItem(SignBlockEntity blockEntity, SignRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress, CallbackInfo ci) {
        SignRenderItemAccess access = (SignRenderItemAccess) state;
        ItemStack stack = ((SignItemAccess) blockEntity).bunny$getDisplayItem();
        BlockState blockState = blockEntity.getBlockState();

        if (!(blockEntity instanceof HangingSignBlockEntity) || stack.isEmpty()) {
            access.bunny$getItemState().clear();
            return;
        }

        if (blockState.getBlock() instanceof CeilingHangingSignBlock) {
            access.bunny$setAngle(RotationSegment.convertToDegrees(blockState.getValue(BlockStateProperties.ROTATION_16)));
        } else {
            access.bunny$setAngle(blockState.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot());
        }

        Minecraft.getInstance().getItemModelResolver()
                .updateForTopItem(access.bunny$getItemState(), stack, ItemDisplayContext.FIXED,
                        blockEntity.getLevel(), null, 0);
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("TAIL"))
    private void bunny$submitItem(SignRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        SignRenderItemAccess access = (SignRenderItemAccess) state;
        ItemStackRenderState item = access.bunny$getItemState();
        if (item.isEmpty()) return;

        poseStack.pushPose();
        poseStack.mulPose(new Matrix4f()
                .translation(0.5F, 0.9375F, 0.5F)
                .rotate(Axis.YP.rotationDegrees(-access.bunny$getAngle()))
                .translate(0.0F, -0.3125F, 0.0F));
        poseStack.translate(0.0F, -0.3125F, 0.0F);

        for (int side = 0; side < 2; side++) {
            poseStack.pushPose();
            if (side == 1) poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            poseStack.translate(0.0F, 0.0F, 0.08F);
            poseStack.scale(0.5F, 0.5F, 0.5F);
            item.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }

        poseStack.popPose();
    }
}
