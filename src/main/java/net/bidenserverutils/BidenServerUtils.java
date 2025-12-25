package net.bidenserverutils;

import net.bidenserverutils.command.BidenCommands;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BidenServerUtils implements ModInitializer {
	public static final String MOD_ID = "bidenserverutils";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		BidenCommands.registerCommands();
	}
}