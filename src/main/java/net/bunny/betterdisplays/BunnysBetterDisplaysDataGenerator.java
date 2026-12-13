package net.bunny.betterdisplays;

import net.bunny.betterdisplays.datagen.ModBlockLootTableProvider;
import net.bunny.betterdisplays.datagen.ModBlockTagsProvider;
import net.bunny.betterdisplays.datagen.ModModelProvider;
import net.bunny.betterdisplays.datagen.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class BunnysBetterDisplaysDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
	}
}
