package com.astrion.item;

import com.astrion.Astrion;
import com.astrion.world.ModDimensions;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;

/**
 * The Rocket. Right-click to launch:
 * <ul>
 *   <li>From anywhere else → up into the {@code astrion:space} dimension,
 *       landing on a freshly-built glass launch platform.</li>
 *   <li>From space → back down to the Overworld surface.</li>
 * </ul>
 */
public class RocketItem extends Item {
	/** Height the player is placed at when arriving in space. */
	private static final int SPACE_ARRIVAL_Y = 120;
	/** Half-width of the glass platform built on arrival (radius in blocks). */
	private static final int PLATFORM_RADIUS = 2;
	/** Launch cooldown in ticks (2 seconds). */
	private static final int COOLDOWN_TICKS = 40;

	public RocketItem(Settings settings) {
		super(settings);
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
		ItemStack stack = user.getStackInHand(hand);

		// Only run the launch logic on the logical server with a real player.
		if (world.isClient || !(user instanceof ServerPlayerEntity player)) {
			return TypedActionResult.success(stack, world.isClient());
		}

		ServerWorld currentWorld = (ServerWorld) world;
		boolean inSpace = currentWorld.getRegistryKey() == ModDimensions.SPACE_LEVEL_KEY;

		ServerWorld destination = inSpace
				? currentWorld.getServer().getOverworld()
				: currentWorld.getServer().getWorld(ModDimensions.SPACE_LEVEL_KEY);

		if (destination == null) {
			Astrion.LOGGER.warn("[Astrion] Space dimension is missing — cannot launch rocket.");
			return TypedActionResult.fail(stack);
		}

		TeleportTarget target = inSpace
				? buildOverworldTarget(destination, player)
				: buildSpaceTarget(destination, player);

		// Launch sound at the departure point.
		currentWorld.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_FIREWORK_ROCKET_LAUNCH,
				SoundCategory.PLAYERS, 1.0F, 0.6F);

		FabricDimensions.teleport(player, destination, target);

		player.getItemCooldownManager().set(this, COOLDOWN_TICKS);
		return TypedActionResult.success(stack, false);
	}

	private TeleportTarget buildSpaceTarget(ServerWorld space, ServerPlayerEntity player) {
		int x = (int) Math.floor(player.getX());
		int z = (int) Math.floor(player.getZ());

		// Build a small glass platform so the player doesn't fall into the void.
		int platformY = SPACE_ARRIVAL_Y - 1;
		for (int dx = -PLATFORM_RADIUS; dx <= PLATFORM_RADIUS; dx++) {
			for (int dz = -PLATFORM_RADIUS; dz <= PLATFORM_RADIUS; dz++) {
				space.setBlockState(new BlockPos(x + dx, platformY, z + dz), Blocks.GLASS.getDefaultState());
			}
		}

		Vec3d pos = new Vec3d(x + 0.5, SPACE_ARRIVAL_Y, z + 0.5);
		return new TeleportTarget(space, pos, Vec3d.ZERO, player.getYaw(), player.getPitch(),
				TeleportTarget.NO_OP);
	}

	private TeleportTarget buildOverworldTarget(ServerWorld overworld, ServerPlayerEntity player) {
		int x = (int) Math.floor(player.getX());
		int z = (int) Math.floor(player.getZ());
		int surfaceY = overworld.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z);

		Vec3d pos = new Vec3d(x + 0.5, surfaceY, z + 0.5);
		return new TeleportTarget(overworld, pos, Vec3d.ZERO, player.getYaw(), player.getPitch(),
				TeleportTarget.NO_OP);
	}
}
