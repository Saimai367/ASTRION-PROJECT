package com.astrion.item;

import com.astrion.Astrion;
import com.astrion.world.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

/**
 * The Rocket — a quick shortcut into space. Right-click to launch:
 * <ul>
 *   <li>From anywhere else → up into Ad Astra's {@code ad_astra:earth_orbit}
 *       dimension, landing on a freshly-built glass platform.</li>
 *   <li>From orbit → back down to the Overworld surface.</li>
 * </ul>
 *
 * <p>Note: Ad Astra has its own rockets and launch flow; this item is just a
 * lightweight teleport for roleplay/testing.</p>
 */
public class RocketItem extends Item {
	/** Height the player is placed at when arriving in space. */
	private static final int SPACE_ARRIVAL_Y = 120;
	/** Half-width of the glass platform built on arrival (radius in blocks). */
	private static final int PLATFORM_RADIUS = 2;
	/** Launch cooldown in ticks (2 seconds). */
	private static final int COOLDOWN_TICKS = 40;

	public RocketItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);

		// Only run the launch logic on the logical server with a real player.
		if (level.isClientSide || !(player instanceof ServerPlayer serverPlayer)) {
			return InteractionResultHolder.success(stack);
		}

		ServerLevel current = (ServerLevel) level;
		boolean inSpace = current.dimension() == ModDimensions.ORBIT_LEVEL_KEY;

		ServerLevel destination = inSpace
				? current.getServer().overworld()
				: current.getServer().getLevel(ModDimensions.ORBIT_LEVEL_KEY);

		if (destination == null) {
			Astrion.LOGGER.warn("[Astrion] Ad Astra orbit dimension ({}) is missing — is Ad Astra installed?",
					ModDimensions.ORBIT_LEVEL_KEY.location());
			player.displayClientMessage(Component.translatable("message.astrion.no_orbit"), true);
			return InteractionResultHolder.fail(stack);
		}

		DimensionTransition transition = inSpace
				? buildOverworldTarget(destination, serverPlayer)
				: buildSpaceTarget(destination, serverPlayer);

		// Launch sound at the departure point.
		current.playSound(null, serverPlayer.blockPosition(), SoundEvents.FIREWORK_ROCKET_LAUNCH,
				SoundSource.PLAYERS, 1.0F, 0.6F);

		serverPlayer.changeDimension(transition);
		serverPlayer.getCooldowns().addCooldown(this, COOLDOWN_TICKS);
		return InteractionResultHolder.success(stack);
	}

	private DimensionTransition buildSpaceTarget(ServerLevel space, ServerPlayer player) {
		int x = player.getBlockX();
		int z = player.getBlockZ();

		// Build a small glass platform so the player doesn't fall into the void.
		int platformY = SPACE_ARRIVAL_Y - 1;
		for (int dx = -PLATFORM_RADIUS; dx <= PLATFORM_RADIUS; dx++) {
			for (int dz = -PLATFORM_RADIUS; dz <= PLATFORM_RADIUS; dz++) {
				space.setBlockAndUpdate(new BlockPos(x + dx, platformY, z + dz),
						Blocks.GLASS.defaultBlockState());
			}
		}

		Vec3 pos = new Vec3(x + 0.5, SPACE_ARRIVAL_Y, z + 0.5);
		return new DimensionTransition(space, pos, Vec3.ZERO, player.getYRot(), player.getXRot(),
				DimensionTransition.DO_NOTHING);
	}

	private DimensionTransition buildOverworldTarget(ServerLevel overworld, ServerPlayer player) {
		int x = player.getBlockX();
		int z = player.getBlockZ();
		int surfaceY = overworld.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);

		Vec3 pos = new Vec3(x + 0.5, surfaceY, z + 0.5);
		return new DimensionTransition(overworld, pos, Vec3.ZERO, player.getYRot(), player.getXRot(),
				DimensionTransition.DO_NOTHING);
	}
}
