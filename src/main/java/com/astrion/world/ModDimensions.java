package com.astrion.world;

import com.astrion.Astrion;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

/**
 * Keys for Astrion's custom dimensions.
 *
 * <p>The dimension itself is defined by data (JSON) under
 * {@code data/astrion/dimension/space.json} and
 * {@code data/astrion/dimension_type/space.json}. This class only holds the
 * {@link ResourceKey} so Java code can reference the dimension to teleport into it.</p>
 */
public final class ModDimensions {
	private ModDimensions() {
	}

	/** The orbital "Space" level that rockets launch the player into. */
	public static final ResourceKey<Level> SPACE_LEVEL_KEY = ResourceKey.create(
			Registries.DIMENSION,
			ResourceLocation.fromNamespaceAndPath(Astrion.MOD_ID, "space"));
}
