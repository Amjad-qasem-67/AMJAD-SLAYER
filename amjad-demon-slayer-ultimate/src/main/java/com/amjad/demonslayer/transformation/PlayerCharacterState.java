package com.amjad.demonslayer.transformation;

import com.amjad.demonslayer.ability.CooldownTracker;
import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.character.CharacterRegistry;

public class PlayerCharacterState {
    private String activeCharacterId = null;
    public boolean transformed = false;
    public int energy = 100;
    public int maxEnergy = 100;
    public int transformTicks = 0;
    public final CooldownTracker cooldowns = new CooldownTracker();

    public String getActiveCharacterId() {
        return activeCharacterId;
    }

    public CharacterDefinition getActiveCharacter() {
        return CharacterRegistry.getById(activeCharacterId);
    }

    public void setActiveCharacter(String id) {
        if (id == null) {
            this.activeCharacterId = null;
            this.transformed = false;
            this.maxEnergy = 100;
            return;
        }
        if (!id.equals(this.activeCharacterId)) {
            this.activeCharacterId = id;
            CharacterDefinition def = CharacterRegistry.getById(id);
            if (def != null) {
                this.maxEnergy = def.maxEnergy;
                this.energy = Math.min(this.maxEnergy, Math.max(this.energy, def.maxEnergy / 2));
            }
            this.transformed = false;
        }
    }
}
