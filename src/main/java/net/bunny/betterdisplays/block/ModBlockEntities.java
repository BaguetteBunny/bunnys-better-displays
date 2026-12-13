package net.bunny.betterdisplays.block;

import net.bunny.betterdisplays.BunnysBetterDisplays;
import net.bunny.betterdisplays.block.entity.ItemStandBlockEntity;
import net.bunny.betterdisplays.block.entity.WeaponPedestalBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static final BlockEntityType<ItemStandBlockEntity> ITEM_STAND_BE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, "item_stand_be"),
                    FabricBlockEntityTypeBuilder.create(ItemStandBlockEntity::new,
                            ModBlocks.RED_ITEM_STAND,
                            ModBlocks.BLACK_ITEM_STAND,
                            ModBlocks.WHITE_ITEM_STAND,
                            ModBlocks.GRAY_ITEM_STAND,
                            ModBlocks.LIGHT_GRAY_ITEM_STAND,
                            ModBlocks.BLUE_ITEM_STAND,
                            ModBlocks.LIGHT_BLUE_ITEM_STAND,
                            ModBlocks.PINK_ITEM_STAND,
                            ModBlocks.PURPLE_ITEM_STAND,
                            ModBlocks.MAGENTA_ITEM_STAND,
                            ModBlocks.GREEN_ITEM_STAND,
                            ModBlocks.LIME_ITEM_STAND,
                            ModBlocks.BROWN_ITEM_STAND,
                            ModBlocks.YELLOW_ITEM_STAND,
                            ModBlocks.ORANGE_ITEM_STAND,
                            ModBlocks.CYAN_ITEM_STAND).build());

    public static final BlockEntityType<WeaponPedestalBlockEntity> WEAPON_PEDESTAL_BE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, "weapon_pedestal_be"),
                    FabricBlockEntityTypeBuilder.create(WeaponPedestalBlockEntity::new,
                            ModBlocks.STONE_PEDESTAL,
                            ModBlocks.GRANITE_PEDESTAL,
                            ModBlocks.DIORITE_PEDESTAL,
                            ModBlocks.BLACKSTONE_PEDESTAL,
                            ModBlocks.DEEPSLATE_PEDESTAL,
                            ModBlocks.ANDESITE_PEDESTAL).build());

    public static void registerBlockEntities() {
        BunnysBetterDisplays.LOGGER.info("Registering ModBlockEntities for " + BunnysBetterDisplays.MOD_ID);
    }
}