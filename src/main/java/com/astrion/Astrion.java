package com.astrion;

import com.astrion.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Astrion — a space roleplay mod for Minecraft (NeoForge).
 *
 * <p>First system: rockets that launch the player into a custom "Space" dimension
 * (and back down again). The {@link Mod} constructor receives the mod event bus,
 * which is where content registration is hooked up.</p>
 */
@Mod(Astrion.MOD_ID)
public class Astrion {
	public static final String MOD_ID = "astrion";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public Astrion(IEventBus modEventBus) {
		LOGGER.info("[Astrion] Booting space roleplay systems...");

		ModItems.register(modEventBus);

		LOGGER.info("[Astrion] Ready for launch.");
	}
}
