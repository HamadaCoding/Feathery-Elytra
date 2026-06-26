package com.example;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class AeroShockManager {
    private static final int ANIMATION_TICKS = 30;
    private static final HashMap<Integer, Integer> animations = new HashMap<>();

    public static void start(int entityId) {
        animations.put(entityId, 0);
    }

    public static void tick() {
        Iterator<Map.Entry<Integer, Integer>> iterator = animations.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, Integer> entry = iterator.next();
            int ticks = entry.getValue() + 1;
            if (ticks > ANIMATION_TICKS) {
                iterator.remove();
            } else {
                entry.setValue(ticks);
            }
        }
    }

    public static boolean isAnimating(int entityId) {
        return animations.containsKey(entityId);
    }

    public static boolean shouldHideHandItems(int entityId) {
        return getTicks(entityId) <= 18;
    }

    public static int getTicks(int entityId) {
        return animations.getOrDefault(entityId, ANIMATION_TICKS + 1);
    }
}
