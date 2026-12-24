package com.amjad.demonslayer;

import com.amjad.demonslayer.config.ModConfig;
import com.amjad.demonslayer.network.ModNetworking;
import com.amjad.demonslayer.sword.SwordRegistry;
import com.amjad.demonslayer.transformation.TransformationManager;
import com.amjad.demonslayer.world.ModEntities;
import com.amjad.demonslayer.world.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.network.ServerPlayerEntity;

public class AmjadDemonSlayerMod implements ModInitializer {
    public static final String MOD_ID = "amjad_ds";

    @Override
    public void onInitialize() {
        ModConfig.get().load();
        ModItems.registerAll();
        SwordRegistry.registerAll();
        ModEntities.registerAll();
        ModNetworking.registerServerReceivers();

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                TransformationManager.tickServerPlayer(player);
            }
        });
    }
}
