package com.example.autocraft;

import com.example.autocraft.config.AutoCraftConfig;
import com.example.autocraft.event.CraftingEventHandler;
import com.example.autocraft.event.KeyInputHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AutoCraft.MODID)
public class AutoCraft {
    public static final String MODID = "autocraft";
    public static boolean isActive = false;

    public AutoCraft() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, AutoCraftConfig.SPEC);
        
        // Add GUI Config Screen
        ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class, 
            () -> new ConfigScreenHandler.ConfigScreenFactory((mc, lastScreen) -> {
                return new com.example.autocraft.config.AutoCraftConfigScreen(lastScreen);
            })
        );

        modEventBus.addListener(this::clientSetup);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new CraftingEventHandler());
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        KeyInputHandler.init();
    }
}
