package com.astrion;

import com.astrion.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Astrion — a space roleplay mod for Minecraft (Fabric).
 *
 * <p>First system: rockets that launch the player into a custom "Space" dimension
 * (and back down again). This is the common entrypoint, loaded on both the
 * dedicated server and the client.</p>
 */
public class Astrion implements ModInitializer {
	public static final String MOD_ID = "astrion";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("[Astrion] Booting space roleplay systems...");

		ModItems.initialize();

		LOGGER.info("[Astrion] Ready for launch.");
	}
}
