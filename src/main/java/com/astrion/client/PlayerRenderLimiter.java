package com.astrion.client;

import com.astrion.Astrion;
import com.astrion.config.AstrionClientConfig;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;

/**
 * Crowd rendering optimization ("Hide players"): on busy servers, render only
 * the nearest N other players within a distance and skip the rest, to cut
 * client-side lag. Inspired by the SaiMai Optimization Sodium add-on, done here
 * natively for NeoForge via render events (no mixins).
 *
 * <p>The visible set is recomputed once per client tick, so the per-frame
 * render check is just a set lookup.</p>
 */
@EventBusSubscriber(modid = Astrion.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class PlayerRenderLimiter {
	private PlayerRenderLimiter() {
	}

	/** UUIDs of the other players allowed to render this tick. */
	private static final Set<UUID> VISIBLE = new HashSet<>();

	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post event) {
		if (!AstrionClientConfig.LIMIT_PLAYER_RENDER.get()) {
			if (!VISIBLE.isEmpty()) {
				VISIBLE.clear();
			}
			return;
		}

		Minecraft mc = Minecraft.getInstance();
		AbstractClientPlayer self = mc.player;
		if (mc.level == null || self == null) {
			VISIBLE.clear();
			return;
		}

		double maxDistSq = Math.pow(AstrionClientConfig.PLAYER_RENDER_DISTANCE.get(), 2);
		int maxCount = AstrionClientConfig.MAX_VISIBLE_PLAYERS.get();

		List<AbstractClientPlayer> players = new ArrayList<>(mc.level.players());
		players.removeIf(p -> p == self || p.distanceToSqr(self) > maxDistSq);
		players.sort(Comparator.comparingDouble(p -> p.distanceToSqr(self)));

		VISIBLE.clear();
		int limit = Math.min(maxCount, players.size());
		for (int i = 0; i < limit; i++) {
			VISIBLE.add(players.get(i).getUUID());
		}
	}

	@SubscribeEvent
	public static void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
		if (!AstrionClientConfig.LIMIT_PLAYER_RENDER.get()) {
			return;
		}
		Player self = Minecraft.getInstance().player;
		Player player = event.getEntity();
		// Never hide the local player (e.g. in third person).
		if (player == self) {
			return;
		}
		if (!VISIBLE.contains(player.getUUID())) {
			event.setCanceled(true);
		}
	}
}
