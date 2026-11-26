package com.astrion.world;

import com.astrion.Astrion;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

/**
 * Keys for Astrion's custom dimensions.
 *
 * <p>The dimension itself is defined by data (JSON) under
 * {@code data/astrion/dimension/space.json} and
 * {@code data/astrion/dimension_type/space.json}. This class only holds the
 * {@link RegistryKey} so Java code can reference the dimension to teleport into it.</p>
 */
public final class ModDimensions {
	private ModDimensions() {
	}

	/** The orbital "Space" level that rockets launch the player into. */
	public static final RegistryKey<World> SPACE_LEVEL_KEY = RegistryKey.of(
			RegistryKeys.WORLD,
			Identifier.of(Astrion.MOD_ID, "space"));
}
