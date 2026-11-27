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

	public static final ModConfigSpec.BooleanValue LIMIT_PLAYER_RENDER;
	public static final ModConfigSpec.IntValue MAX_VISIBLE_PLAYERS;
	public static final ModConfigSpec.IntValue PLAYER_RENDER_DISTANCE;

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

		builder.comment("Crowd rendering optimization — render only the nearest players,",
						"to cut client lag on busy servers (SaiMai-style \"Hide players\").")
				.push("render");

		LIMIT_PLAYER_RENDER = builder
				.comment("Only render a limited set of nearby players (off by default).")
				.define("limitPlayerRendering", false);

		MAX_VISIBLE_PLAYERS = builder
				.comment("Maximum number of OTHER players rendered at once.")
				.defineInRange("maxVisiblePlayers", 50, 1, 500);

		PLAYER_RENDER_DISTANCE = builder
				.comment("Don't render other players farther than this many blocks.")
				.defineInRange("playerRenderDistance", 64, 8, 512);

		builder.pop();

		SPEC = builder.build();
	}
}
