package com.amjad.demonslayer.progression;

import net.minecraft.server.network.ServerPlayerEntity;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ProgressionManager {
    private static final Map<UUID, PlayerProgressionData> DATA = new ConcurrentHashMap<>();

    public static PlayerProgressionData getData(ServerPlayerEntity player) {
        return DATA.computeIfAbsent(player.getUuid(), id -> new PlayerProgressionData());
    }

    public static void awardXp(ServerPlayerEntity player, String characterId, int amount) {
        getData(player).addXp(characterId, amount);
    }

    public static void remove(UUID id) {
        DATA.remove(id);
    }
}
