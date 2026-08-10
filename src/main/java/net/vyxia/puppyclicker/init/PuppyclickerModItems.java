/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.vyxia.puppyclicker.init;

import net.vyxia.puppyclicker.items.ClickerItem;
import net.vyxia.puppyclicker.PuppyclickerMod;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import java.util.function.Function;

public class PuppyclickerModItems {
	public static Item CLICKER;

	public static void load() {
		CLICKER = register("clicker", ClickerItem::new);
	}

	private static <I extends Item> I register(String name, Function<Item.Properties, ? extends I> supplier) {
		return (I) Items.registerItem(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(PuppyclickerMod.MODID, name)), (Function<Item.Properties, Item>) supplier);
	}
}