package com.example.items;

import com.example.FeatheryElytra;
import com.example.ModItemTags;
import com.example.entities.ModEntities;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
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

    public static final RegistryKey<EquipmentAsset> ADVANCED_FEATHERY_ELYTRA_ASSET_KEY = RegistryKey.of(
        EquipmentAssetKeys.REGISTRY_KEY,
        Identifier.of(FeatheryElytra.MOD_ID, "advanced_feathery_elytra")
    );

    public static final Item ADVANCED_FEATHERY_ELYTRA = registerItem("advanced_feathery_elytra",
        new Item(new Item.Settings()
            .maxCount(1)
            .maxDamage(1000)
            .component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA)
                .model(ADVANCED_FEATHERY_ELYTRA_ASSET_KEY)
                .damageOnHurt(false)
                .build()
            )
            .component(DataComponentTypes.GLIDER, Unit.INSTANCE)
            .repairable(ModItemTags.ADVANCED_ELYTRA_REPAIRABLE)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "advanced_feathery_elytra")))
        )
    );

    public static final Item FEATHERY_ELYTRA = registerItem("feathery_elytra",
        new Item(new Item.Settings()
            .maxCount(1)
            .maxDamage(50)
            .component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA)
                .model(FEATHERY_ELYTRA_ASSET_KEY)
                .damageOnHurt(false)
                .build()
            )
            .component(DataComponentTypes.GLIDER, Unit.INSTANCE)
            .repairable(ModItemTags.ELYTRA_REPAIRABLE)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "feathery_elytra")))
        )
    );

    public static final Item CHARGED_FIREWORK_ROCKET = registerItem("charged_firework_rocket",
        new Item(new Item.Settings()
            .maxCount(64)
            .component(DataComponentTypes.FIREWORKS, new FireworksComponent(
                5,
                java.util.List.of(
                    new FireworkExplosionComponent(
                        FireworkExplosionComponent.Type.BURST,
                        it.unimi.dsi.fastutil.ints.IntList.of(16711680, 16755200),
                        it.unimi.dsi.fastutil.ints.IntList.of(16777215),
                        true,
                        true
                    )
                )
            ))
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "charged_firework_rocket")))
        )
    );

    public static final Item AERO_SHOCK_CORE = registerItem("aero_shock_core",
        new Item(new Item.Settings()
            .maxCount(1)
            .maxDamage(20)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "aero_shock_core")))
        )
    );

    public static final Item COPPER_GEAR = registerItem("copper_gear",
        new Item(new Item.Settings()
            .maxCount(64)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "copper_gear")))
        )
    );

    public static final Item IRON_ROD = registerItem("iron_rod",
        new Item(new Item.Settings()
            .maxCount(64)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "iron_rod")))
        )
    );

    public static final Item PULSE_CRYSTAL = registerItem("pulse_crystal",
        new Item(new Item.Settings()
            .maxCount(64)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "pulse_crystal")))
        )
    );

    public static final Item VOID_VULTURE_SPAWN_EGG = registerItem("void_vulture_spawn_egg",
        new VoidVultureSpawnEgg(new Item.Settings()
            .maxCount(64)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "void_vulture_spawn_egg")))
        )
    );

    public static final Item END_FEATHER = registerItem("end_feather",
        new Item(new Item.Settings()
            .maxCount(64)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "end_feather")))
        )
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(FeatheryElytra.MOD_ID, name), item);
    }

    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(ADVANCED_FEATHERY_ELYTRA);
            entries.add(FEATHERY_ELYTRA);
            entries.add(CHARGED_FIREWORK_ROCKET);
            entries.add(AERO_SHOCK_CORE);
            entries.add(COPPER_GEAR);
            entries.add(IRON_ROD);
            entries.add(PULSE_CRYSTAL);
            entries.add(VOID_VULTURE_SPAWN_EGG);
            entries.add(END_FEATHER);
        });
    }
}
