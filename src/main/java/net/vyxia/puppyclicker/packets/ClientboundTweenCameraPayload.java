package net.vyxia.puppyclicker.packets;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import net.vyxia.puppyclicker.PuppyclickerMod;

public record ClientboundTweenCameraPayload(Vec3 pos) implements CustomPacketPayload {
    public static final Identifier TWEEN_CAMERA_PAYLOAD_ID = Identifier.fromNamespaceAndPath(PuppyclickerMod.MODID, "tween_camera");
    public static final CustomPacketPayload.Type<ClientboundTweenCameraPayload> TYPE = new CustomPacketPayload.Type<>(TWEEN_CAMERA_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, ClientboundTweenCameraPayload> CODEC = StreamCodec.composite(Vec3.STREAM_CODEC, ClientboundTweenCameraPayload::pos, ClientboundTweenCameraPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
