package com.astrion.registry;

import com.astrion.Astrion;
import com.astrion.item.RocketItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

/** Central registration point for all Astrion items. */
public final class ModItems {
	private ModItems() {
	}

	public static final Item ROCKET = register("rocket",
			new RocketItem(new Item.Settings().maxCount(1)));

	private static Item register(String name, Item item) {
		return Registry.register(Registries.ITEM, Identifier.of(Astrion.MOD_ID, name), item);
	}

	public static void initialize() {
		// Surface the rocket in the Tools & Utilities creative tab.
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
				.register(entries -> entries.add(ROCKET));
	}
}
