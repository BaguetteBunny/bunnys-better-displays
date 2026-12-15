package net.bunny.betterdisplays.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.api.Requirement;
import me.shedaniel.clothconfig2.gui.entries.BooleanListEntry;
import net.bunny.betterdisplays.BunnysBetterDisplays;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public class ModConfigScreen {

    public static Screen create(Screen parent) {
        ModConfig config = ModConfig.INSTANCE;

        // Title
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("title." + BunnysBetterDisplays.MOD_ID + ".config"))
                .setSavingRunnable(config::save);

        // Categories
        ConfigCategory armorStand = builder.getOrCreateCategory(
                Component.translatable("category." + BunnysBetterDisplays.MOD_ID + ".armorstand"));
        ConfigCategory itemFrame = builder.getOrCreateCategory(
                Component.translatable("category." + BunnysBetterDisplays.MOD_ID + ".itemframe"));
        ConfigCategory nameTag = builder.getOrCreateCategory(
                Component.translatable("category." + BunnysBetterDisplays.MOD_ID + ".nametag"));
        ConfigCategory painting = builder.getOrCreateCategory(
                Component.translatable("category." + BunnysBetterDisplays.MOD_ID + ".painting"));
        ConfigCategory sign = builder.getOrCreateCategory(
                Component.translatable("category." + BunnysBetterDisplays.MOD_ID + ".sign"));
        ConfigEntryBuilder entries = builder.entryBuilder();

        // Armor Stand Config
        makeBooleanConfig(armorStand, entries,
                "allowArmorStandSwapAllItems",
                config.allowArmorStandSwapAllItems,
                true,
                value -> config.allowArmorStandSwapAllItems = value);

        makeBooleanConfig(armorStand, entries,
                "allowArmorStandHaveArms",
                config.allowArmorStandHaveArms,
                true,
                value -> config.allowArmorStandHaveArms = value);

        BooleanListEntry allowInvisibleArmorStand = makeBooleanConfig(armorStand, entries,
                "allowArmorStandsTurnInvisible",
                config.allowArmorStandsTurnInvisible,
                true,
                value -> config.allowArmorStandsTurnInvisible = value);

        makeBooleanConfig(armorStand, entries,
                "darkenInvisibleAndEmptyArmorStands",
                config.darkenInvisibleAndEmptyArmorStands,
                true,
                value -> config.darkenInvisibleAndEmptyArmorStands = value,
                Requirement.isTrue(allowInvisibleArmorStand));

        // Item Frame Configs
        makeBooleanConfig(itemFrame, entries,
                "disableItemFrameInteractionIfChest",
                config.disableItemFrameInteractionIfChest,
                true,
                value -> config.disableItemFrameInteractionIfChest = value);

        BooleanListEntry allowInvisibleItemFrame = makeBooleanConfig(itemFrame, entries,
                "allowItemFramesTurnInvisible",
                config.allowItemFramesTurnInvisible,
                true,
                value -> config.allowItemFramesTurnInvisible = value);

        makeBooleanConfig(itemFrame, entries,
                "darkenInvisibleAndEmptyItemFrames",
                config.darkenInvisibleAndEmptyItemFrames,
                true,
                value -> config.darkenInvisibleAndEmptyItemFrames = value,
                Requirement.isTrue(allowInvisibleItemFrame));

        // Name Tag
        makeBooleanConfig(nameTag, entries,
                "allowBoldNameTag",
                config.allowBoldNameTag,
                true,
                value -> config.allowBoldNameTag = value);
        makeBooleanConfig(nameTag, entries,
                "allowItalicNameTag",
                config.allowItalicNameTag,
                true,
                value -> config.allowItalicNameTag = value);
        makeBooleanConfig(nameTag, entries,
                "allowObfuscatedNameTag",
                config.allowObfuscatedNameTag,
                true,
                value -> config.allowObfuscatedNameTag = value);

        // Painting
        makeBooleanConfig(painting, entries,
                "allowPaintingPreviewInStonecutter",
                config.allowPaintingPreviewInStonecutter,
                true,
                value -> config.allowPaintingPreviewInStonecutter = value);

        // Sign
        makeBooleanConfig(sign, entries,
                "allowHangingSignEquipItems",
                config.allowHangingSignEquipItems,
                true,
                value -> config.allowHangingSignEquipItems = value);
        makeBooleanConfig(sign, entries,
                "allowBoldSign",
                config.allowBoldSign,
                true,
                value -> config.allowBoldSign = value);
        makeBooleanConfig(sign, entries,
                "allowItalicSign",
                config.allowItalicSign,
                true,
                value -> config.allowItalicSign = value);
        makeBooleanConfig(sign, entries,
                "allowObfuscatedSign",
                config.allowObfuscatedSign,
                true,
                value -> config.allowObfuscatedSign = value);

        return builder.build();
    }

    private static BooleanListEntry makeBooleanConfig(ConfigCategory category, ConfigEntryBuilder entries, String key, boolean current, boolean defaultValue, Consumer<Boolean> saveConsumer, @Nullable Requirement requirement) {
        String langKey = "option." + BunnysBetterDisplays.MOD_ID + "." + key;

        var entry = entries.startBooleanToggle(Component.translatable(langKey), current)
                .setDefaultValue(defaultValue)
                .setSaveConsumer(saveConsumer);

        if (Language.getInstance().has(langKey + ".tooltip")) entry.setTooltip(Component.translatable(langKey + ".tooltip"));

        if (requirement != null) entry.setRequirement(requirement);

        BooleanListEntry built = entry.build();
        category.addEntry(built);
        return built;
    }

    private static BooleanListEntry makeBooleanConfig(ConfigCategory category, ConfigEntryBuilder entries, String key, boolean current, boolean defaultValue, Consumer<Boolean> saveConsumer) {
        return makeBooleanConfig(category, entries, key, current, defaultValue, saveConsumer, null);
    }
}