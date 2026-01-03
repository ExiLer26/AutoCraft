package com.example.autocraft.config;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class AutoCraftConfigScreen extends Screen {
    private final Screen lastScreen;
    private EditBox amountEdit;
    private EditBox delayEdit;
    private EditBox idEdit;
    private List<String> currentIds;
    private int currentCategory = 1; // 1: Settings, 2: Item List
    private int itemListPage = 0;
    private static final int ITEMS_PER_PAGE = 5;

    public AutoCraftConfigScreen(Screen lastScreen) {
        super(Component.literal("AutoCraft Configuration"));
        this.lastScreen = lastScreen;
        this.currentIds = new ArrayList<>(AutoCraftConfig.COLLECT_ITEM_IDS.get());
    }

    @Override
    protected void init() {
        this.clearWidgets();
        int centerX = this.width / 2;

        if (currentCategory == 1) {
            initMainPage(centerX);
        } else {
            initItemListPage(centerX);
        }
    }

    private void initMainPage(int centerX) {
        this.addRenderableWidget(new net.minecraft.client.gui.components.StringWidget(centerX - 100, 30, 200, 20, Component.literal("--- Page 1: General Settings ---"), this.font));
        
        this.addRenderableWidget(new net.minecraft.client.gui.components.StringWidget(centerX - 100, 60, 200, 20, Component.literal("Refill Amount (1-64):"), this.font));
        amountEdit = new EditBox(this.font, centerX - 50, 80, 100, 20, Component.literal("Amount"));
        amountEdit.setValue(String.valueOf(AutoCraftConfig.REFILL_AMOUNT.get()));
        this.addRenderableWidget(amountEdit);

        this.addRenderableWidget(new net.minecraft.client.gui.components.StringWidget(centerX - 100, 110, 200, 20, Component.literal("Tick Delay (0-100):"), this.font));
        delayEdit = new EditBox(this.font, centerX - 50, 130, 100, 20, Component.literal("Delay"));
        delayEdit.setValue(String.valueOf(AutoCraftConfig.TICK_DELAY.get()));
        this.addRenderableWidget(delayEdit);

        this.addRenderableWidget(Button.builder(Component.literal("Next Page (Items) ->"), (button) -> {
            this.currentCategory = 2;
            this.itemListPage = 0;
            this.init();
        }).bounds(centerX - 75, 170, 150, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Save & Close"), (button) -> {
            saveAndClose();
        }).bounds(centerX - 75, 200, 150, 20).build());
    }

    private void initItemListPage(int centerX) {
        int totalPages = (int) Math.ceil((double) currentIds.size() / ITEMS_PER_PAGE);
        if (totalPages == 0) totalPages = 1;
        if (itemListPage >= totalPages) itemListPage = totalPages - 1;

        this.addRenderableWidget(new net.minecraft.client.gui.components.StringWidget(centerX - 100, 10, 200, 20, 
            Component.literal("--- Item List (Page " + (itemListPage + 1) + "/" + totalPages + ") ---"), this.font));

        this.addRenderableWidget(new net.minecraft.client.gui.components.StringWidget(centerX - 100, 35, 200, 20, Component.literal("Add Item ID:"), this.font));
        idEdit = new EditBox(this.font, centerX - 85, 55, 140, 20, Component.literal("Item ID"));
        this.addRenderableWidget(idEdit);

        this.addRenderableWidget(Button.builder(Component.literal("+"), (button) -> {
            String id = idEdit.getValue().trim();
            if (!id.isEmpty() && !currentIds.contains(id)) {
                currentIds.add(id);
                idEdit.setValue("");
                this.init();
            }
        }).bounds(centerX + 60, 55, 20, 20).build());

        int startIdx = itemListPage * ITEMS_PER_PAGE;
        int endIdx = Math.min(startIdx + ITEMS_PER_PAGE, currentIds.size());
        int yOffset = 80;

        for (int i = startIdx; i < endIdx; i++) {
            String id = currentIds.get(i);
            this.addRenderableWidget(new net.minecraft.client.gui.components.StringWidget(centerX - 100, yOffset, 160, 20, Component.literal("- " + id), this.font));
            final int index = i;
            this.addRenderableWidget(Button.builder(Component.literal("X"), (button) -> {
                currentIds.remove(index);
                this.init();
            }).bounds(centerX + 70, yOffset, 20, 20).build());
            yOffset += 22;
        }

        // Pagination Buttons
        this.addRenderableWidget(Button.builder(Component.literal("< Prev"), (button) -> {
            if (itemListPage > 0) {
                itemListPage--;
                this.init();
            }
        }).bounds(centerX - 100, 195, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Next >"), (button) -> {
            if ((itemListPage + 1) * ITEMS_PER_PAGE < currentIds.size()) {
                itemListPage++;
                this.init();
            }
        }).bounds(centerX - 50, 195, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Clear"), (button) -> {
            currentIds.clear();
            itemListPage = 0;
            this.init();
        }).bounds(centerX + 5, 195, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("<- Back"), (button) -> {
            this.currentCategory = 1;
            this.init();
        }).bounds(centerX + 55, 195, 45, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Save & Close"), (button) -> {
            saveAndClose();
        }).bounds(centerX - 75, 220, 150, 20).build());
    }

    private void saveAndClose() {
        try {
            if (amountEdit != null) AutoCraftConfig.REFILL_AMOUNT.set(Math.max(1, Math.min(64, Integer.parseInt(amountEdit.getValue()))));
            if (delayEdit != null) AutoCraftConfig.TICK_DELAY.set(Math.max(0, Math.min(100, Integer.parseInt(delayEdit.getValue()))));
            AutoCraftConfig.COLLECT_ITEM_IDS.set(new ArrayList<>(currentIds));
            AutoCraftConfig.SPEC.save();
        } catch (NumberFormatException ignored) {}
        this.minecraft.setScreen(lastScreen);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
