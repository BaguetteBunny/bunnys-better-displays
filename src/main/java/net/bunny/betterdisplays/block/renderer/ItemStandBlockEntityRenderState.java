package net.bunny.betterdisplays.block.renderer;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.level.Level;

public class ItemStandBlockEntityRenderState extends BlockEntityRenderState {
    public Level level;
    public float rotation;
    public float wobble;

    final ItemStackRenderState itemStackRenderState = new ItemStackRenderState();
}
