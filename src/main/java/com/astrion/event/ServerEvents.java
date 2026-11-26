package com.astrion.event;

import com.astrion.Astrion;
import com.astrion.command.ClearLagCommand;
import com.astrion.config.AstrionConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Server-side (game bus) handlers: registers {@code /astrion clearlag} and runs
 * the automatic anti-lag clear on a timer.
 */
@EventBusSubscriber(modid = Astrion.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public final class ServerEvents {
	private ServerEvents() {
	}

	private static final int TICKS_PER_SECOND = 20;
	private static int tickCounter = 0;

	@SubscribeEvent
	public static void onRegisterCommands(RegisterCommandsEvent event) {
		ClearLagCommand.register(event.getDispatcher());
	}

	@SubscribeEvent
	public static void onServerStopping(ServerStoppingEvent event) {
		// Reset the shared counter so a new world/session starts a fresh cycle.
		tickCounter = 0;
	}

	@SubscribeEvent
	public static void onServerTick(ServerTickEvent.Post event) {
		if (!AstrionConfig.AUTO_CLEAR_ENABLED.get()) {
			tickCounter = 0;
			return;
		}

		final MinecraftServer server = event.getServer();
		final int intervalTicks = AstrionConfig.AUTO_CLEAR_INTERVAL_MINUTES.get() * 60 * TICKS_PER_SECOND;
		final int warnTicks = AstrionConfig.WARN_SECONDS.get() * TICKS_PER_SECOND;

		tickCounter++;

		// Warn once, 'warnSecondsBefore' seconds before the clear.
		if (warnTicks > 0 && intervalTicks - tickCounter == warnTicks) {
			server.getPlayerList().broadcastSystemMessage(
					Component.translatable("message.astrion.clearlag.warn",
							AstrionConfig.WARN_SECONDS.get()), false);
		}

		if (tickCounter >= intervalTicks) {
			tickCounter = 0;
			int removed = ClearLagCommand.clear(server);
			server.getPlayerList().broadcastSystemMessage(
					Component.translatable("message.astrion.clearlag", removed), false);
		}
	}
}
