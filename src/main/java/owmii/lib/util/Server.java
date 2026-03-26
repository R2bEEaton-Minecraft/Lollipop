package owmii.lib.util;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.server.ServerLifecycleHooks;

public final class Server {
    private Server() {
    }

    public static boolean hasPlayers() {
        return !get().getPlayerList().getPlayers().isEmpty();
    }

    public static boolean isSinglePlayer() {
        return !isMultiPlayer();
    }

    public static boolean isMultiPlayer() {
        return get().isDedicatedServer();
    }

    public static MinecraftServer get() {
        return ServerLifecycleHooks.getCurrentServer();
    }
}
