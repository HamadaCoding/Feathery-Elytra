package com.example.items;

import com.example.FeatheryElytra;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;

public class ModItems {

    public static final Item FEATHERY_ELYTRA = registerItem("feathery_elytra",
        new Item(new Item.Settings()
            .maxCount(1)
            .maxDamage(50)
            .equippable(net.minecraft.entity.EquipmentSlot.CHEST)
            .component(DataComponentTypes.GLIDER, Unit.INSTANCE)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "feathery_elytra")))
        )
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(FeatheryElytra.MOD_ID, name), item);
    }

    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(FEATHERY_ELYTRA);
        });
    }
}