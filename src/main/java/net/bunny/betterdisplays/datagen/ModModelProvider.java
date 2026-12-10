package net.bunny.betterdisplays.datagen;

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
    }
}