package com.amjad.demonslayer.character;

import com.amjad.demonslayer.ability.AbilityDefinition;
import net.minecraft.util.Identifier;

import java.util.Collections;
import java.util.List;

public class CharacterDefinition {
    public final String id;
    public final String name;
    public final CharacterFaction faction;
    public final String breathingStyle;
    public final String swordId;
    public final String swordName;
    public final WeaponArchetype archetype;
    public final int primaryColor;
    public final int secondaryColor;
    public final int accentColor;
    public final int coatColor;
    public final float baseDamage;
    public final float speedBonus;
    public final int maxEnergy;
    public final Identifier portraitTexture;
    public final List<AbilityDefinition> abilities;
    public final String transformationNote;

    public CharacterDefinition(
            String id,
            String name,
            CharacterFaction faction,
            String breathingStyle,
            String swordId,
            String swordName,
            WeaponArchetype archetype,
            int primaryColor,
            int secondaryColor,
            int accentColor,
            int coatColor,
            float baseDamage,
            float speedBonus,
            int maxEnergy,
            List<AbilityDefinition> abilities,
            String transformationNote
    ) {
        this.id = id;
        this.name = name;
        this.faction = faction;
        this.breathingStyle = breathingStyle;
        this.swordId = swordId;
        this.swordName = swordName;
        this.archetype = archetype;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.accentColor = accentColor;
        this.coatColor = coatColor;
        this.baseDamage = baseDamage;
        this.speedBonus = speedBonus;
        this.maxEnergy = maxEnergy;
        this.portraitTexture = new Identifier("amjad_ds", "textures/hud/portrait_" + id + ".png");
        this.abilities = Collections.unmodifiableList(abilities);
        this.transformationNote = transformationNote;
    }
}
