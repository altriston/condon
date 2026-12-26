package com.darina.condommod;

import java.util.HashMap;
import java.util.Map;

/** Клиентский список: на ком сейчас надет презерватив (id сущности -> оставшиеся тики). */
public final class CondomTimers {
    private static final Map<Integer, Integer> ACTIVE = new HashMap<>();

    public static void start(int entityId, int ticks) {
        ACTIVE.put(entityId, ticks);
    }

    public static boolean isActive(int entityId) {
        return ACTIVE.containsKey(entityId);
    }

    public static void tick() {
        ACTIVE.replaceAll((id, left) -> left - 1);
        ACTIVE.values().removeIf(left -> left <= 0);
    }

    public static void clear() {
        ACTIVE.clear();
    }
}
