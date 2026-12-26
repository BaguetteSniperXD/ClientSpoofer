package de.BaguetteSniperXD.clientspoofer;

import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientLoginConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientLoginNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.FriendlyByteBufs;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ClientSpoofer implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("clientspoofer");
    public static final Identifier SERVER_DISABLE_CHANNEL =
            Identifier.fromNamespaceAndPath("clientspoofer", "server_disable");
    public static Path CONFIG_FILE;

    private static volatile boolean serverDisabled = false;

    public static boolean isServerDisabled() {
        return serverDisabled;
    }

    public static void setServerDisabled(boolean disabled) {
        serverDisabled = disabled;
    }

    @Override
    public void onInitializeClient() {
        CONFIG_FILE = Minecraft.getInstance().gameDirectory.toPath().resolve("config/clientspoofer.json");
        ClientSpooferOptions.load(CONFIG_FILE);

        ClientLoginConnectionEvents.INIT.register((handler, client) -> serverDisabled = false);
        ClientLoginConnectionEvents.DISCONNECT.register((handler, client) -> serverDisabled = false);
        ClientConfigurationConnectionEvents.DISCONNECT.register((handler, client) -> serverDisabled = false);
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> serverDisabled = false);

        ClientLoginNetworking.registerGlobalReceiver(
                SERVER_DISABLE_CHANNEL,
                (client, handler, buf, listenerAdder) -> {
                    serverDisabled = true;
                    return CompletableFuture.completedFuture(FriendlyByteBufs.empty());
                });
    }
}
