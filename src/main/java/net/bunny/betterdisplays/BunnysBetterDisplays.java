package net.bunny.betterdisplays;

import net.bunny.betterdisplays.block.ModBlockEntities;
import net.bunny.betterdisplays.block.ModBlocks;
import net.bunny.betterdisplays.components.ModComponents;
import net.bunny.betterdisplays.events.ModEvents;
import net.bunny.betterdisplays.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BunnysBetterDisplays implements ModInitializer {
	public static final String MOD_ID = "bunnys-better-displays";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModComponents.registerModComponents();
		ModItems.registerModItems();

		ModEvents.register();
		ModBlocks.registerModBlocks();
		ModBlockEntities.registerBlockEntities();
	}
}
