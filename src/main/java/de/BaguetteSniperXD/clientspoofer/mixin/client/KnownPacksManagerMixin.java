package de.BaguetteSniperXD.clientspoofer.mixin.client;

import de.BaguetteSniperXD.clientspoofer.ClientSpooferOptions;
import de.BaguetteSniperXD.clientspoofer.SpoofMode;
import java.util.Map;
import net.minecraft.client.multiplayer.KnownPacksManager;
import net.minecraft.server.packs.repository.KnownPack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(KnownPacksManager.class)
public class KnownPacksManagerMixin {
    @Redirect(
            method = "trySelectingPacks",
            at = @At(value = "INVOKE", target = "Ljava/util/Map;get(Ljava/lang/Object;)Ljava/lang/Object;"))
    private <V> V redirectSelectPacks(Map<KnownPack, V> instance, Object object) {
        KnownPack pack = (KnownPack) object;
        SpoofMode spoofMode = ClientSpooferOptions.effectiveSpoofMode();
        if (!pack.namespace().equalsIgnoreCase("fabric") ||
                spoofMode == SpoofMode.OFF) {
            return instance.get(pack);
        }
        if (spoofMode == SpoofMode.MODDED ||
                spoofMode == SpoofMode.CUSTOM) {
            for (String mod : ClientSpooferOptions.ALLOWED_MODS) {
                if (pack.id().toLowerCase().startsWith(mod.toLowerCase())) {
                    return instance.get(pack);
                }
            }
        }
        return null; // Spoof mode is vanilla or mod is not allowed in modded or custom mode
    }
}
