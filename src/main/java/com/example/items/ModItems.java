package com.example.items;

import com.example.FeatheryElytra;
import com.example.ModItemTags;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;

public class ModItems {

    public static final RegistryKey<EquipmentAsset> FEATHERY_ELYTRA_ASSET_KEY = RegistryKey.of(
        EquipmentAssetKeys.REGISTRY_KEY,
        Identifier.of(FeatheryElytra.MOD_ID, "feathery_elytra")
    );

    public static final Item FEATHERY_ELYTRA = registerItem("feathery_elytra",
        new Item(new Item.Settings()
            .maxCount(1)
            .maxDamage(50)
            .component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA)
                .model(FEATHERY_ELYTRA_ASSET_KEY)
                .damageOnHurt(false)
                .build())
            .component(DataComponentTypes.GLIDER, Unit.INSTANCE)
            .repairable(ModItemTags.ELYTRA_REPAIRABLE)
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
