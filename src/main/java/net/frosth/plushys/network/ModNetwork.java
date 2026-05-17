package net.frosth.plushys.network;

import net.frosth.plushys.PlushysMod;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class ModNetwork {

    public static void register(final RegisterPayloadHandlersEvent event) {
        final var registrar = event.registrar(PlushysMod.MODID);
        registrar.playToServer(
                HandshakePayload.TYPE,
                HandshakePayload.STREAM_CODEC,
                (payload, context) -> {}
        );
    }

    private static void handleHandshake(final HandshakePayload payload, final IPayloadContext context) {
        if (context.player() instanceof ServerPlayer serverPlayer) {

        }
    }

    public static void sendHandshake() {
        try {
            PacketDistributor.sendToServer(new HandshakePayload());
        } catch (Exception e) {
            System.out.println("[PlushysMod] No se pudo enviar handshake de red.");
        }
    }
}
