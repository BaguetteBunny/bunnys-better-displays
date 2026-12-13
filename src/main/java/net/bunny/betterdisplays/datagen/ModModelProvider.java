package net.bunny.betterdisplays.datagen;

import net.bunny.betterdisplays.block.ModBlocks;
import net.bunny.betterdisplays.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.STONE_PEDESTAL);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.ANDESITE_PEDESTAL);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.GRANITE_PEDESTAL);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.DIORITE_PEDESTAL);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.BLACKSTONE_PEDESTAL);
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.DEEPSLATE_PEDESTAL);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.SMALL_ITEM_FRAME, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SMALL_GLOW_ITEM_FRAME, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BIG_ITEM_FRAME, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BIG_GLOW_ITEM_FRAME, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.SMALL_ARMOR_STAND, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SMALL_PLATELESS_ARMOR_STAND, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PLATELESS_ARMOR_STAND, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.LIGHT_GRAY_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GRAY_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLACK_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BROWN_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RED_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ORANGE_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.YELLOW_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LIME_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GREEN_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CYAN_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LIGHT_BLUE_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLUE_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PURPLE_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MAGENTA_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PINK_NAME_TAG, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.WISP_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PEACH_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RADIOACTIVE_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FRAGRANT_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AQUAMARINE_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VOLCANIC_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLOSSOM_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CATACLYSM_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IMMOLATION_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRIDESCENT_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PRIMORDIAL_NAME_TAG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ASHEN_NAME_TAG, ModelTemplates.FLAT_ITEM);
    }
}