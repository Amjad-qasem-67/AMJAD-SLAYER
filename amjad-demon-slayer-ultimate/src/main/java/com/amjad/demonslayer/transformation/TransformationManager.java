package com.amjad.demonslayer.transformation;

import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.network.ModNetworking;
import com.amjad.demonslayer.sword.NichirinSwordItem;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TransformationManager {
    private static final Map<UUID, PlayerCharacterState> STATES = new ConcurrentHashMap<>();
    private static final Map<UUID, String> CLIENT_REMOTE_CHAR = new ConcurrentHashMap<>();

    public static PlayerCharacterState getState(ServerPlayerEntity player) {
        return STATES.computeIfAbsent(player.getUuid(), id -> new PlayerCharacterState());
    }

    public static void setClientSyncedCharacter(UUID uuid, String characterId, boolean transformed) {
        if (characterId == null || characterId.isEmpty()) {
            CLIENT_REMOTE_CHAR.remove(uuid);
        } else {
            CLIENT_REMOTE_CHAR.put(uuid, characterId + "|" + (transformed ? "1" : "0"));
        }
    }

    public static String getClientCharacterId(UUID uuid) {
        String val = CLIENT_REMOTE_CHAR.get(uuid);
        if (val == null) return null;
        return val.split("\|")[0];
    }

    public static boolean isClientTransformed(UUID uuid) {
        String val = CLIENT_REMOTE_CHAR.get(uuid);
        return val != null && val.endsWith("|1");
    }

    public static void tickServerPlayer(ServerPlayerEntity player) {
        PlayerCharacterState state = getState(player);
        CharacterDefinition held = NichirinSwordItem.getCharacterFromStack(player.getMainHandStack());
        String newId = held != null ? held.id : null;
        String oldId = state.getActiveCharacterId();

        boolean changed = (newId == null && oldId != null) || (newId != null && !newId.equals(oldId));
        if (changed) {
            state.setActiveCharacter(newId);
            ModNetworking.syncPlayerState(player);
        }

        state.cooldowns.tick();
        if (state.getActiveCharacter() != null) {
            // Smooth energy regeneration
            if (player.age % 4 == 0 && state.energy < state.maxEnergy) {
                state.energy = Math.min(state.maxEnergy, state.energy + (state.transformed ? 2 : 1));
            }
            if (player.age % 10 == 0) {
                ModNetworking.syncPlayerState(player);
            }
            if (state.transformed) {
                state.transformTicks++;
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 40, 0, true, false));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 40, 0, true, false));
            }
        }
    }

    public static void toggleTransformation(ServerPlayerEntity player) {
        PlayerCharacterState state = getState(player);
        CharacterDefinition ch = state.getActiveCharacter();
        if (ch == null) return;

        state.transformed = !state.transformed;
        state.transformTicks = 0;
        ServerWorld world = player.getServerWorld();
        if (state.transformed) {
            world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BLOCK_BEACON_ACTIVATE, SoundCategory.PLAYERS, 0.9f, 1.2f);
            world.spawnParticles(ParticleTypes.EXPLOSION, player.getX(), player.getY() + 1.0, player.getZ(), 1, 0, 0, 0, 0);
            world.spawnParticles(ParticleTypes.FLAME, player.getX(), player.getY() + 1.0, player.getZ(), 22, 0.7, 0.9, 0.7, 0.08);
        }
        ModNetworking.syncPlayerState(player);
    }
}
