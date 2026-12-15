package net.bunny.betterdisplays.block.renderer;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.level.Level;

public class WeaponPedestalBlockEntityRenderState extends BlockEntityRenderState {
    public Level level;
    public Integer rotation;
    public Float extraDepth;

    final ItemStackRenderState itemStackRenderState = new ItemStackRenderState();
}
