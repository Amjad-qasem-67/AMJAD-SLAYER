package com.amjad.demonslayer.world;

import com.amjad.demonslayer.progression.ProgressionManager;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.LiteralText;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class DemonTrainerEntity extends VillagerEntity {
    public DemonTrainerEntity(EntityType<? extends VillagerEntity> type, World world) {
        super(type, world);
        this.setPersistent();
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!world.isClient && player instanceof ServerPlayerEntity) {
            ServerPlayerEntity sp = (ServerPlayerEntity) player;
            ProgressionManager.awardXp(sp, "tanjiro", 30);
            sp.sendMessage(new LiteralText("§6[Hashira Trainer]§r Focus your breathing! +30 Mastery XP granted."), false);
        }
        return ActionResult.SUCCESS;
    }
}
