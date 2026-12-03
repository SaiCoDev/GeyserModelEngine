package re.imc.geysermodelengine.util;

import org.bukkit.entity.Player;
import org.geysermc.floodgate.api.FloodgateApi;
import re.imc.geysermodelengine.hooks.FloodgateAPIHook;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BedrockUtils {

    private static final FloodgateApi floodgateAPIHook = FloodgateAPIHook.getAPI();

    private static final Map<UUID, Boolean> floodgatePlayers = new ConcurrentHashMap<>();

    public static boolean isBedrockPlayer(Player player) {
        if (floodgateAPIHook != null) return floodgatePlayers.computeIfAbsent(player.getUniqueId(), floodgateAPIHook::isFloodgatePlayer);
        String clientBrand = player.getClientBrandName();
        if (clientBrand == null) return false;
        return clientBrand.contains("Geyser");
    }

    public static void forget(UUID uuid) {
        floodgatePlayers.remove(uuid);
    }
}
