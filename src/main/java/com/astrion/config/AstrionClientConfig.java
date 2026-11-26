package com.astrion.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Client-only configuration (the on-screen space HUD).
 * Loaded as a CLIENT config at {@code config/astrion-client.toml}.
 */
public final class AstrionClientConfig {
	private AstrionClientConfig() {
	}

	public static final ModConfigSpec SPEC;

	public static final ModConfigSpec.BooleanValue HUD_ENABLED;
	public static final ModConfigSpec.BooleanValue HUD_SHOW_COORDS;

	static {
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

		builder.comment("Astrion on-screen HUD (space info overlay).").push("hud");

		HUD_ENABLED = builder
				.comment("Show the Astrion space HUD (current dimension + coordinates).")
				.define("hudEnabled", true);

		HUD_SHOW_COORDS = builder
				.comment("Include the X/Y/Z coordinates line on the HUD.")
				.define("showCoords", true);

		builder.pop();

		SPEC = builder.build();
	}
}
