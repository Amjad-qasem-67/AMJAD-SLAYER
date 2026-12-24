package com.amjad.demonslayer.network;

import com.amjad.demonslayer.ability.AbilityExecutor;
import com.amjad.demonslayer.ability.AbilitySlot;
import com.amjad.demonslayer.combat.CombatManager;
import com.amjad.demonslayer.transformation.PlayerCharacterState;
import com.amjad.demonslayer.transformation.TransformationManager;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.UUID;

public class ModNetworking {
    public static final Identifier C2S_USE_ABILITY = new Identifier("amjad_ds", "use_ability");
    public static final Identifier C2S_TOGGLE_TRANSFORM = new Identifier("amjad_ds", "toggle_transform");
    public static final Identifier C2S_DASH = new Identifier("amjad_ds", "dash");

    public static final Identifier S2C_SYNC_STATE = new Identifier("amjad_ds", "sync_state");
    public static final Identifier S2C_VFX_BURST = new Identifier("amjad_ds", "vfx_burst");

    public static void registerServerReceivers() {
        ServerPlayNetworking.registerGlobalReceiver(C2S_USE_ABILITY, (server, player, handler, buf, sender) -> {
            int slotIndex = buf.readInt();
            server.execute(() -> AbilityExecutor.execute(player, AbilitySlot.byIndex(slotIndex)));
        });
        ServerPlayNetworking.registerGlobalReceiver(C2S_TOGGLE_TRANSFORM, (server, player, handler, buf, sender) -> {
            server.execute(() -> TransformationManager.toggleTransformation(player));
        });
        ServerPlayNetworking.registerGlobalReceiver(C2S_DASH, (server, player, handler, buf, sender) -> {
            server.execute(() -> CombatManager.performDash(player));
        });
    }

    public static void registerClientReceivers() {
        ClientPlayNetworking.registerGlobalReceiver(S2C_SYNC_STATE, (client, handler, buf, sender) -> {
            UUID uuid = buf.readUuid();
            String charId = buf.readString(64);
            boolean transformed = buf.readBoolean();
            int energy = buf.readInt();
            int maxEnergy = buf.readInt();
            int cd0 = buf.readInt();
            int cd1 = buf.readInt();
            int cd2 = buf.readInt();
            int cd3 = buf.readInt();
            client.execute(() -> {
                TransformationManager.setClientSyncedCharacter(uuid, charId, transformed);
                if (client.player != null && client.player.getUuid().equals(uuid)) {
                    ClientHudState.update(charId, transformed, energy, maxEnergy, cd0, cd1, cd2, cd3);
                }
            });
        });

        ClientPlayNetworking.registerGlobalReceiver(S2C_VFX_BURST, (client, handler, buf, sender) -> {
            double x = buf.readDouble();
            double y = buf.readDouble();
            double z = buf.readDouble();
            int color = buf.readInt();
            int power = buf.readInt();
            client.execute(() -> ClientHudState.triggerVfxFlash(color, power, x, y, z));
        });
    }

    public static void syncPlayerState(ServerPlayerEntity player) {
        PlayerCharacterState state = TransformationManager.getState(player);
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeUuid(player.getUuid());
        buf.writeString(state.getActiveCharacterId() == null ? "" : state.getActiveCharacterId(), 64);
        buf.writeBoolean(state.transformed);
        buf.writeInt(state.energy);
        buf.writeInt(state.maxEnergy);
        buf.writeInt(state.cooldowns.getRemainingTicks(AbilitySlot.ABILITY_1));
        buf.writeInt(state.cooldowns.getRemainingTicks(AbilitySlot.ABILITY_2));
        buf.writeInt(state.cooldowns.getRemainingTicks(AbilitySlot.ABILITY_3));
        buf.writeInt(state.cooldowns.getRemainingTicks(AbilitySlot.ULTIMATE));

        ServerPlayNetworking.send(player, S2C_SYNC_STATE, new PacketByteBuf(buf.copy()));
        for (ServerPlayerEntity tracker : PlayerLookup.tracking(player)) {
            ServerPlayNetworking.send(tracker, S2C_SYNC_STATE, new PacketByteBuf(buf.copy()));
        }
    }

    public static void broadcastVfx(ServerWorld world, Vec3d pos, int color, int power) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeDouble(pos.x);
        buf.writeDouble(pos.y);
        buf.writeDouble(pos.z);
        buf.writeInt(color);
        buf.writeInt(power);
        for (ServerPlayerEntity p : PlayerLookup.world(world)) {
            if (p.squaredDistanceTo(pos) < 4096.0) {
                ServerPlayNetworking.send(p, S2C_VFX_BURST, new PacketByteBuf(buf.copy()));
            }
        }
    }

    public static void sendAbilityRequest(AbilitySlot slot) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeInt(slot.index);
        ClientPlayNetworking.send(C2S_USE_ABILITY, buf);
    }

    public static void sendTransformToggle() {
        ClientPlayNetworking.send(C2S_TOGGLE_TRANSFORM, new PacketByteBuf(Unpooled.buffer()));
    }

    public static void sendDashRequest() {
        ClientPlayNetworking.send(C2S_DASH, new PacketByteBuf(Unpooled.buffer()));
    }

    public static class ClientHudState {
        public static String characterId = "";
        public static boolean transformed = false;
        public static int energy = 100;
        public static int maxEnergy = 100;
        public static final int[] cooldownTicks = new int[4];
        public static int lastFlashColor = 0;
        public static int flashTimer = 0;

        public static void update(String id, boolean tf, int en, int maxEn, int c0, int c1, int c2, int c3) {
            characterId = id == null ? "" : id;
            transformed = tf;
            energy = en;
            maxEnergy = Math.max(1, maxEn);
            cooldownTicks[0] = c0;
            cooldownTicks[1] = c1;
            cooldownTicks[2] = c2;
            cooldownTicks[3] = c3;
        }

        public static void triggerVfxFlash(int color, int power, double x, double y, double z) {
            lastFlashColor = color;
            flashTimer = 8 * power;
        }
    }
}
