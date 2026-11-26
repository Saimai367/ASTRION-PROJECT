package com.astrion.client;

import com.astrion.Astrion;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/**
 * Client mod-bus setup. Registers the Astrion space HUD as a GUI layer that
 * draws above the rest of the in-game overlay.
 */
@EventBusSubscriber(modid = Astrion.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class ClientModBusEvents {
	private ClientModBusEvents() {
	}

	@SubscribeEvent
	public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
		event.registerAboveAll(AstrionHud.ID, new AstrionHud());
	}
}
