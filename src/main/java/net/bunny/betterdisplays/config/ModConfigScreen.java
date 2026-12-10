package net.bunny.betterdisplays.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ModConfigScreen {

    public static Screen create(Screen parent) {
        ModConfig config = ModConfig.INSTANCE;

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("title.betterdisplays.config"))
                .setSavingRunnable(config::save);

        ConfigCategory general = builder.getOrCreateCategory(
                Component.translatable("category.betterdisplays.general"));
        ConfigEntryBuilder entries = builder.entryBuilder();

        general.addEntry(entries.startBooleanToggle(
                        Component.translatable("option.betterdisplays.disableItemFrameInteractionIfChest"),
                        config.disableItemFrameInteractionIfChest)
                .setDefaultValue(true)
                .setTooltip(Component.translatable("option.betterdisplays.disableItemFrameInteractionIfChest.tooltip"))
                .setSaveConsumer(value -> config.disableItemFrameInteractionIfChest = value)
                .build());

        return builder.build();
    }
}