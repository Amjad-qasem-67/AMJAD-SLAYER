package com.amjad.demonslayer.combat;

public class ComboTracker {
    private int count = 0;
    private long lastHitTick = 0;

    public int registerHit(long currentTick) {
        if (currentTick - lastHitTick > 45) {
            count = 1;
        } else {
            count = Math.min(3, count + 1);
        }
        lastHitTick = currentTick;
        return count;
    }

    public int getCount() {
        return count;
    }
}
