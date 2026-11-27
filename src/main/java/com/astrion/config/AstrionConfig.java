package com.astrion.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Astrion's configuration — currently the server-side anti-lag ("clearlag") options.
 * Loaded as a COMMON config at {@code config/astrion-common.toml}.
 */
public final class AstrionConfig {
	private AstrionConfig() {
	}

	public static final ModConfigSpec SPEC;

	public static final ModConfigSpec.BooleanValue AUTO_CLEAR_ENABLED;
	public static final ModConfigSpec.IntValue AUTO_CLEAR_INTERVAL_MINUTES;
	public static final ModConfigSpec.IntValue WARN_SECONDS;
	public static final ModConfigSpec.BooleanValue CLEAR_ITEMS_ONLY;
	public static final ModConfigSpec.BooleanValue CLEAR_XP_ORBS;

	public static final ModConfigSpec.BooleanValue SPAWN_IN_STATION;

	static {
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

		builder.comment("Where players begin the game.").push("spawn");

		SPAWN_IN_STATION = builder
				.comment("New players start in Astrion's Spawn Station dimension (astrion:spawn)",
						"instead of the Overworld, and respawn there. Set false to keep vanilla spawn.")
				.define("spawnInStation", true);

		builder.pop();

		builder.comment("Anti-lag: periodically remove dropped items/orbs that build up on the ground.")
				.push("clearlag");

		AUTO_CLEAR_ENABLED = builder
				.comment("Automatically clear dropped items on a timer.")
				.define("autoClearEnabled", true);

		AUTO_CLEAR_INTERVAL_MINUTES = builder
				.comment("Minutes between automatic clears.")
				.defineInRange("autoClearIntervalMinutes", 10, 1, 240);

		WARN_SECONDS = builder
				.comment("Seconds of warning broadcast before an automatic clear (0 = no warning).")
				.defineInRange("warnSecondsBefore", 10, 0, 120);

		CLEAR_ITEMS_ONLY = builder
				.comment("If true, only dropped items are cleared (safest). If false, XP orbs may also be cleared.")
				.define("clearItemsOnly", true);

		CLEAR_XP_ORBS = builder
				.comment("When clearItemsOnly is false, also clear floating XP orbs.")
				.define("clearXpOrbs", true);

		builder.pop();

		SPEC = builder.build();
	}
}
