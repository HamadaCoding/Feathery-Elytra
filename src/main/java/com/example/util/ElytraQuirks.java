package com.example.util;

import java.util.HashMap;
import java.util.UUID;

public class ElytraQuirks {
    private static final HashMap<UUID, Boolean> pendingSonicBooms = new HashMap<>();

    public static void sonicSonicBoom(UUID playerUUID) {
        pendingSonicBooms.put(playerUUID, true);
    }

    public static boolean shouldTriggerAndReset(UUID playerUUID) {
        if (pendingSonicBooms.getOrDefault(playerUUID, false)) {
            pendingSonicBooms.put(playerUUID, false);
            return true;
        }
        return false;
    }
}
