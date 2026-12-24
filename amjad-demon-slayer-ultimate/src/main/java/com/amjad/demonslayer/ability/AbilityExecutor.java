package com.amjad.demonslayer.ability;

import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.network.ModNetworking;
import com.amjad.demonslayer.progression.ProgressionManager;
import com.amjad.demonslayer.transformation.PlayerCharacterState;
import com.amjad.demonslayer.transformation.TransformationManager;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.List;

public class AbilityExecutor {
    public static boolean execute(ServerPlayerEntity player, AbilitySlot slot) {
        PlayerCharacterState state = TransformationManager.getState(player);
        CharacterDefinition ch = state.getActiveCharacter();
        if (ch == null || slot.index >= ch.abilities.size()) {
            return false;
        }
        AbilityDefinition ability = ch.abilities.get(slot.index);
        if (!state.cooldowns.isReady(slot)) {
            return false;
        }
        if (state.energy < ability.energyCost) {
            return false;
        }

        state.energy -= ability.energyCost;
        state.cooldowns.start(slot, ability.cooldownSeconds);
        float dmgBonus = state.transformed ? 1.35f : 1.0f;
        int level = ProgressionManager.getData(player).getCharacterLevel(ch.id);
        float levelScale = 1.0f + (level - 1) * 0.05f;
        float finalDmg = ability.damage * dmgBonus * levelScale;

        ServerWorld world = player.getServerWorld();
        Vec3d look = player.getRotationVec(1.0f).normalize();
        Vec3d origin = player.getPos().add(0, 1.1, 0);

        switch (ability.effectType) {
            case SLASH_WAVE:
                dealConeDamage(player, world, origin, look, 7.5, finalDmg, 0.9);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, SoundCategory.PLAYERS, 1.1f, 0.8f);
                world.spawnParticles(ParticleTypes.SWEEP_ATTACK, origin.x + look.x * 2.5, origin.y, origin.z + look.z * 2.5, 4, 0.8, 0.2, 0.8, 0.0);
                break;
            case MULTI_SLASH:
                dealConeDamage(player, world, origin, look, 6.0, finalDmg * 0.65f, 0.45);
                dealConeDamage(player, world, origin, look, 6.5, finalDmg * 0.65f, 0.55);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_STRONG, SoundCategory.PLAYERS, 1.0f, 1.35f);
                world.spawnParticles(ParticleTypes.CRIT, origin.x + look.x * 2.0, origin.y, origin.z + look.z * 2.0, 18, 1.2, 0.6, 1.2, 0.12);
                break;
            case DASH_STRIKE:
                player.setVelocity(look.x * 1.65, Math.max(0.22, look.y * 0.45 + 0.18), look.z * 1.65);
                player.velocityModified = true;
                dealRadiusDamage(player, world, origin.add(look.multiply(2.8)), 4.2, finalDmg, 0.8);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_ENDER_DRAGON_FLAP, SoundCategory.PLAYERS, 0.7f, 1.6f);
                break;
            case LIGHTNING_DASH:
                player.setVelocity(look.x * 2.4, 0.18, look.z * 2.4);
                player.velocityModified = true;
                dealConeDamage(player, world, origin, look, 10.0, finalDmg, 1.1);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.PLAYERS, 0.8f, 1.4f);
                world.spawnParticles(ParticleTypes.ELECTRIC_SPARK, origin.x + look.x * 3.0, origin.y, origin.z + look.z * 3.0, 26, 1.5, 0.6, 1.5, 0.15);
                break;
            case LIGHTNING_STRIKE:
                LivingEntity target = findNearestEnemy(player, world, 14.0);
                Vec3d strikePos = target != null ? target.getPos() : origin.add(look.multiply(6.0));
                LightningEntity bolt = EntityType.LIGHTNING_BOLT.create(world);
                if (bolt != null) {
                    bolt.refreshPositionAfterTeleport(strikePos.x, strikePos.y, strikePos.z);
                    bolt.setCosmetic(true);
                    world.spawnEntity(bolt);
                }
                dealRadiusDamage(player, world, strikePos, 4.5, finalDmg, 0.7);
                break;
            case FLAME_ARC:
                dealConeDamage(player, world, origin, look, 8.0, finalDmg, 0.9, entity -> entity.setOnFireFor(5));
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_FIRECHARGE_USE, SoundCategory.PLAYERS, 1.1f, 0.95f);
                world.spawnParticles(ParticleTypes.FLAME, origin.x + look.x * 2.5, origin.y, origin.z + look.z * 2.5, 28, 1.4, 0.5, 1.4, 0.08);
                break;
            case POISON_STRIKE:
                dealConeDamage(player, world, origin, look, 7.0, finalDmg, 0.6, entity -> {
                    entity.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 120, 1));
                    entity.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 80, 0));
                });
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_SPIDER_HURT, SoundCategory.PLAYERS, 1.0f, 1.5f);
                world.spawnParticles(ParticleTypes.DRAGON_BREATH, origin.x + look.x * 2.2, origin.y, origin.z + look.z * 2.2, 22, 1.0, 0.4, 1.0, 0.05);
                break;
            case ICE_WAVE:
                dealConeDamage(player, world, origin, look, 8.5, finalDmg, 0.65, entity -> {
                    entity.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 140, 2));
                    entity.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 100, 1));
                });
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BLOCK_GLASS_BREAK, SoundCategory.PLAYERS, 1.0f, 1.6f);
                world.spawnParticles(ParticleTypes.ITEM_SNOWBALL, origin.x + look.x * 2.5, origin.y, origin.z + look.z * 2.5, 24, 1.3, 0.5, 1.3, 0.08);
                break;
            case AOE_BURST:
                dealRadiusDamage(player, world, origin, 6.0, finalDmg, 1.35);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.85f, 1.25f);
                world.spawnParticles(ParticleTypes.CLOUD, origin.x, origin.y, origin.z, 28, 2.2, 0.5, 2.2, 0.12);
                break;
            case HEAL_BUFF:
                player.heal(6.0f);
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 140, state.transformed ? 2 : 1));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 140, 1));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 140, 0));
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BLOCK_BEACON_POWER_SELECT, SoundCategory.PLAYERS, 0.9f, 1.2f);
                world.spawnParticles(ParticleTypes.HAPPY_VILLAGER, origin.x, origin.y, origin.z, 18, 1.0, 1.0, 1.0, 0.05);
                break;
            case ULTIMATE_STORM:
                dealRadiusDamage(player, world, origin, 9.5, finalDmg, 1.65);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.PLAYERS, 0.65f, 1.35f);
                world.spawnParticles(ParticleTypes.EXPLOSION_EMITTER, origin.x, origin.y + 0.5, origin.z, 2, 1.5, 0.5, 1.5, 0.0);
                world.spawnParticles(ParticleTypes.SWEEP_ATTACK, origin.x, origin.y + 0.5, origin.z, 14, 3.5, 1.0, 3.5, 0.0);
                break;
        }

        ProgressionManager.awardXp(player, ch.id, slot == AbilitySlot.ULTIMATE ? 24 : 8);
        ModNetworking.broadcastVfx(world, origin, ch.primaryColor, slot == AbilitySlot.ULTIMATE ? 2 : 1);
        ModNetworking.syncPlayerState(player);
        return true;
    }

    private interface EntityHitHook {
        void onHit(LivingEntity target);
    }

    private static void dealConeDamage(ServerPlayerEntity player, ServerWorld world, Vec3d origin, Vec3d look, double range, float dmg, double knockback) {
        dealConeDamage(player, world, origin, look, range, dmg, knockback, null);
    }

    private static void dealConeDamage(ServerPlayerEntity player, ServerWorld world, Vec3d origin, Vec3d look, double range, float dmg, double knockback, EntityHitHook hook) {
        Box box = player.getBoundingBox().expand(range);
        List<LivingEntity> entities = world.getEntitiesByClass(LivingEntity.class, box, e -> e != player && e.isAlive());
        for (LivingEntity e : entities) {
            Vec3d toTarget = e.getPos().add(0, e.getHeight() * 0.5, 0).subtract(origin);
            double dist = toTarget.length();
            if (dist <= range && dist > 0.01) {
                double dot = toTarget.normalize().dotProduct(look);
                if (dot > 0.25) {
                    e.damage(DamageSource.player(player), dmg);
                    e.takeKnockback((float) knockback, -look.x, -look.z);
                    if (hook != null) hook.onHit(e);
                }
            }
        }
    }

    private static void dealRadiusDamage(ServerPlayerEntity player, ServerWorld world, Vec3d center, double radius, float dmg, double knockback) {
        Box box = new Box(center.x - radius, center.y - 3, center.z - radius, center.x + radius, center.y + 3.5, center.z + radius);
        List<LivingEntity> entities = world.getEntitiesByClass(LivingEntity.class, box, e -> e != player && e.isAlive());
        for (LivingEntity e : entities) {
            if (e.getPos().distanceTo(center) <= radius) {
                Vec3d dir = e.getPos().subtract(center).normalize();
                e.damage(DamageSource.player(player), dmg);
                e.takeKnockback((float) knockback, -dir.x, -dir.z);
            }
        }
    }

    private static LivingEntity findNearestEnemy(ServerPlayerEntity player, ServerWorld world, double range) {
        Box box = player.getBoundingBox().expand(range);
        List<LivingEntity> entities = world.getEntitiesByClass(LivingEntity.class, box, e -> e != player && e.isAlive());
        LivingEntity best = null;
        double bestDist = Double.MAX_VALUE;
        for (LivingEntity e : entities) {
            double d = e.squaredDistanceTo(player);
            if (d < bestDist) {
                bestDist = d;
                best = e;
            }
        }
        return best;
    }
}
