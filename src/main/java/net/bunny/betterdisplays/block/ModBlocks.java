package net.bunny.betterdisplays.block;

import net.bunny.betterdisplays.BunnysBetterDisplays;
import net.bunny.betterdisplays.block.custom.ItemStandBlock;
import net.bunny.betterdisplays.block.custom.WeaponPedestalBlock;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {
    public static final Block RED_ITEM_STAND = registerBlock("red_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block BLACK_ITEM_STAND = registerBlock("black_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block WHITE_ITEM_STAND = registerBlock("white_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block GRAY_ITEM_STAND = registerBlock("gray_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block LIGHT_GRAY_ITEM_STAND = registerBlock("light_gray_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block BLUE_ITEM_STAND = registerBlock("blue_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block LIGHT_BLUE_ITEM_STAND = registerBlock("light_blue_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block PINK_ITEM_STAND = registerBlock("pink_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block PURPLE_ITEM_STAND = registerBlock("purple_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block MAGENTA_ITEM_STAND = registerBlock("magenta_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block GREEN_ITEM_STAND = registerBlock("green_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block LIME_ITEM_STAND = registerBlock("lime_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block BROWN_ITEM_STAND = registerBlock("brown_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block YELLOW_ITEM_STAND = registerBlock("yellow_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block ORANGE_ITEM_STAND = registerBlock("orange_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));
    public static final Block CYAN_ITEM_STAND = registerBlock("cyan_item_stand",
            properties -> new ItemStandBlock(properties.strength(2f).sound(SoundType.WOOD)));

    public static final Block STONE_PEDESTAL = registerBlock("stone_pedestal",
            properties -> new WeaponPedestalBlock(properties.strength(3f).sound(SoundType.STONE)));
    public static final Block GRANITE_PEDESTAL = registerBlock("granite_pedestal",
            properties -> new WeaponPedestalBlock(properties.strength(3f).sound(SoundType.STONE)));
    public static final Block DIORITE_PEDESTAL = registerBlock("diorite_pedestal",
            properties -> new WeaponPedestalBlock(properties.strength(3f).sound(SoundType.STONE)));
    public static final Block ANDESITE_PEDESTAL = registerBlock("andesite_pedestal",
            properties -> new WeaponPedestalBlock(properties.strength(3f).sound(SoundType.STONE)));
    public static final Block BLACKSTONE_PEDESTAL = registerBlock("blackstone_pedestal",
            properties -> new WeaponPedestalBlock(properties.strength(3f).sound(SoundType.STONE)));
    public static final Block DEEPSLATE_PEDESTAL = registerBlock("deepslate_pedestal",
            properties -> new WeaponPedestalBlock(properties.strength(3f).sound(SoundType.STONE)));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        BunnysBetterDisplays.LOGGER.info("Registering Mod Blocks for " + BunnysBetterDisplays.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COLORED_BLOCKS).register(output -> {
            output.accept(ModBlocks.WHITE_ITEM_STAND);
            output.accept(ModBlocks.BLACK_ITEM_STAND);
            output.accept(ModBlocks.LIGHT_GRAY_ITEM_STAND);
            output.accept(ModBlocks.GRAY_ITEM_STAND);
            output.accept(ModBlocks.BROWN_ITEM_STAND);
            output.accept(ModBlocks.RED_ITEM_STAND);
            output.accept(ModBlocks.ORANGE_ITEM_STAND);
            output.accept(ModBlocks.YELLOW_ITEM_STAND);
            output.accept(ModBlocks.LIME_ITEM_STAND);
            output.accept(ModBlocks.GREEN_ITEM_STAND);
            output.accept(ModBlocks.CYAN_ITEM_STAND);
            output.accept(ModBlocks.LIGHT_BLUE_ITEM_STAND);
            output.accept(ModBlocks.BLUE_ITEM_STAND);
            output.accept(ModBlocks.PURPLE_ITEM_STAND);
            output.accept(ModBlocks.MAGENTA_ITEM_STAND);
            output.accept(ModBlocks.PINK_ITEM_STAND);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            output.accept(ModBlocks.WHITE_ITEM_STAND);
            output.accept(ModBlocks.BLACK_ITEM_STAND);
            output.accept(ModBlocks.LIGHT_GRAY_ITEM_STAND);
            output.accept(ModBlocks.GRAY_ITEM_STAND);
            output.accept(ModBlocks.BROWN_ITEM_STAND);
            output.accept(ModBlocks.RED_ITEM_STAND);
            output.accept(ModBlocks.ORANGE_ITEM_STAND);
            output.accept(ModBlocks.YELLOW_ITEM_STAND);
            output.accept(ModBlocks.LIME_ITEM_STAND);
            output.accept(ModBlocks.GREEN_ITEM_STAND);
            output.accept(ModBlocks.CYAN_ITEM_STAND);
            output.accept(ModBlocks.LIGHT_BLUE_ITEM_STAND);
            output.accept(ModBlocks.BLUE_ITEM_STAND);
            output.accept(ModBlocks.PURPLE_ITEM_STAND);
            output.accept(ModBlocks.MAGENTA_ITEM_STAND);
            output.accept(ModBlocks.PINK_ITEM_STAND);

            output.accept(ModBlocks.STONE_PEDESTAL);
            output.accept(ModBlocks.GRANITE_PEDESTAL);
            output.accept(ModBlocks.DIORITE_PEDESTAL);
            output.accept(ModBlocks.ANDESITE_PEDESTAL);
            output.accept(ModBlocks.BLACKSTONE_PEDESTAL);
            output.accept(ModBlocks.DEEPSLATE_PEDESTAL);
        });
    }
}
