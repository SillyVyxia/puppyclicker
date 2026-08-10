/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.vyxia.puppyclicker.init;

import net.vyxia.puppyclicker.PuppyclickerMod;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

public class PuppyclickerModSounds {
	public static SoundEvent CLICKER_PRESS;
	public static SoundEvent CLICKER_RELEASE;

	public static void load() {
		CLICKER_PRESS = register("clicker_press", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("puppyclicker", "clicker_press")));
		CLICKER_RELEASE = register("clicker_release", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("puppyclicker", "clicker_release")));
	}

	private static SoundEvent register(String registryname, SoundEvent element) {
		return Registry.register(BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(PuppyclickerMod.MODID, registryname), element);
	}
}