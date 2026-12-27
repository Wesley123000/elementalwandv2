package com.wesley.elementalwand.client;

import cpw.mods.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public class KeyBindings {
    public static KeyBinding wheel;
    public static KeyBinding skill;

    public static void register() {
        wheel = new KeyBinding("key.elementalwand.wheel", Keyboard.KEY_R, "key.categories.elementalwand");
        skill = new KeyBinding("key.elementalwand.skill", Keyboard.KEY_G, "key.categories.elementalwand");
        ClientRegistry.registerKeyBinding(wheel);
        ClientRegistry.registerKeyBinding(skill);
    }
}
