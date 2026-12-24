package com.amjad.demonslayer.config;

public enum GraphicsPreset {
    LOW(0.35f, false),
    MEDIUM(0.65f, true),
    HIGH(1.0f, true),
    ULTRA(1.4f, true);

    public final float particleMultiplier;
    public final boolean enableAuraEffects;

    GraphicsPreset(float particleMultiplier, boolean enableAuraEffects) {
        this.particleMultiplier = particleMultiplier;
        this.enableAuraEffects = enableAuraEffects;
    }

    public GraphicsPreset next() {
        GraphicsPreset[] vals = values();
        return vals[(this.ordinal() + 1) % vals.length];
    }
}
