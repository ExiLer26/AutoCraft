package com.example.autocraft.event;

import com.example.autocraft.AutoCraft;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = AutoCraft.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class KeyInputHandler {
    public static final String KEY_CATEGORY = "key.categories.autocraft";
    public static final String KEY_TOGGLE_AUTOCRAFT = "key.autocraft.toggle";
    public static KeyMapping toggleKey;

    public static void init() {
        MinecraftForge.EVENT_BUS.register(KeyInputHandler.class);
    }

    @Mod.EventBusSubscriber(modid = AutoCraft.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {
        @SubscribeEvent
        public static void onKeyRegister(RegisterKeyMappingsEvent event) {
            toggleKey = new KeyMapping(KEY_TOGGLE_AUTOCRAFT, InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_K, KEY_CATEGORY);
            event.register(toggleKey);
        }
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (toggleKey != null && toggleKey.consumeClick()) {
            AutoCraft.isActive = !AutoCraft.isActive;
            if (net.minecraft.client.Minecraft.getInstance().player != null) {
                net.minecraft.client.Minecraft.getInstance().player.displayClientMessage(
                    Component.literal("AutoCraft: " + (AutoCraft.isActive ? "§aON" : "§cOFF")), true
                );
            }
        }
    }
}
