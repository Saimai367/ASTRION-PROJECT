package com.astrion.world;

import com.astrion.Astrion;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

/**
 * References to the dimensions Astrion uses.
 *
 * <p>Astrion does not define its own space dimension — it reuses <b>Ad Astra</b>'s
 * orbit dimensions (the empty "floating in open space" voids where space stations
 * are built). This class just holds the {@link ResourceKey} so Astrion code (e.g.
 * the rocket) can teleport the player there.</p>
 */
public final class ModDimensions {
	private ModDimensions() {
	}

	/** Ad Astra's Earth-orbit dimension — empty deep space above Earth. */
	public static final ResourceKey<Level> ORBIT_LEVEL_KEY = ResourceKey.create(
			Registries.DIMENSION,
			ResourceLocation.fromNamespaceAndPath("ad_astra", "earth_orbit"));

	/** Astrion's own "Spawn Station" — the main world players start in. */
	public static final ResourceKey<Level> SPAWN_LEVEL_KEY = ResourceKey.create(
			Registries.DIMENSION,
			ResourceLocation.fromNamespaceAndPath(Astrion.MOD_ID, "spawn"));
}
