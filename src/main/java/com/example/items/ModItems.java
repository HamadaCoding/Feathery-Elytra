package com.example.items;

import com.example.FeatheryElytra;
import com.example.ModItemTags;

import it.unimi.dsi.fastutil.ints.IntList;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.*;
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

	public static final RegistryKey<EquipmentAsset> ECHOING_GROVE_ELYTRA_WORN_ASSET_KEY = RegistryKey.of(
		EquipmentAssetKeys.REGISTRY_KEY,
		Identifier.of(FeatheryElytra.MOD_ID, "echoing_grove_elytra_worn")
	);

	public static final RegistryKey<EquipmentAsset> ECHOING_GROVE_ELYTRA_BROKEN_ASSET_KEY = RegistryKey.of(
		EquipmentAssetKeys.REGISTRY_KEY,
		Identifier.of(FeatheryElytra.MOD_ID, "echoing_grove_elytra_broken")
	);

	public static final RegistryKey<EquipmentAsset> PYRE_WEAVER_ELYTRA_WORN_ASSET_KEY = RegistryKey.of(
		EquipmentAssetKeys.REGISTRY_KEY,
		Identifier.of(FeatheryElytra.MOD_ID, "pyre_weaver_elytra_worn")
	);

public static final RegistryKey<EquipmentAsset> PYRE_WEAVER_ELYTRA_BROKEN_ASSET_KEY = RegistryKey.of(
	EquipmentAssetKeys.REGISTRY_KEY,
	Identifier.of(FeatheryElytra.MOD_ID, "pyre_weaver_elytra_broken")
);

public static final RegistryKey<EquipmentAsset> PYRE_WEAVER_ELYTRA_SHOCKED_ASSET_KEY = RegistryKey.of(
	EquipmentAssetKeys.REGISTRY_KEY,
	Identifier.of(FeatheryElytra.MOD_ID, "pyre_weaver_elytra_shocked")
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
			.repairable(ModItemTags.FEATHERY_ELYTRA_REPAIRABLE)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "feathery_elytra")))
		)
	);

	public static final Item ADVANCED_FEATHERY_ELYTRA = registerItem("advanced_feathery_elytra",
		new Item(new Item.Settings()
			.maxCount(1)
			.maxDamage(500)
			.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST)
					.equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA)
					.model(ADVANCED_FEATHERY_ELYTRA_ASSET_KEY)
					.damageOnHurt(false)
					.build()
			)
			.component(DataComponentTypes.GLIDER, Unit.INSTANCE)
			.repairable(ModItemTags.ADVANCED_FEATHERY_ELYTRA_REPAIRABLE)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "advanced_feathery_elytra")))
		)
	);

	public static final Item ECHOING_GROVE_ELYTRA = registerItem("echoing_grove_elytra",
		new CustomElytraItem(
			new Item.Settings()
				.maxCount(1)
				.maxDamage(700)
				.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST)
						.equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA)
						.model(ECHOING_GROVE_ELYTRA_WORN_ASSET_KEY)
						.damageOnHurt(false)
						.build()
				)
				.component(DataComponentTypes.GLIDER, Unit.INSTANCE)
				.enchantable(20)
				.repairable(ModItemTags.ECHOING_GROVE_ELYTRA_REPAIRABLE)
				.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "echoing_grove_elytra"))),
			ECHOING_GROVE_ELYTRA_WORN_ASSET_KEY,
			ECHOING_GROVE_ELYTRA_BROKEN_ASSET_KEY
		)
	);

	public static final Item PYRE_WEAVER_ELYTRA = registerItem("pyre_weaver_elytra",
		new CustomElytraItem(
			new Item.Settings()
				.maxCount(1)
				.maxDamage(800)
				.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST)
						.equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA)
						.model(PYRE_WEAVER_ELYTRA_WORN_ASSET_KEY)
						.damageOnHurt(false)
						.build()
				)
				.component(DataComponentTypes.GLIDER, Unit.INSTANCE)
				.enchantable(25)
				.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "pyre_weaver_elytra"))),
			PYRE_WEAVER_ELYTRA_WORN_ASSET_KEY,
			PYRE_WEAVER_ELYTRA_BROKEN_ASSET_KEY
		)
	);

	public static final Item PYRE_WEAVER_ELYTRA_SHOCKED = registerItem("pyre_weaver_elytra_shocked",
		new Item(
			new Item.Settings()
				.maxCount(1)
				.maxDamage(800)
				.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST)
					.equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA)
					.model(PYRE_WEAVER_ELYTRA_SHOCKED_ASSET_KEY)
					.damageOnHurt(false)
					.build()
				)
				.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "pyre_weaver_elytra_shocked")))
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
						IntList.of(16711680, 16755200),
						IntList.of(16777215),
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

	public static final Item BLANK_FEATHER = registerItem("blank_feather",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "blank_feather")))
		)
	);

	public static final Item VIBRATING_FEATHER = registerItem("vibrating_feather",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "vibrating_feather")))
		)
	);

	public static final Item SPORE_SHARD = registerItem("spore_shard",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "spore_shard")))
		)
	);

	public static final Item ROD = registerItem("rod",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "rod")))
		)
	);

	public static final Item ROOTED_ROD = registerItem("rooted_rod",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "rooted_rod")))
		)
	);

	public static final Item SCULK_TENDRIL = registerItem("sculk_tendril",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "sculk_tendril")))
		)
	);

	public static final Item OBSIDIAN_ROD = registerItem("obsidian_rod",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "obsidian_rod")))
		)
	);

	public static final Item LAVA_INFUSED_CRYSTAL = registerItem("lava_infused_crystal",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "lava_infused_crystal")))
		)
	);

	public static final Item BLAZING_FILAMENT_ROD = registerItem("blazing_filament_rod",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "blazing_filament_rod")))
		)
	);

	public static final Item SULFUR_DUST = registerItem("sulfur_dust",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "sulfur_dust")))
		)
	);

	public static final Item MAGMA_MEMBRANE = registerItem("magma_membrane",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "magma_membrane")))
		)
	);

	public static final Item SCORCHED_ASH_FEATHER = registerItem("scorched_ash_feather",
		new Item(new Item.Settings()
			.maxCount(64)
			.registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FeatheryElytra.MOD_ID, "scorched_ash_feather")))
		)
	);

	// Helper method to register items with the game registry
	private static Item registerItem(String name, Item item) {
		return Registry.register(Registries.ITEM, Identifier.of(FeatheryElytra.MOD_ID, name), item);
	}

	public static void registerModItems() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
			entries.add(FEATHERY_ELYTRA);
			entries.add(ADVANCED_FEATHERY_ELYTRA);
			entries.add(ECHOING_GROVE_ELYTRA);
			entries.add(PYRE_WEAVER_ELYTRA);
			entries.add(CHARGED_FIREWORK_ROCKET);
			entries.add(AERO_SHOCK_CORE);
			entries.add(COPPER_GEAR);
			entries.add(IRON_ROD);
			entries.add(PULSE_CRYSTAL);
			entries.add(VOID_VULTURE_SPAWN_EGG);
			entries.add(END_FEATHER);
			entries.add(BLANK_FEATHER);
			entries.add(VIBRATING_FEATHER);
			entries.add(SPORE_SHARD);
			entries.add(ROD);
			entries.add(ROOTED_ROD);
			entries.add(SCULK_TENDRIL);
		});
	}
}
