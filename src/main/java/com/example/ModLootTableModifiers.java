package com.example;

import com.example.items.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;

import java.util.Optional;

public class ModLootTableModifiers {
    public static void registerLootTableModifiers() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (EntityType.SHULKER.getLootTableKey().equals(Optional.of(key))) {
                tableBuilder.pool(LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1.0F))
                    .conditionally(RandomChanceLootCondition.builder(0.01F))
                    .with(ItemEntry.builder(ModItems.END_FEATHER)));
            }
        });
    }

    private ModLootTableModifiers() {
    }
}
