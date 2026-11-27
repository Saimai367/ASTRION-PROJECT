package com.astrion.client;

import com.astrion.Astrion;
import com.astrion.config.AstrionClientConfig;
import java.util.Map;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

/**
 * A small space-themed HUD overlay: shows the current dimension (with friendly
 * names for Ad Astra's planets/orbits) and the player's coordinates, drawn in
 * Astrion's Thai font in the top-left corner.
 *
 * <p>Self-contained — it reads only vanilla player data and matches Ad Astra
 * dimensions by their string id, so it never needs Ad Astra on the classpath.</p>
 */
public final class AstrionHud implements LayeredDraw.Layer {

	public static final ResourceLocation ID =
			ResourceLocation.fromNamespaceAndPath(Astrion.MOD_ID, "space_hud");

	private static final ResourceLocation FONT =
			ResourceLocation.fromNamespaceAndPath(Astrion.MOD_ID, "prompt");

	private static final int COL_TITLE = 0xFF6EA8FF;
	private static final int COL_TEXT = 0xFFE9EEFC;
	private static final int COL_MUTED = 0xFF9DB0D6;
	private static final int COL_PANEL = 0x9E05060F;

	/** Friendly dimension name translation keys, by dimension id. */
	private static final Map<String, String> DIM_KEYS = Map.ofEntries(
			Map.entry("astrion:spawn", "hud.astrion.dim.spawn"),
			Map.entry("minecraft:overworld", "hud.astrion.dim.overworld"),
			Map.entry("minecraft:the_nether", "hud.astrion.dim.nether"),
			Map.entry("minecraft:the_end", "hud.astrion.dim.end"),
			Map.entry("ad_astra:moon", "hud.astrion.dim.moon"),
			Map.entry("ad_astra:mars", "hud.astrion.dim.mars"),
			Map.entry("ad_astra:venus", "hud.astrion.dim.venus"),
			Map.entry("ad_astra:mercury", "hud.astrion.dim.mercury"),
			Map.entry("ad_astra:glacio", "hud.astrion.dim.glacio"),
			Map.entry("ad_astra:earth_orbit", "hud.astrion.dim.earth_orbit"),
			Map.entry("ad_astra:moon_orbit", "hud.astrion.dim.moon_orbit"),
			Map.entry("ad_astra:mars_orbit", "hud.astrion.dim.mars_orbit"),
			Map.entry("ad_astra:venus_orbit", "hud.astrion.dim.venus_orbit"),
			Map.entry("ad_astra:mercury_orbit", "hud.astrion.dim.mercury_orbit"),
			Map.entry("ad_astra:glacio_orbit", "hud.astrion.dim.glacio_orbit"));

	@Override
	public void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
		if (!AstrionClientConfig.HUD_ENABLED.get()) {
			return;
		}

		Minecraft mc = Minecraft.getInstance();
		Player player = mc.player;
		if (player == null || mc.options.hideGui || mc.getDebugOverlay().showDebugScreen()) {
			return;
		}

		Font font = mc.font;

		Component title = styled("✦ ASTRION");
		MutableComponent dim = Component.translatable("hud.astrion.dim").withStyle(s -> s.withFont(FONT));
		dim.append(styled(": ")).append(dimensionName(player.level().dimension().location()));

		boolean showCoords = AstrionClientConfig.HUD_SHOW_COORDS.get();
		Component coords = showCoords
				? styled(String.format("%d  %d  %d",
						(int) Math.floor(player.getX()),
						(int) Math.floor(player.getY()),
						(int) Math.floor(player.getZ())))
				: null;

		int pad = 4;
		int lineH = font.lineHeight + 2;
		int lines = coords != null ? 3 : 2;

		int width = Math.max(font.width(title), font.width(dim));
		if (coords != null) {
			width = Math.max(width, font.width(coords));
		}

		int x = 6;
		int y = 6;
		graphics.fill(x, y, x + width + pad * 2, y + lineH * lines + pad * 2, COL_PANEL);

		int tx = x + pad;
		int ty = y + pad;
		graphics.drawString(font, title, tx, ty, COL_TITLE);
		graphics.drawString(font, dim, tx, ty + lineH, COL_TEXT);
		if (coords != null) {
			graphics.drawString(font, coords, tx, ty + lineH * 2, COL_MUTED);
		}
	}

	private static Component styled(String text) {
		return Component.literal(text).withStyle(s -> s.withFont(FONT));
	}

	private Component dimensionName(ResourceLocation id) {
		String key = DIM_KEYS.get(id.toString());
		if (key != null) {
			return Component.translatable(key).withStyle(s -> s.withFont(FONT));
		}
		// Unknown dimension: prettify the raw path (e.g. "my_dim" -> "My Dim").
		String[] parts = id.getPath().split("_");
		StringBuilder sb = new StringBuilder();
		for (String part : parts) {
			if (part.isEmpty()) {
				continue;
			}
			if (sb.length() > 0) {
				sb.append(' ');
			}
			sb.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
		}
		return styled(sb.toString());
	}
}
