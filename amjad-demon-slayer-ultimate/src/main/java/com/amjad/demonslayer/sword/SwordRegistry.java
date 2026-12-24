package com.amjad.demonslayer.sword;

import com.amjad.demonslayer.character.CharacterDefinition;
import com.amjad.demonslayer.character.CharacterRegistry;
import com.amjad.demonslayer.world.ModItems;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

import java.util.LinkedHashMap;
import java.util.Map;

public class SwordRegistry {
    public static final Map<String, NichirinSwordItem> SWORDS = new LinkedHashMap<>();

    public static void registerAll() {
        for (CharacterDefinition ch : CharacterRegistry.all()) {
            NichirinSwordItem sword = new NichirinSwordItem(ch, new Item.Settings().group(ModItems.ITEM_GROUP).maxCount(1));
            Registry.register(Registry.ITEM, new Identifier("amjad_ds", ch.swordId), sword);
            SWORDS.put(ch.swordId, sword);
        }
    }
}
