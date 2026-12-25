package com.example.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import org.jetbrains.annotations.Nullable;

public class CustomElytraItem extends Item {
  private final RegistryKey<EquipmentAsset> wornAssetKey;
  private final RegistryKey<EquipmentAsset> brokenAssetKey;

  public CustomElytraItem(Settings settings, RegistryKey<EquipmentAsset> wornAssetKey, RegistryKey<EquipmentAsset> brokenAssetKey) {
    super(settings);
    this.wornAssetKey = wornAssetKey;
    this.brokenAssetKey = brokenAssetKey;
  }

  @Override
  public void inventoryTick(ItemStack item, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
    boolean isBroken = item.getDamage() + 1 >= item.getMaxDamage();
    RegistryKey<EquipmentAsset> assetKey = isBroken ? brokenAssetKey : wornAssetKey;

    EquippableComponent currentEquippable = item.get(DataComponentTypes.EQUIPPABLE);
    if (currentEquippable != null && !assetKey.equals(currentEquippable.assetId().orElse(null))) {
      EquippableComponent newEquippable = EquippableComponent.builder(EquipmentSlot.CHEST)
        .equipSound(currentEquippable.equipSound())
        .model(assetKey)
        .damageOnHurt(currentEquippable.damageOnHurt())
        .build();
      item.set(DataComponentTypes.EQUIPPABLE, newEquippable);
    }
  }
}