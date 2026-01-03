package com.example.autocraft.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class AutoCraftConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue REFILL_AMOUNT;
    public static final ForgeConfigSpec.IntValue TICK_DELAY;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> COLLECT_ITEM_IDS;

    static {
        BUILDER.push("AutoCraft Settings");
        REFILL_AMOUNT = BUILDER
                .comment("Her slot için doldurulacak eşya miktarı (1-64)")
                .defineInRange("refillAmount", 1, 1, 64);
        
        TICK_DELAY = BUILDER
                .comment("Her eşya koyma işlemi arasındaki gecikme (Tick cinsinden, 1 saniye = 20 tick)")
                .defineInRange("tickDelay", 2, 0, 100);

        COLLECT_ITEM_IDS = BUILDER
                .comment("Otomatik toplanacak eşyaların ID listesi (Örn: minecraft:iron_block)")
                .defineList("collectItemIds", List.of("minecraft:iron_block"), (obj) -> obj instanceof String);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
