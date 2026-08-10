package net.vyxia.puppyclicker;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.vyxia.puppyclicker.PuppyclickerMod;
import net.vyxia.puppyclicker.packets.ClientboundTweenCameraPayload;
import net.vyxia.puppyclicker.tweens.Ease;
import net.vyxia.puppyclicker.tweens.Tween;
import net.vyxia.puppyclicker.tweens.TweenManager;

import java.util.concurrent.*;
import java.util.logging.Logger;

@Environment(EnvType.CLIENT)
public class PuppyclickerModClient implements ClientModInitializer {
	public enum CLICKER_SETTINGS {
		SOUND(0),
		LOOK_AT(1),
		BOTH(2);

		private int id;

		CLICKER_SETTINGS(int id){
			this.id = id;
		}

		public int getValue() {
			return id;
		}
	}

	@Override
	public void onInitializeClient() {
		PuppyclickerMod.LOGGER.info("Initializing Puppy Clicker Client");
		ClientPlayNetworking.registerGlobalReceiver(ClientboundTweenCameraPayload.TYPE, (payload, context) -> {
			Player attachedPlr = context.player();
            float x = PuppyclickerMod.getLookAtX(attachedPlr, EntityAnchorArgument.Anchor.EYES, payload.pos());
			float y = PuppyclickerMod.getLookAtY(attachedPlr, EntityAnchorArgument.Anchor.EYES, payload.pos());
			Tween twnX = TweenManager.create(attachedPlr.getXRot(), x, 0.25f, Ease.BACK_OUT, (n) -> lookAtTweenerX(n, attachedPlr));
			twnX.onFinish = (n) -> lookAtTweenerX(n, attachedPlr);
			twnX.start();
			Tween twnY = TweenManager.create(attachedPlr.getYRot(), y, 0.25f, Ease.BACK_OUT, (n) -> lookAtTweenerY(n, attachedPlr));
			twnY.onFinish = (n) -> lookAtTweenerY(n, attachedPlr);
			twnY.start();
		});
		final ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
		executorService.scheduleWithFixedDelay(TweenManager::update, 5000L, 12L, TimeUnit.MILLISECONDS);
    }
	public void lookAtTweenerX(float angle, LivingEntity entity) {
		entity.setXRot(Mth.wrapDegrees(angle));
		entity.xRotO = entity.getXRot();
	}
	public void lookAtTweenerY(float angle, LivingEntity entity) {
		entity.setYRot(Mth.wrapDegrees(angle));
		entity.setYHeadRot(entity.getYRot());
		entity.yRotO = entity.getYRot();
		entity.yHeadRotO = entity.yHeadRot;
		entity.yBodyRot = entity.yHeadRot;
		entity.yBodyRotO = entity.yBodyRot;
	}
}