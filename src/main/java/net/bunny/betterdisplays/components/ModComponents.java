package net.bunny.betterdisplays.components;

import net.bunny.betterdisplays.BunnysBetterDisplays;
import net.bunny.betterdisplays.components.custom.NameTagProperties;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModComponents {
    public static final DataComponentType<NameTagProperties> NAME_TAG_PROPERTIES = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(BunnysBetterDisplays.MOD_ID, "name_tag_properties"),
            DataComponentType.<NameTagProperties>builder()
                    .persistent(NameTagProperties.CODEC)
                    .networkSynchronized(NameTagProperties.STREAM_CODEC)
                    .build());

    public static void registerModComponents() {
        BunnysBetterDisplays.LOGGER.info("Registering Mod Components for " + BunnysBetterDisplays.MOD_ID);
    }
}
