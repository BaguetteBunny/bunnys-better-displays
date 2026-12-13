package net.bunny.betterdisplays.datagen;

import net.bunny.betterdisplays.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.RED_ITEM_STAND)
                .add(ModBlocks.WHITE_ITEM_STAND)
                .add(ModBlocks.BLACK_ITEM_STAND)
                .add(ModBlocks.GRAY_ITEM_STAND)
                .add(ModBlocks.LIGHT_GRAY_ITEM_STAND)
                .add(ModBlocks.BLUE_ITEM_STAND)
                .add(ModBlocks.LIGHT_BLUE_ITEM_STAND)
                .add(ModBlocks.PINK_ITEM_STAND)
                .add(ModBlocks.PURPLE_ITEM_STAND)
                .add(ModBlocks.MAGENTA_ITEM_STAND)
                .add(ModBlocks.GREEN_ITEM_STAND)
                .add(ModBlocks.LIME_ITEM_STAND)
                .add(ModBlocks.BROWN_ITEM_STAND)
                .add(ModBlocks.YELLOW_ITEM_STAND)
                .add(ModBlocks.ORANGE_ITEM_STAND)
                .add(ModBlocks.CYAN_ITEM_STAND);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.STONE_PEDESTAL)
                .add(ModBlocks.GRANITE_PEDESTAL)
                .add(ModBlocks.ANDESITE_PEDESTAL)
                .add(ModBlocks.DEEPSLATE_PEDESTAL)
                .add(ModBlocks.BLACKSTONE_PEDESTAL)
                .add(ModBlocks.DIORITE_PEDESTAL);
    }
}
