package net.bunny.betterdisplays.item;

import net.bunny.betterdisplays.BunnysBetterDisplays;
import net.bunny.betterdisplays.item.custom.ColoredNameTagItem;
import net.bunny.betterdisplays.item.custom.CustomArmorStandItem;
import net.bunny.betterdisplays.item.custom.SizedItemFrameItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

import java.util.function.Function;

public class ModItems {
    public static final Item SMALL_ITEM_FRAME = registerItem("small_item_frame", properties -> new SizedItemFrameItem(EntityType.ITEM_FRAME, -0.25f, properties));
    public static final Item BIG_ITEM_FRAME = registerItem("big_item_frame", properties -> new SizedItemFrameItem(EntityType.ITEM_FRAME, 0.25f, properties));
    public static final Item SMALL_GLOW_ITEM_FRAME = registerItem("small_glow_item_frame", properties -> new SizedItemFrameItem(EntityType.GLOW_ITEM_FRAME, -0.25f, properties));
    public static final Item BIG_GLOW_ITEM_FRAME = registerItem("big_glow_item_frame", properties -> new SizedItemFrameItem(EntityType.GLOW_ITEM_FRAME, 0.25f, properties));

    public static final Item SMALL_ARMOR_STAND = registerItem("small_armor_stand", properties -> new CustomArmorStandItem(true, true, properties));
    public static final Item SMALL_PLATELESS_ARMOR_STAND = registerItem("small_plateless_armor_stand", properties -> new CustomArmorStandItem(false, true, properties));
    public static final Item PLATELESS_ARMOR_STAND = registerItem("plateless_armor_stand", properties -> new CustomArmorStandItem(false, false, properties));

    public static final Item LIGHT_GRAY_NAME_TAG = registerItem("light_gray_name_tag", properties -> new ColoredNameTagItem(properties, 10329495));
    public static final Item GRAY_NAME_TAG = registerItem("gray_name_tag", properties -> new ColoredNameTagItem(properties, 4673362));
    public static final Item BLACK_NAME_TAG = registerItem("black_name_tag", properties -> new ColoredNameTagItem(properties, 1908001));
    public static final Item BROWN_NAME_TAG = registerItem("brown_name_tag", properties -> new ColoredNameTagItem(properties, 8606770));
    public static final Item RED_NAME_TAG = registerItem("red_name_tag", properties -> new ColoredNameTagItem(properties, 15597568));
    public static final Item ORANGE_NAME_TAG = registerItem("orange_name_tag", properties -> new ColoredNameTagItem(properties, 16351261));
    public static final Item YELLOW_NAME_TAG = registerItem("yellow_name_tag", properties -> new ColoredNameTagItem(properties, 16701501));
    public static final Item LIME_NAME_TAG = registerItem("lime_name_tag", properties -> new ColoredNameTagItem(properties, 8439583));
    public static final Item GREEN_NAME_TAG = registerItem("green_name_tag", properties -> new ColoredNameTagItem(properties, 6192150));
    public static final Item CYAN_NAME_TAG = registerItem("cyan_name_tag", properties -> new ColoredNameTagItem(properties, 1481884));
    public static final Item LIGHT_BLUE_NAME_TAG = registerItem("light_blue_name_tag", properties -> new ColoredNameTagItem(properties, 3847130));
    public static final Item BLUE_NAME_TAG = registerItem("blue_name_tag", properties -> new ColoredNameTagItem(properties, 3949738));
    public static final Item PURPLE_NAME_TAG = registerItem("purple_name_tag", properties -> new ColoredNameTagItem(properties, 8991416));
    public static final Item MAGENTA_NAME_TAG = registerItem("magenta_name_tag", properties -> new ColoredNameTagItem(properties, 13061821));
    public static final Item PINK_NAME_TAG = registerItem("pink_name_tag", properties -> new ColoredNameTagItem(properties, 15961002));

    public static final Item WISP_NAME_TAG = registerItem("wisp_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 6999775, 7570825));
    public static final Item PEACH_NAME_TAG = registerItem("peach_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 14958198, 16750922));
    public static final Item RADIOACTIVE_NAME_TAG = registerItem("radioactive_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 8887944, 2939728));
    public static final Item FRAGRANT_NAME_TAG = registerItem("fragrant_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 11268523, 16747190));
    public static final Item AQUAMARINE_NAME_TAG = registerItem("aquamarine_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 62207, 5029509));
    public static final Item VOLCANIC_NAME_TAG = registerItem("volcanic_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 10327959, 11418432));
    public static final Item BLOSSOM_NAME_TAG = registerItem("blossom_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 16711898, 9850992));
    public static final Item CATACLYSM_NAME_TAG = registerItem("cataclysm_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 2890267, 9719120));
    public static final Item IMMOLATION_NAME_TAG = registerItem("immolation_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 5980195, 11615241));
    public static final Item IRIDESCENT_NAME_TAG = registerItem("iridescent_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 10672383, 15255290));
    public static final Item PRIMORDIAL_NAME_TAG = registerItem("primordial_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 11062654, 16777184));
    public static final Item ASHEN_NAME_TAG = registerItem("ashen_name_tag", properties -> new ColoredNameTagItem(properties.rarity(Rarity.EPIC), 10132122, 4473924));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, name)))));
    }

    public static void registerModItems() {
        BunnysBetterDisplays.LOGGER.info("Registering Mod Items for " + BunnysBetterDisplays.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(SMALL_ITEM_FRAME);
            output.accept(BIG_ITEM_FRAME);
            output.accept(SMALL_GLOW_ITEM_FRAME);
            output.accept(BIG_GLOW_ITEM_FRAME);

            output.accept(SMALL_ARMOR_STAND);
            output.accept(PLATELESS_ARMOR_STAND);
            output.accept(SMALL_PLATELESS_ARMOR_STAND);

            output.accept(ModItems.LIGHT_GRAY_NAME_TAG);
            output.accept(ModItems.GRAY_NAME_TAG);
            output.accept(ModItems.BLACK_NAME_TAG);
            output.accept(ModItems.BROWN_NAME_TAG);
            output.accept(ModItems.RED_NAME_TAG);
            output.accept(ModItems.ORANGE_NAME_TAG);
            output.accept(ModItems.YELLOW_NAME_TAG);
            output.accept(ModItems.LIME_NAME_TAG);
            output.accept(ModItems.GREEN_NAME_TAG);
            output.accept(ModItems.CYAN_NAME_TAG);
            output.accept(ModItems.LIGHT_BLUE_NAME_TAG);
            output.accept(ModItems.BLUE_NAME_TAG);
            output.accept(ModItems.PURPLE_NAME_TAG);
            output.accept(ModItems.MAGENTA_NAME_TAG);
            output.accept(ModItems.PINK_NAME_TAG);

            output.accept(ModItems.WISP_NAME_TAG);
            output.accept(ModItems.PEACH_NAME_TAG);
            output.accept(ModItems.RADIOACTIVE_NAME_TAG);
            output.accept(ModItems.FRAGRANT_NAME_TAG);
            output.accept(ModItems.AQUAMARINE_NAME_TAG);
            output.accept(ModItems.VOLCANIC_NAME_TAG);
            output.accept(ModItems.BLOSSOM_NAME_TAG);
            output.accept(ModItems.CATACLYSM_NAME_TAG);
            output.accept(ModItems.IMMOLATION_NAME_TAG);
            output.accept(ModItems.IRIDESCENT_NAME_TAG);
            output.accept(ModItems.PRIMORDIAL_NAME_TAG);
            output.accept(ModItems.ASHEN_NAME_TAG);
        });
    }
}
