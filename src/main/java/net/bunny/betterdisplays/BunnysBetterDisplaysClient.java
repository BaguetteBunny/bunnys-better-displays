package net.bunny.betterdisplays;

import net.bunny.betterdisplays.block.ModBlockEntities;
import net.bunny.betterdisplays.block.renderer.ItemStandBlockEntityRenderer;
import net.bunny.betterdisplays.block.renderer.WeaponPedestalBlockEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class BunnysBetterDisplaysClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRenderers.register(ModBlockEntities.ITEM_STAND_BE, ItemStandBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.WEAPON_PEDESTAL_BE, WeaponPedestalBlockEntityRenderer::new);
    }
}
