package com.astrion.client;

import com.astrion.Astrion;
import net.minecraft.client.gui.screens.TitleScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

/**
 * Client-side game-bus event handlers.
 *
 * <p>Replaces the vanilla title screen with {@link AstrionTitleScreen} the
 * moment it is about to open.</p>
 */
@EventBusSubscriber(modid = Astrion.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class ClientEvents {
	private ClientEvents() {
	}

	@SubscribeEvent
	public static void onScreenOpening(ScreenEvent.Opening event) {
		if (event.getNewScreen() instanceof TitleScreen
				&& !(event.getNewScreen() instanceof AstrionTitleScreen)) {
			event.setNewScreen(new AstrionTitleScreen());
		}
	}
}
