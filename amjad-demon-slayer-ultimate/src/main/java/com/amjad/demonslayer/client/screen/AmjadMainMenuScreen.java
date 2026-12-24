package com.amjad.demonslayer.client.screen;

import com.amjad.demonslayer.ability.AbilityDefinition;
import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.character.CharacterRegistry;
import com.amjad.demonslayer.config.ModConfig;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

import java.util.ArrayList;
import java.util.List;

public class AmjadMainMenuScreen extends Screen {
    private final List<CharacterDefinition> list = new ArrayList<>(CharacterRegistry.all());
    private int selectedIndex = 0;

    public AmjadMainMenuScreen() {
        super(new LiteralText("AMJAD DEMON SLAYER ULTIMATE"));
    }

    @Override
    protected void init() {
        int left = 24;
        this.addButton(new ButtonWidget(left, 44, 90, 20, new LiteralText("< Prev"), b -> {
            selectedIndex = (selectedIndex - 1 + list.size()) % list.size();
        }));
        this.addButton(new ButtonWidget(left + 96, 44, 90, 20, new LiteralText("Next >"), b -> {
            selectedIndex = (selectedIndex + 1) % list.size();
        }));
        this.addButton(new ButtonWidget(left, 72, 186, 20, new LiteralText("HUD Visible: " + ModConfig.get().hudVisible), b -> {
            ModConfig.get().hudVisible = !ModConfig.get().hudVisible;
            ModConfig.get().save();
            b.setMessage(new LiteralText("HUD Visible: " + ModConfig.get().hudVisible));
        }));
        this.addButton(new ButtonWidget(left, 98, 186, 20, new LiteralText("Graphics: " + ModConfig.get().graphicsPreset.name()), b -> {
            ModConfig.get().graphicsPreset = ModConfig.get().graphicsPreset.next();
            ModConfig.get().save();
            b.setMessage(new LiteralText("Graphics: " + ModConfig.get().graphicsPreset.name()));
        }));
        this.addButton(new ButtonWidget(left, 124, 186, 20, new LiteralText("HUD Scale +"), b -> {
            ModConfig.get().hudScale = ModConfig.get().hudScale >= 1.5f ? 0.75f : ModConfig.get().hudScale + 0.25f;
            ModConfig.get().save();
        }));
        this.addButton(new ButtonWidget(left, this.height - 36, 120, 20, new LiteralText("Close"), b -> onClose()));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.fillGradient(matrices, 0, 0, this.width, this.height, 0xCC0E0618, 0xEE09040F);
        super.render(matrices, mouseX, mouseY, delta);

        CharacterDefinition ch = list.get(selectedIndex);
        drawStringWithShadow(matrices, textRenderer, "AMJAD DEMON SLAYER ULTIMATE — Encyclopedia & Settings", 24, 18, 0xFFFFD60A);

        int px = 240;
        if (this.client != null) {
            this.client.getTextureManager().bindTexture(ch.portraitTexture);
            drawTexture(matrices, px, 46, 0, 0, 64, 64, 64, 64);
        }
        drawStringWithShadow(matrices, textRenderer, ch.name + " (" + ch.faction.name() + ")", px + 76, 52, ch.accentColor);
        drawStringWithShadow(matrices, textRenderer, "Style: " + ch.breathingStyle, px + 76, 66, 0xFFEEEEEE);
        drawStringWithShadow(matrices, textRenderer, "Weapon: " + ch.swordName, px + 76, 80, ch.primaryColor);
        drawStringWithShadow(matrices, textRenderer, "Base Dmg: " + ch.baseDamage + " | Max Energy: " + ch.maxEnergy, px + 76, 94, 0xFFBBBBBB);

        int ay = 132;
        String[] keys = {"Z", "X", "C", "V"};
        for (int i = 0; i < ch.abilities.size(); i++) {
            AbilityDefinition ab = ch.abilities.get(i);
            drawStringWithShadow(matrices, textRenderer, "[" + keys[i] + "] " + ab.name + " (CD " + ab.cooldownSeconds + "s, EN " + ab.energyCost + ")", px, ay, ch.accentColor);
            drawStringWithShadow(matrices, textRenderer, ab.description, px + 14, ay + 12, 0xFFCCCCCC);
            ay += 30;
        }
    }
}
