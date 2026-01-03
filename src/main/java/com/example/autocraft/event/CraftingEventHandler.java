package com.example.autocraft.event;

import com.example.autocraft.AutoCraft;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.List;

public class CraftingEventHandler {
    private int tickCounter = 0;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !AutoCraft.isActive) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || !(mc.screen instanceof CraftingScreen)) {
            tickCounter = 0;
            return;
        }

        CraftingMenu menu = ((CraftingScreen) mc.screen).getMenu();
        ItemStack resultSlot = menu.getSlot(0).getItem();

        if (tickCounter > 0) {
            tickCounter--;
            return;
        }

        if (!resultSlot.isEmpty()) {
            List<? extends String> filterIds = com.example.autocraft.config.AutoCraftConfig.COLLECT_ITEM_IDS.get();
            net.minecraft.resources.ResourceLocation registryName = net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(resultSlot.getItem());
            String nameStr = registryName != null ? registryName.toString() : "";

            if (filterIds.isEmpty() || filterIds.contains(nameStr)) {
                quickMove(mc.player, menu, 0, -1);
                tickCounter = com.example.autocraft.config.AutoCraftConfig.TICK_DELAY.get();
            }
        }
    }

    private void quickMove(Player player, CraftingMenu menu, int from, int to) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gameMode == null) return;
        
        if (to == -1) {
            mc.gameMode.handleInventoryMouseClick(menu.containerId, from, 0, ClickType.QUICK_MOVE, player);
        }
    }
}
