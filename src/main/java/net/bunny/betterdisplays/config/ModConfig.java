package net.bunny.betterdisplays.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("betterdisplays.json");

    public static final ModConfig INSTANCE = load();

    // Armor Stand
    public boolean allowArmorStandSwapAllItems = true;
    public boolean allowArmorStandHaveArms = true;
    public boolean allowArmorStandsTurnInvisible = true;
    public boolean darkenInvisibleAndEmptyArmorStands = true;

    // Item Frame
    public boolean disableItemFrameInteractionIfChest = true;
    public boolean allowItemFramesTurnInvisible = true;
    public boolean darkenInvisibleAndEmptyItemFrames = true;

    // Name Tag
    public boolean allowBoldNameTag = true;
    public boolean allowItalicNameTag = true;
    public boolean allowObfuscatedNameTag = true;

    // Painting
    public boolean allowPaintingPreviewInStonecutter = true;

    // Sign
    public boolean allowHangingSignEquipItems = true;
    public boolean allowBoldSign = true;
    public boolean allowItalicSign = true;
    public boolean allowObfuscatedSign = true;

    private static ModConfig load() {
        if (Files.exists(PATH)) {
            try (Reader reader = Files.newBufferedReader(PATH)) {
                ModConfig config = GSON.fromJson(reader, ModConfig.class);
                if (config != null) return config;
            } catch (Exception e) {
                System.err.println("[BunnysBetterDisplays] Failed to read config, using defaults: " + e);
            }
        }
        ModConfig config = new ModConfig();
        config.save();
        return config;
    }

    public void save() {
        try (Writer writer = Files.newBufferedWriter(PATH)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            System.err.println("[BunnysBetterDisplays] Failed to save config: " + e);
        }
    }
}