package com.amjad.demonslayer.world;

import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class ModItems {
    public static Item NICHIRIN_INGOT;
    public static Item CRIMSON_SCARLET_ORE;
    public static Item DEMON_BLOOD_VIAL;
    public static Item WISTERIA_ESSENCE;
    public static Item SUN_CRYSTAL;

    public static final ItemGroup ITEM_GROUP = FabricItemGroupBuilder.build(
        new Identifier("amjad_ds", "main"),
        () -> new ItemStack(NICHIRIN_INGOT)
    );

    public static void registerAll() {
        NICHIRIN_INGOT = register("nichirin_ingot");
        CRIMSON_SCARLET_ORE = register("crimson_scarlet_ore");
        DEMON_BLOOD_VIAL = register("demon_blood_vial");
        WISTERIA_ESSENCE = register("wisteria_essence");
        SUN_CRYSTAL = register("sun_crystal");
    }

    private static Item register(String name) {
        return Registry.register(Registry.ITEM, new Identifier("amjad_ds", name), new Item(new Item.Settings().group(ITEM_GROUP)));
    }
}
