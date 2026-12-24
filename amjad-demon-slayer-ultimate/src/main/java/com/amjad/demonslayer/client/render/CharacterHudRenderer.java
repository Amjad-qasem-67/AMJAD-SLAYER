package com.amjad.demonslayer.client.render;

import com.amjad.demonslayer.ability.AbilityDefinition;
import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.character.CharacterRegistry;
import com.amjad.demonslayer.config.ModConfig;
import com.amjad.demonslayer.network.ModNetworking;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;

public class CharacterHudRenderer extends DrawableHelper {
    public static void render(MatrixStack matrices, float tickDelta) {
        ModConfig cfg = ModConfig.get();
        if (!cfg.hudVisible) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        String id = ModNetworking.ClientHudState.characterId;
        CharacterDefinition ch = CharacterRegistry.getById(id);
        if (ch == null) return;

        int x = cfg.hudOffsetX;
        int y = cfg.hudOffsetY;
        float scale = cfg.hudScale;

        matrices.push();
        matrices.translate(x, y, 0);
        matrices.scale(scale, scale, 1.0f);

        // Dark translucent backdrop framed in character's theme color
        fill(matrices, 0, 0, 210, 80, (ch.secondaryColor & 0x00FFFFFF) | 0xB8000000);
        fill(matrices, 0, 0, 210, 2, ch.primaryColor);
        fill(matrices, 0, 78, 210, 80, ch.accentColor);

        // Transparent animated portrait on LEFT side
        RenderSystem.enableBlend();
        client.getTextureManager().bindTexture(ch.portraitTexture);
        int bob = (int) (Math.sin((client.player.age + tickDelta) * 0.14f) * 1.5f);
        drawTexture(matrices, 8, 8 + bob, 0, 0, 56, 56, 56, 56);
        RenderSystem.disableBlend();

        // Name, Style, Transformation badge
        client.textRenderer.drawWithShadow(matrices, ch.name, 70, 8, ch.accentColor);
        client.textRenderer.drawWithShadow(matrices, ch.breathingStyle, 70, 20, 0xFFDDDDDD);
        String status = ModNetworking.ClientHudState.transformed ? "§lTRANSFORMED" : "Active • [G] Transform";
        client.textRenderer.drawWithShadow(matrices, status, 70, 31, ModNetworking.ClientHudState.transformed ? 0xFFFFD60A : 0xFFAAAAAA);

        // Energy bar
        int maxE = Math.max(1, ModNetworking.ClientHudState.maxEnergy);
        int curE = Math.min(maxE, Math.max(0, ModNetworking.ClientHudState.energy));
        int barW = 130;
        int fillW = Math.round((curE / (float) maxE) * barW);
        fill(matrices, 70, 44, 70 + barW, 52, 0xCC111118);
        fill(matrices, 70, 44, 70 + fillW, 52, ch.primaryColor);

        // 4 ability cooldown badges (Z / X / C / V)
        String[] keys = {"Z", "X", "C", "V"};
        for (int i = 0; i < 4 && i < ch.abilities.size(); i++) {
            int bx = 70 + i * 33;
            int by = 56;
            int cd = ModNetworking.ClientHudState.cooldownTicks[i];
            fill(matrices, bx, by, bx + 30, by + 16, cd > 0 ? 0xCC331111 : 0xCC191928);
            String label = cd > 0 ? String.format("%.0f", cd / 20.0f) : keys[i];
            client.textRenderer.drawWithShadow(matrices, label, bx + 11, by + 4, cd > 0 ? 0xFFFF6666 : ch.accentColor);
        }

        matrices.pop();
    }
}
