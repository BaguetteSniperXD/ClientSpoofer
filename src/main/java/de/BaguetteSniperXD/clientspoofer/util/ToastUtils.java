package de.BaguetteSniperXD.clientspoofer.util;

import de.BaguetteSniperXD.clientspoofer.ClientSpoofer;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;

public class ToastUtils {
    private static final Set<String> serversAttemptedReadingMods = new HashSet<>();

    public static void showServerAttemptedReadingModsToast() {
        if (ClientSpoofer.isServerDisabled()) {
            return;
        }
        ServerData serverData = Minecraft.getInstance().getCurrentServer();
        if (serverData != null) {
            if (serversAttemptedReadingMods.contains(serverData.ip)) {
                return;
            } else {
                serversAttemptedReadingMods.add(serverData.ip);
            }
        }

        SystemToast.SystemToastId id = new SystemToast.SystemToastId(10000L);
        Component title = Component.literal("Client Spoofer");
        Component message = Component.translatable("clientspoofer.toast.server_attempted_reading_mods");

        try {
            Object toastManager = null;
            Minecraft mc = Minecraft.getInstance();

            // Check Minecraft.getToastManager() (26.1 / 26.2)
            try {
                Method mcGetToastManager = mc.getClass().getMethod("getToastManager");
                toastManager = mcGetToastManager.invoke(mc);
            } catch (NoSuchMethodException ignored) {
            }

            // Check Gui.toastManager() (26.3+)
            if (toastManager == null && mc.gui != null) {
                try {
                    Method guiToastManager = mc.gui.getClass().getMethod("toastManager");
                    toastManager = guiToastManager.invoke(mc.gui);
                } catch (NoSuchMethodException ignored) {
                }
            }

            if (toastManager == null) {
                return;
            }

            SystemToast toast = new SystemToast(id, title, message);

            // ToastManager.addToast accepts either Toast or SystemToast
            for (Method method : toastManager.getClass().getMethods()) {
                if (method.getName().equals("addToast") && method.getParameterCount() == 1) {
                    Class<?> paramType = method.getParameterTypes()[0];
                    if (paramType.isAssignableFrom(SystemToast.class)) {
                        method.invoke(toastManager, toast);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
