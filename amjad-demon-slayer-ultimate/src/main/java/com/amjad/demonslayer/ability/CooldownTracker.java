package com.amjad.demonslayer.ability;

public class CooldownTracker {
    private final int[] remainingTicks = new int[4];

    public boolean isReady(AbilitySlot slot) {
        return remainingTicks[slot.index] <= 0;
    }

    public void start(AbilitySlot slot, float seconds) {
        remainingTicks[slot.index] = Math.max(1, Math.round(seconds * 20.0f));
    }

    public int getRemainingTicks(AbilitySlot slot) {
        return remainingTicks[slot.index];
    }

    public float getRemainingSeconds(AbilitySlot slot) {
        return remainingTicks[slot.index] / 20.0f;
    }

    public void tick() {
        for (int i = 0; i < remainingTicks.length; i++) {
            if (remainingTicks[i] > 0) {
                remainingTicks[i]--;
            }
        }
    }
}
