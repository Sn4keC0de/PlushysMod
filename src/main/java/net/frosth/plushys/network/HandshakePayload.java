package net.frosth.plushys.network;

import io.netty.buffer.ByteBuf;
import net.frosth.plushys.PlushysMod;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record HandshakePayload() implements CustomPacketPayload {

    public static final Type<HandshakePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(PlushysMod.MODID, "handshake"));

    public static final StreamCodec<ByteBuf, HandshakePayload> STREAM_CODEC = StreamCodec.unit(new HandshakePayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}