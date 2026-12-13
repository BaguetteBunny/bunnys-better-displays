package net.bunny.betterdisplays.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.bunny.betterdisplays.block.entity.WeaponPedestalBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class WeaponPedestalBlockEntityRenderer implements BlockEntityRenderer<WeaponPedestalBlockEntity, WeaponPedestalBlockEntityRenderState> {
    private final ItemModelResolver itemModelResolver;

    public WeaponPedestalBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        itemModelResolver = context.itemModelResolver();
    }

    @Override
    public WeaponPedestalBlockEntityRenderState createRenderState() {
        return new WeaponPedestalBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(WeaponPedestalBlockEntity blockEntity, WeaponPedestalBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);

        state.level = blockEntity.getLevel();
        state.isRotated = blockEntity.shouldRotate;

        itemModelResolver.updateForTopItem(state.itemStackRenderState, blockEntity.getTheItem(), ItemDisplayContext.FIXED, blockEntity.getLevel(), null, 0);
    }

    @Override
    public void submit(WeaponPedestalBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();

        poseStack.translate(0.5f, 0.6f, 0.5f);

        if (state.isRotated) {
            poseStack.mulPose(Axis.XN.rotationDegrees(90f));
            poseStack.mulPose(Axis.YN.rotationDegrees(-90f));
            poseStack.mulPose(Axis.ZN.rotationDegrees(135f));
        } else {
            poseStack.mulPose(Axis.XP.rotationDegrees(180f));
            poseStack.mulPose(Axis.ZN.rotationDegrees(45f));
        }

        poseStack.scale(0.75f, 0.75f, 0.75f);

        state.itemStackRenderState.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);

        poseStack.popPose();
    }
}

