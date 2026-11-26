package com.astrion;

import net.fabricmc.api.ClientModInitializer;

/**
 * Client-only entrypoint. Reserved for future client systems
 * (custom HUD, rocket-launch effects, star rendering, etc.).
 */
public class AstrionClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// No client-side systems yet.
	}
}
