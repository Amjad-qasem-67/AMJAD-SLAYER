package com.amjad.demonslayer.combat;

import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.progression.ProgressionManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CombatManager {
    private static final Map<UUID, ComboTracker> COMBOS = new ConcurrentHashMap<>();

    public static void onMeleeHit(ServerPlayerEntity attacker, LivingEntity target, CharacterDefinition character) {
        ComboTracker tracker = COMBOS.computeIfAbsent(attacker.getUuid(), id -> new ComboTracker());
        int step = tracker.registerHit(attacker.world.getTime());
        if (step == 3) {
            target.damage(DamageSource.player(attacker), character.baseDamage * 0.45f);
            ServerWorld sw = attacker.getServerWorld();
            sw.spawnParticles(ParticleTypes.CRIT, target.getX(), target.getY() + 1.0, target.getZ(), 10, 0.35, 0.35, 0.35, 0.1);
        }
        ProgressionManager.awardXp(attacker, character.id, 4);
    }

    public static void performDash(ServerPlayerEntity player) {
        Vec3d look = player.getRotationVec(1.0f).normalize();
        player.setVelocity(look.x * 1.45, 0.16, look.z * 1.45);
        player.velocityModified = true;
    }
}
