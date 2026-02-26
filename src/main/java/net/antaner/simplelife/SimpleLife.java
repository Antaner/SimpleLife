package net.antaner.simplelife;

import net.antaner.simplelife.block.ModBlocks;
import net.antaner.simplelife.item.ModItemGroups;
import net.antaner.simplelife.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimpleLife implements ModInitializer {
	public static final String MOD_ID = "simple-life";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}