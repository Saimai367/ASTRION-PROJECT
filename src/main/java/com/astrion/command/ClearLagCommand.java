package com.astrion.command;

import com.astrion.config.AstrionConfig;
import com.mojang.brigadier.CommandDispatcher;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;

/**
 * {@code /astrion clearlag} — removes dropped items (and optionally XP orbs) from
 * every loaded level to relieve server-side (TPS) lag. Also used by the automatic
 * timer in {@link com.astrion.event.ServerEvents}.
 */
public final class ClearLagCommand {
	private ClearLagCommand() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("astrion")
				.then(Commands.literal("clearlag")
						.requires(src -> src.hasPermission(2))
						.executes(ctx -> {
							MinecraftServer server = ctx.getSource().getServer();
							int removed = clear(server);
							server.getPlayerList().broadcastSystemMessage(
									Component.translatable("message.astrion.clearlag", removed), false);
							return removed;
						})));
	}

	/** Removes dropped items (and, per config, XP orbs) from all levels; returns the count removed. */
	public static int clear(MinecraftServer server) {
		boolean itemsOnly = AstrionConfig.CLEAR_ITEMS_ONLY.get();
		boolean clearXp = !itemsOnly && AstrionConfig.CLEAR_XP_ORBS.get();

		int removed = 0;
		for (ServerLevel level : server.getAllLevels()) {
			// Collect first, then discard, to avoid mutating while iterating.
			List<Entity> toRemove = new ArrayList<>();
			for (Entity entity : level.getAllEntities()) {
				if (entity instanceof ItemEntity || (clearXp && entity instanceof ExperienceOrb)) {
					toRemove.add(entity);
				}
			}
			for (Entity entity : toRemove) {
				entity.discard();
				removed++;
			}
		}
		return removed;
	}
}
