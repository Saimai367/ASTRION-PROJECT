package com.astrion.registry;

import com.astrion.Astrion;
import com.astrion.item.RocketItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Central registration point for all Astrion items. */
public final class ModItems {
	private ModItems() {
	}

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Astrion.MOD_ID);

	/** The Rocket — launches the player to and from the Space dimension. */
	public static final DeferredItem<Item> ROCKET = ITEMS.registerItem("rocket",
			RocketItem::new, new Item.Properties().stacksTo(1));

	public static void register(IEventBus modEventBus) {
		ITEMS.register(modEventBus);
		modEventBus.addListener(ModItems::onBuildCreativeTab);
	}

	private static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
		// Surface the rocket in the "Tools & Utilities" creative tab.
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			event.accept(ROCKET.get());
		}
	}
}
