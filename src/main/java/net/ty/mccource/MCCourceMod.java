package net.ty.mccource;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import net.ty.mccource.block.ModBlocks;
import net.ty.mccource.item.ModItemClass;
import net.ty.mccource.item.ModItemGroup;
import net.ty.mccource.util.ModRegistries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MCCourceMod implements ModInitializer {
	public static final String MOD_ID = "mccource";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroup.registerItemGroups();
		ModItemClass.registerModItem();
		ModBlocks.registerModBlocks();
		ModRegistries.registerModStuffs();
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
