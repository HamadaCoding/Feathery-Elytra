package com.example;

import com.example.items.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.block.Blocks;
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

            if (EntityType.CHICKEN.getLootTableKey().equals(Optional.of(key))) {
                tableBuilder.pool(LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1.0F))
                    .conditionally(RandomChanceLootCondition.builder(0.05F))
                    .with(ItemEntry.builder(ModItems.BLANK_FEATHER)));
            }

            if (Blocks.SCULK.getLootTableKey().equals(Optional.of(key))) {
                tableBuilder.pool(LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1.0F))
                    .conditionally(RandomChanceLootCondition.builder(0.05F))
                    .with(ItemEntry.builder(ModItems.SPORE_SHARD)));
            }

            if (Blocks.SCULK_SENSOR.getLootTableKey().equals(Optional.of(key))) {
                tableBuilder.pool(LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1.0F))
                    .conditionally(RandomChanceLootCondition.builder(0.25F))
                    .with(ItemEntry.builder(ModItems.SCULK_TENDRIL)));
            }

            if (Blocks.DARK_OAK_LOG.getLootTableKey().equals(Optional.of(key))) {
                tableBuilder.pool(LootPool.builder()
                    .rolls(ConstantLootNumberProvider.create(1.0F))
                    .conditionally(RandomChanceLootCondition.builder(0.25F))
                    .with(ItemEntry.builder(ModItems.ROD)));
            }
        });
    }

    private ModLootTableModifiers() {
    }
}
