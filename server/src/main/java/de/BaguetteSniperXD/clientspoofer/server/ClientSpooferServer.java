package de.BaguetteSniperXD.clientspoofer.server;

import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.fabric.api.networking.v1.FriendlyByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerLoginConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerLoginNetworking;
import net.minecraft.resources.Identifier;

public class ClientSpooferServer implements DedicatedServerModInitializer {
    public static final Identifier SERVER_DISABLE_CHANNEL =
            Identifier.fromNamespaceAndPath("clientspoofer", "server_disable");

    @Override
    public void onInitializeServer() {
        ServerLoginNetworking.registerGlobalReceiver(
                SERVER_DISABLE_CHANNEL,
                (server, handler, understood, buf, synchronizer, responseSender) -> {
                });

        ServerLoginConnectionEvents.QUERY_START.register((handler, server, sender, synchronizer) ->
                sender.sendPacket(SERVER_DISABLE_CHANNEL, FriendlyByteBufs.empty()));
    }
}
