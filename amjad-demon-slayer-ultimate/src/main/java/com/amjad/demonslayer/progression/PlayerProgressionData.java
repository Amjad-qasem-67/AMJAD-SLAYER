package com.amjad.demonslayer.progression;

import net.minecraft.nbt.CompoundTag;

import java.util.HashMap;
import java.util.Map;

public class PlayerProgressionData {
    private final Map<String, Integer> characterXp = new HashMap<>();

    public int getXp(String characterId) {
        return characterXp.getOrDefault(characterId, 0);
    }

    public int getCharacterLevel(String characterId) {
        return 1 + (getXp(characterId) / 100);
    }

    public void addXp(String characterId, int amount) {
        if (characterId == null || amount <= 0) return;
        characterXp.put(characterId, getXp(characterId) + amount);
    }

    public CompoundTag toTag() {
        CompoundTag tag = new CompoundTag();
        for (Map.Entry<String, Integer> e : characterXp.entrySet()) {
            tag.putInt(e.getKey(), e.getValue());
        }
        return tag;
    }

    public void fromTag(CompoundTag tag) {
        characterXp.clear();
        if (tag == null) return;
        for (String key : tag.getKeys()) {
            characterXp.put(key, tag.getInt(key));
        }
    }
}
