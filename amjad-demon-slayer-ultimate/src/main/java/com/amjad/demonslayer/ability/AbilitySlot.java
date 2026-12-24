package com.amjad.demonslayer.ability;

public enum AbilitySlot {
    ABILITY_1(0, "Z"),
    ABILITY_2(1, "X"),
    ABILITY_3(2, "C"),
    ULTIMATE(3, "V");

    public final int index;
    public final String keyLabel;

    AbilitySlot(int index, String keyLabel) {
        this.index = index;
        this.keyLabel = keyLabel;
    }

    public static AbilitySlot byIndex(int idx) {
        for (AbilitySlot s : values()) {
            if (s.index == idx) return s;
        }
        return ABILITY_1;
    }
}
