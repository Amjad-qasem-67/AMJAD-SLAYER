package com.amjad.demonslayer.ability;

public class AbilityDefinition {
    public final String name;
    public final AbilityEffectType effectType;
    public final float cooldownSeconds;
    public final int energyCost;
    public final float damage;
    public final String description;

    public AbilityDefinition(String name, AbilityEffectType effectType, float cooldownSeconds, int energyCost, float damage, String description) {
        this.name = name;
        this.effectType = effectType;
        this.cooldownSeconds = cooldownSeconds;
        this.energyCost = energyCost;
        this.damage = damage;
        this.description = description;
    }
}
