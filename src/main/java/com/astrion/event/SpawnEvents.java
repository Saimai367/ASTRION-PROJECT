package com.astrion.event;

import com.astrion.Astrion;
import com.astrion.config.AstrionConfig;
import com.astrion.world.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/**
 * Makes Astrion's Spawn Station (astrion:spawn) the main world: the first time
 * a player ever joins, they're moved there and it becomes their permanent
 * respawn point (so death without a bed returns them to the station too).
 */
@EventBusSubscriber(modid = Astrion.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public final class SpawnEvents {
	private SpawnEvents() {
	}

	private static final String SPAWNED_FLAG = "astrion:spawned";
	/** Stands on top of the 2-layer station floor (blocks at y=0 and y=1). */
	private static final BlockPos SPAWN_POS = new BlockPos(0, 2, 0);

	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		if (!AstrionConfig.SPAWN_IN_STATION.get()) {
			return;
		}
		if (!(event.getEntity() instanceof ServerPlayer player)) {
			return;
		}

		CompoundTag data = player.getPersistentData();
		if (data.getBoolean(SPAWNED_FLAG)) {
			return; // Already placed on a previous first join.
		}
		data.putBoolean(SPAWNED_FLAG, true);

		ServerLevel station = player.server.getLevel(ModDimensions.SPAWN_LEVEL_KEY);
		if (station == null) {
			Astrion.LOGGER.warn("[Astrion] Spawn Station dimension is missing — keeping vanilla spawn.");
			return;
		}

		// Make the station the permanent respawn, then move the player there.
		player.setRespawnPosition(ModDimensions.SPAWN_LEVEL_KEY, SPAWN_POS, 0.0F, true, false);

		DimensionTransition transition = new DimensionTransition(station,
				new Vec3(SPAWN_POS.getX() + 0.5, SPAWN_POS.getY(), SPAWN_POS.getZ() + 0.5),
				Vec3.ZERO, 0.0F, 0.0F, DimensionTransition.DO_NOTHING);
		player.changeDimension(transition);

		Astrion.LOGGER.info("[Astrion] Placed {} in the Spawn Station.", player.getGameProfile().getName());
	}
}
