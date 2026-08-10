package net.vyxia.puppyclicker.data;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.vyxia.puppyclicker.PuppyclickerMod;

public class PuppyclickerDataComponents {
    public static final DataComponentType<Integer> CURRENT_CLICKER_SETTING = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(PuppyclickerMod.MODID, "cur_clicker_setting"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
    public static final DataComponentType<String> ATTACHED_PLAYER = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(PuppyclickerMod.MODID, "attached_player"),
            DataComponentType.<String>builder().persistent(Codec.STRING).build()
    );

    public static void load() {
        PuppyclickerMod.LOGGER.info("Setting up da data for " + PuppyclickerMod.MODID);
    }
}
