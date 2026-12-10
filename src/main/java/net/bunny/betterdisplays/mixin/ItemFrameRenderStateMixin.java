package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.util.ItemFrameAccess;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemFrameRenderState.class)
public class ItemFrameRenderStateMixin implements ItemFrameAccess {
    @Unique
    private float bunny$itemScale = 0.0F;

    @Unique
    private float bunny$itemFrameScale = 0.0F;

    @Override public float bunny$getItemScale() { return bunny$itemScale; }
    @Override public void bunny$setItemScale(float scale) { this.bunny$itemScale = scale; }

    @Override public float bunny$getItemFrameScale() { return bunny$itemFrameScale; }
    @Override public void bunny$setItemFrameScale(float scale) { this.bunny$itemFrameScale = scale; }

}