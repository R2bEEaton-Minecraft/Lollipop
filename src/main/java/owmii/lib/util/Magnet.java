package owmii.lib.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

public final class Magnet {
    public static final String PREVENT_REMOTE_MOVEMENT = "PreventRemoteMovement";
    public static final String ALLOW_MACHINE_REMOTE_MOVEMENT = "AllowMachineRemoteMovement";

    private Magnet() {
    }

    public static boolean canCollect(Entity entity, boolean automated) {
        if (!entity.isAlive()) {
            return false;
        }
        CompoundTag persistentData = entity.getPersistentData();
        if (persistentData.contains(PREVENT_REMOTE_MOVEMENT) && !(automated && persistentData.contains(ALLOW_MACHINE_REMOTE_MOVEMENT))) {
            return false;
        }
        return true;
    }

    public static boolean canCollectManual(Entity entity) {
        return canCollect(entity, false);
    }

    public static boolean canCollectAutomated(Entity entity) {
        return canCollect(entity, true);
    }
}
