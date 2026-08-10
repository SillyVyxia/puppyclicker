package net.vyxia.puppyclicker.items;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.PacketEncoder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;
import net.vyxia.puppyclicker.PuppyclickerMod;
import net.vyxia.puppyclicker.PuppyclickerModClient;
import net.vyxia.puppyclicker.data.PuppyclickerDataComponents;
import net.vyxia.puppyclicker.packets.ClientboundTweenCameraPayload;
import net.vyxia.puppyclicker.tweens.Ease;
import net.vyxia.puppyclicker.tweens.Tween;
import net.vyxia.puppyclicker.tweens.TweenManager;

import java.util.UUID;

public class ClickerItem extends Item {
	public ClickerItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(1).enchantable(1));
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.BLOCK;
	}

	@Override
	public int getUseDuration(ItemStack itemstack, LivingEntity livingEntity) {
		if (livingEntity instanceof Player _player)
			return _player.isCrouching() ? 10 : -1;
		return -1;
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		super.use(world, entity, hand);
		boolean crouch = entity.isCrouching();
		entity.startUsingItem(hand);
		ItemStack itemStack = entity.getItemInHand(hand);
		int curSetting = 0;
		if (itemStack.get(PuppyclickerDataComponents.CURRENT_CLICKER_SETTING) != null)
			curSetting = itemStack.get(PuppyclickerDataComponents.CURRENT_CLICKER_SETTING);
		if (crouch) {
			if (itemStack.get(PuppyclickerDataComponents.ATTACHED_PLAYER) == null) {
				itemStack.set(PuppyclickerDataComponents.ATTACHED_PLAYER, entity.getStringUUID());
				//itemStack.set(DataComponents.ITEM_NAME, entity.getPlainTextName());
				entity.sendOverlayMessage(Component.translatable("item.puppyclicker.clicker.playerattached"));
            } else {
				itemStack.set(PuppyclickerDataComponents.CURRENT_CLICKER_SETTING, (curSetting + 1) % 3);
				entity.sendOverlayMessage(Component.translatable("setting.puppyclicker." + (curSetting + 1) % 3));
            }
			entity.level().playLocalSound(entity, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("minecraft:ui.button.click")), SoundSource.MASTER, 0.4F, 1);
            return InteractionResult.SUCCESS;
        } else {
			if (curSetting == PuppyclickerModClient.CLICKER_SETTINGS.SOUND.getValue() || curSetting == PuppyclickerModClient.CLICKER_SETTINGS.BOTH.getValue()) {
				double encLevel = itemStack.getEnchantments().getLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("puppyclicker:loudness"))));
				double rand = Mth.nextDouble(RandomSource.create(), 0.9, 1);
				world.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("puppyclicker:clicker_press")), SoundSource.MASTER, 1, (float) rand);
				for (int i = 0; i < (int) encLevel; i++) {
					world.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("puppyclicker:clicker_press")), SoundSource.MASTER, 0.5F, (float) rand);
				}
			}
			if (curSetting == PuppyclickerModClient.CLICKER_SETTINGS.LOOK_AT.getValue() || curSetting == PuppyclickerModClient.CLICKER_SETTINGS.BOTH.getValue()) {
				Player attachedPlr = world.getPlayerByUUID(UUID.fromString(itemStack.get(PuppyclickerDataComponents.ATTACHED_PLAYER)));
				if (attachedPlr == null) {
					entity.sendOverlayMessage(Component.translatable("item.puppyclicker.clicker.playeroffline"));
					return InteractionResult.FAIL;
				}
				if (attachedPlr == entity) {
					entity.sendOverlayMessage(Component.translatable("item.puppyclicker.clicker.playeryourself"));
					return InteractionResult.FAIL;
				}
				if (!world.isClientSide()) {
					float x = PuppyclickerMod.getLookAtX(attachedPlr, EntityAnchorArgument.Anchor.EYES, new Vec3(entity.getX(), entity.getEyeY(), entity.getZ()));
					float y = PuppyclickerMod.getLookAtY(attachedPlr, EntityAnchorArgument.Anchor.EYES, new Vec3(entity.getX(), entity.getEyeY(), entity.getZ()));
					Tween twnX = TweenManager.create(attachedPlr.getXRot(), x, 0.25f, Ease.BACK_OUT, (n) -> lookAtTweenerX(n, attachedPlr));
					twnX.onFinish = (n) -> lookAtTweenerX(n, attachedPlr);
					twnX.start();
					Tween twnY = TweenManager.create(attachedPlr.getYRot(), y, 0.25f, Ease.BACK_OUT, (n) -> lookAtTweenerY(n, attachedPlr));
					twnY.onFinish = (n) -> lookAtTweenerY(n, attachedPlr);
					twnY.start();
					ClientboundTweenCameraPayload payload = new ClientboundTweenCameraPayload(new Vec3(entity.getX(), entity.getEyeY(), entity.getZ()));
					ServerPlayNetworking.send((ServerPlayer) attachedPlr, payload);
				}
				entity.getCooldowns().addCooldown(itemStack, 40);
			}
			return InteractionResult.SUCCESS_SERVER;
		}
    }

	@Override
	public boolean releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
		int curSetting = 0;
		if (itemstack.get(PuppyclickerDataComponents.CURRENT_CLICKER_SETTING) != null)
			curSetting = itemstack.get(PuppyclickerDataComponents.CURRENT_CLICKER_SETTING);
		if (curSetting == PuppyclickerModClient.CLICKER_SETTINGS.LOOK_AT.getValue() || curSetting > 2)
			return super.releaseUsing(itemstack, world, entity, time);
		double encLevel = itemstack.getEnchantments().getLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("puppyclicker:loudness"))));
		double rand = Mth.nextDouble(RandomSource.create(), 0.9, 1);
		if (entity instanceof Player _player) {
			if (_player.isCrouching()) {
				return super.releaseUsing(itemstack, world, entity, time);
			}
			_player.getCooldowns().addCooldown(itemstack, 5);
		}
		world.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("puppyclicker:clicker_release")), SoundSource.MASTER, 1, (float) rand);
		for (int i = 0; i < (int) encLevel; i++) {
			world.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("puppyclicker:clicker_release")), SoundSource.MASTER, 0.5F, (float) rand);
		}
		return super.releaseUsing(itemstack, world, entity, time);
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