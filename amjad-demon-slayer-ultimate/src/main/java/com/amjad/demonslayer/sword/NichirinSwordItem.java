package com.amjad.demonslayer.sword;

import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.combat.CombatManager;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;

import java.util.List;

public class NichirinSwordItem extends SwordItem {
    private final CharacterDefinition character;

    public NichirinSwordItem(CharacterDefinition character, Item.Settings settings) {
        super(ToolMaterials.NETHERITE, Math.max(1, Math.round(character.baseDamage - 5.0f)), -2.2f + character.speedBonus, settings.maxDamage(1800));
        this.character = character;
    }

    public CharacterDefinition getCharacter() {
        return character;
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof ServerPlayerEntity) {
            CombatManager.onMeleeHit((ServerPlayerEntity) attacker, target, character);
        }
        return super.postHit(stack, target, attacker);
    }

    @Override
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(new LiteralText("Character: " + character.name).formatted(Formatting.GOLD));
        tooltip.add(new LiteralText("Style: " + character.breathingStyle).formatted(Formatting.AQUA));
        tooltip.add(new LiteralText("Hold to auto-transform • [Z/X/C/V] Abilities • [G] Transform").formatted(Formatting.GRAY));
    }

    public static CharacterDefinition getCharacterFromStack(ItemStack stack) {
        if (stack != null && stack.getItem() instanceof NichirinSwordItem) {
            return ((NichirinSwordItem) stack.getItem()).getCharacter();
        }
        return null;
    }

    public static boolean isHoldingNichirin(PlayerEntity player) {
        return getCharacterFromStack(player.getMainHandStack()) != null;
    }
}
