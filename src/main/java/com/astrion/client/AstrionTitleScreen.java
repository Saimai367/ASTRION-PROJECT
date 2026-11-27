package com.astrion.client;

import com.astrion.Astrion;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.gui.ModListScreen;

/**
 * Astrion's custom main menu — a space-themed title screen.
 *
 * <p>Draws a starfield background, the "ASTRION" wordmark in the Kanit font and
 * a Thai subtitle in Prompt, over the standard set of menu buttons. Swapped in
 * for the vanilla {@link net.minecraft.client.gui.screens.TitleScreen} by
 * {@link ClientEvents}.</p>
 */
public class AstrionTitleScreen extends Screen {
	private static final ResourceLocation BACKGROUND =
			ResourceLocation.fromNamespaceAndPath(Astrion.MOD_ID, "textures/gui/title_background.png");
	private static final int BG_W = 1024;
	private static final int BG_H = 576;

	private static final ResourceLocation FONT_KANIT =
			ResourceLocation.fromNamespaceAndPath(Astrion.MOD_ID, "kanit_semibold");
	private static final ResourceLocation FONT_PROMPT =
			ResourceLocation.fromNamespaceAndPath(Astrion.MOD_ID, "prompt");

	public AstrionTitleScreen() {
		super(Component.literal("Astrion"));
	}

	@Override
	protected void init() {
		if (this.minecraft == null) {
			return;
		}

		final int bw = 200;
		final int bh = 20;
		final int gap = 4;
		final int cx = this.width / 2;
		int y = this.height / 2 - 12;

		addRenderableWidget(Button.builder(Component.translatable("menu.singleplayer"),
						b -> this.minecraft.setScreen(new SelectWorldScreen(this)))
				.bounds(cx - bw / 2, y, bw, bh).build());
		y += bh + gap;

		addRenderableWidget(Button.builder(Component.translatable("menu.multiplayer"),
						b -> this.minecraft.setScreen(new JoinMultiplayerScreen(this)))
				.bounds(cx - bw / 2, y, bw, bh).build());
		y += bh + gap;

		addRenderableWidget(Button.builder(Component.literal("Mods"),
						b -> this.minecraft.setScreen(new ModListScreen(this)))
				.bounds(cx - bw / 2, y, bw, bh).build());
		y += bh + gap;

		// Options + Language on one row.
		addRenderableWidget(Button.builder(Component.translatable("menu.options"),
						b -> this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options)))
				.bounds(cx - bw / 2, y, 98, bh).build());
		addRenderableWidget(Button.builder(Component.translatable("options.language"),
						b -> this.minecraft.setScreen(new LanguageSelectScreen(this,
								this.minecraft.options, this.minecraft.getLanguageManager())))
				.bounds(cx + 2, y, 98, bh).build());
		y += bh + gap;

		addRenderableWidget(Button.builder(Component.translatable("menu.quit"),
						b -> this.minecraft.stop())
				.bounds(cx - bw / 2, y, bw, bh).build());
	}

	@Override
	public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
		// Dark space backdrop first, so there's always a solid background even if the
		// texture is missing or fails to load.
		graphics.fillGradient(0, 0, this.width, this.height, 0xFF0B1026, 0xFF05060F);
		// Then stretch the 512x288 starfield over the whole screen.
		graphics.blit(BACKGROUND, 0, 0, this.width, this.height,
				0.0F, 0.0F, BG_W, BG_H, BG_W, BG_H);
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
		this.renderBackground(graphics, mouseX, mouseY, partialTick);
		super.render(graphics, mouseX, mouseY, partialTick);
		drawBranding(graphics);
	}

	private void drawBranding(GuiGraphics graphics) {
		// "ASTRION" wordmark (Kanit), scaled up.
		Component wordmark = Component.literal("ASTRION")
				.withStyle(s -> s.withFont(FONT_KANIT));
		graphics.pose().pushPose();
		graphics.pose().translate(this.width / 2.0, this.height * 0.16, 0.0);
		graphics.pose().scale(4.0F, 4.0F, 1.0F);
		graphics.drawCenteredString(this.font, wordmark, 0, 0, 0xFFEAF2FF);
		graphics.pose().popPose();

		// Thai subtitle (Prompt), smaller.
		Component subtitle = Component.translatable("menu.astrion.subtitle")
				.withStyle(s -> s.withFont(FONT_PROMPT));
		graphics.pose().pushPose();
		graphics.pose().translate(this.width / 2.0, this.height * 0.16 + 42.0, 0.0);
		graphics.pose().scale(1.4F, 1.4F, 1.0F);
		graphics.drawCenteredString(this.font, subtitle, 0, 0, 0xFFAAB8D8);
		graphics.pose().popPose();

		// Version footer.
		Component version = Component.literal("Astrion v0.1.0")
				.withStyle(s -> s.withFont(FONT_PROMPT));
		graphics.drawString(this.font, version, 4, this.height - 12, 0xFF8899BB, false);
	}
}
