package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.util.SignRenderItemAccess;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SignRenderState.class)
public class SignRenderStateMixin implements SignRenderItemAccess {
    @Unique private final ItemStackRenderState bunny$itemState = new ItemStackRenderState();
    @Unique private float bunny$angle;

    @Override public ItemStackRenderState bunny$getItemState() { return bunny$itemState; }
    @Override public float bunny$getAngle() { return bunny$angle; }
    @Override public void bunny$setAngle(float angle) { bunny$angle = angle; }
}
