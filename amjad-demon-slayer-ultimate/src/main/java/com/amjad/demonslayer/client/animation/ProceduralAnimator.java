package com.amjad.demonslayer.client.animation;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

public class ProceduralAnimator {
    public static void applyCharacterPose(
            AbstractClientPlayerEntity player,
            PlayerEntityModel<AbstractClientPlayerEntity> model,
            String characterId,
            boolean transformed,
            float tickDelta
    ) {
        if (characterId == null || characterId.isEmpty()) return;
        float t = (player.age + tickDelta) * 0.12f;
        // Distinct breathing stance per character style
        switch (characterId) {
            case "zenitsu":
                // Low Iaijutsu quick-draw crouch
                model.torso.pitch = 0.28f;
                model.rightArm.pitch = -0.35f;
                model.rightArm.yaw = 0.45f;
                break;
            case "kokushibo":
            case "yoriichi":
                // Regal high-guard stance
                model.rightArm.pitch = -0.95f + (float) Math.sin(t) * 0.05f;
                model.leftArm.pitch = -0.65f;
                break;
            case "inosuke":
                // Dual-wield aggressive stance
                model.rightArm.pitch = -0.55f + (float) Math.sin(t * 1.4f) * 0.08f;
                model.leftArm.pitch = -0.55f - (float) Math.sin(t * 1.4f) * 0.08f;
                model.torso.pitch = 0.16f;
                break;
            case "shinobu":
            case "mitsuri":
                // Agile poise
                model.rightArm.roll = 0.22f;
                model.leftArm.roll = -0.22f;
                break;
            default:
                // Classic Nichirin guard
                model.rightArm.pitch = -0.42f + (float) Math.sin(t) * 0.04f;
                break;
        }
        if (transformed) {
            float pulse = (float) Math.sin(t * 2.2f) * 0.05f;
            model.head.pitch -= 0.05f + pulse;
            model.torso.yaw += pulse * 0.4f;
        }
    }
}
