package net.vyxia.puppyclicker;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.vyxia.puppyclicker.data.PuppyclickerDataComponents;
import net.vyxia.puppyclicker.packets.ClientboundTweenCameraPayload;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.vyxia.puppyclicker.init.PuppyclickerModTabs;
import net.vyxia.puppyclicker.init.PuppyclickerModSounds;
import net.vyxia.puppyclicker.init.PuppyclickerModItems;

import net.fabricmc.api.ModInitializer;

public class PuppyclickerMod implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger(PuppyclickerMod.class);
	public static final String MODID = "puppyclicker";

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Puppy Clicker");
		PuppyclickerModSounds.load();
		PuppyclickerModTabs.load();
		PuppyclickerModItems.load();
		PuppyclickerDataComponents.load();
		PayloadTypeRegistry.clientboundPlay().register(ClientboundTweenCameraPayload.TYPE, ClientboundTweenCameraPayload.CODEC);
	}
	public static float getLookAtX(Entity entity, final EntityAnchorArgument.Anchor anchor, final Vec3 pos) {
		Vec3 from = anchor.apply(entity);
		double xd = pos.x - from.x;
		double yd = pos.y - from.y;
		double zd = pos.z - from.z;
		double sd = Math.sqrt(xd * xd + zd * zd);
		return Mth.wrapDegrees((float)(-(Mth.atan2(yd, sd) * 180.0F / (float)Math.PI)));
	}
	public static float getLookAtY(Entity entity, final EntityAnchorArgument.Anchor anchor, final Vec3 pos) {
		Vec3 from = anchor.apply(entity);
		double xd = pos.x - from.x;
        double zd = pos.z - from.z;
		return Mth.wrapDegrees((float)(Mth.atan2(zd, xd) * 180.0F / (float)Math.PI) - 90.0F);
	}
}