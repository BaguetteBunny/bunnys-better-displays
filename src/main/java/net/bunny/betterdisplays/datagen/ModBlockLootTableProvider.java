package net.bunny.betterdisplays.datagen;

import net.bunny.betterdisplays.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.STONE_PEDESTAL);
        dropSelf(ModBlocks.ANDESITE_PEDESTAL);
        dropSelf(ModBlocks.GRANITE_PEDESTAL);
        dropSelf(ModBlocks.DIORITE_PEDESTAL);
        dropSelf(ModBlocks.DEEPSLATE_PEDESTAL);
        dropSelf(ModBlocks.BLACKSTONE_PEDESTAL);
    }
}