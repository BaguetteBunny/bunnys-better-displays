package net.bunny.betterdisplays.item;

import net.bunny.betterdisplays.BunnysBetterDisplays;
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
import net.minecraft.world.item.ItemFrameItem;

import java.util.function.Function;

public class ModItems {
    public static final Item SMALL_ITEM_FRAME = registerItem("small_item_frame", properties -> new SizedItemFrameItem(EntityType.ITEM_FRAME, -0.25f, properties));
    public static final Item BIG_ITEM_FRAME = registerItem("big_item_frame", properties -> new SizedItemFrameItem(EntityType.ITEM_FRAME, 0.25f, properties));
    public static final Item SMALL_GLOW_ITEM_FRAME = registerItem("small_glow_item_frame", properties -> new SizedItemFrameItem(EntityType.GLOW_ITEM_FRAME, -0.25f, properties));
    public static final Item BIG_GLOW_ITEM_FRAME = registerItem("big_glow_item_frame", properties -> new SizedItemFrameItem(EntityType.GLOW_ITEM_FRAME, 0.25f, properties));

    public static final Item SMALL_ARMOR_STAND = registerItem("small_armor_stand", properties -> new CustomArmorStandItem(true, true, properties));
    public static final Item SMALL_PLATELESS_ARMOR_STAND = registerItem("small_plateless_armor_stand", properties -> new CustomArmorStandItem(false, true, properties));
    public static final Item PLATELESS_ARMOR_STAND = registerItem("plateless_armor_stand", properties -> new CustomArmorStandItem(false, false, properties));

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
        });
    }
}
