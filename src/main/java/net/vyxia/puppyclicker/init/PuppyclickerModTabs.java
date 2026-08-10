/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.vyxia.puppyclicker.init;

import net.minecraft.world.item.CreativeModeTabs;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

public class PuppyclickerModTabs {
	public static void load() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(tabData -> {
			tabData.accept(PuppyclickerModItems.CLICKER);
		});
	}
}