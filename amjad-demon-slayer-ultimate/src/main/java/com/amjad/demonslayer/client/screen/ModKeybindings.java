package com.amjad.demonslayer.client.screen;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModKeybindings {
    public static KeyBinding ABILITY_1;
    public static KeyBinding ABILITY_2;
    public static KeyBinding ABILITY_3;
    public static KeyBinding ULTIMATE;
    public static KeyBinding TRANSFORM;
    public static KeyBinding DASH;
    public static KeyBinding MAIN_MENU;

    public static void registerAll() {
        ABILITY_1 = register("key.amjad_ds.ability_1", GLFW.GLFW_KEY_Z);
        ABILITY_2 = register("key.amjad_ds.ability_2", GLFW.GLFW_KEY_X);
        ABILITY_3 = register("key.amjad_ds.ability_3", GLFW.GLFW_KEY_C);
        ULTIMATE = register("key.amjad_ds.ultimate", GLFW.GLFW_KEY_V);
        TRANSFORM = register("key.amjad_ds.transform", GLFW.GLFW_KEY_G);
        DASH = register("key.amjad_ds.special", GLFW.GLFW_KEY_R);
        MAIN_MENU = register("key.amjad_ds.main_menu", GLFW.GLFW_KEY_M);
    }

    private static KeyBinding register(String key, int code) {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(key, InputUtil.Type.KEYSYM, code, "key.categories.amjad_ds"));
    }
}
