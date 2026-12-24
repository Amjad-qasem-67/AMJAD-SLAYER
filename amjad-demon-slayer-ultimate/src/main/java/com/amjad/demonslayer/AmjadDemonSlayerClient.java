package com.amjad.demonslayer;

import com.amjad.demonslayer.ability.AbilitySlot;
import com.amjad.demonslayer.client.render.CharacterHudRenderer;
import com.amjad.demonslayer.client.screen.AmjadMainMenuScreen;
import com.amjad.demonslayer.client.screen.ModKeybindings;
import com.amjad.demonslayer.network.ModNetworking;
import com.amjad.demonslayer.world.ModEntities;
import net.fabricmc.fabric.api.client.rendereregistry.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.Identifier;
import com.amjad.demonslayer.world.DemonTrainerEntity;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class AmjadDemonSlayerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.DEMON_TRAINER, dispatcher -> new EntityRenderer<DemonTrainerEntity>(dispatcher) {
            @Override
            public void render(DemonTrainerEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertices, int light) {
                super.render(entity, yaw, tickDelta, matrices, vertices, light);
            }

            @Override
            protected Identifier getTexture(DemonTrainerEntity entity) {
                return new Identifier("minecraft", "textures/entity/villager/villager.png");
            }
        });
        ModKeybindings.registerAll();
        ModNetworking.registerClientReceivers();

        HudRenderCallback.EVENT.register(CharacterHudRenderer::render);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            while (ModKeybindings.ABILITY_1.wasPressed()) {
                ModNetworking.sendAbilityRequest(AbilitySlot.ABILITY_1);
            }
            while (ModKeybindings.ABILITY_2.wasPressed()) {
                ModNetworking.sendAbilityRequest(AbilitySlot.ABILITY_2);
            }
            while (ModKeybindings.ABILITY_3.wasPressed()) {
                ModNetworking.sendAbilityRequest(AbilitySlot.ABILITY_3);
            }
            while (ModKeybindings.ULTIMATE.wasPressed()) {
                ModNetworking.sendAbilityRequest(AbilitySlot.ULTIMATE);
            }
            while (ModKeybindings.TRANSFORM.wasPressed()) {
                ModNetworking.sendTransformToggle();
            }
            while (ModKeybindings.DASH.wasPressed()) {
                ModNetworking.sendDashRequest();
            }
            while (ModKeybindings.MAIN_MENU.wasPressed()) {
                client.openScreen(new AmjadMainMenuScreen());
            }
        });
    }
}
