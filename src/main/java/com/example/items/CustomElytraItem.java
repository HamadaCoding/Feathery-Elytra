package com.example.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Unit;

import org.jetbrains.annotations.Nullable;

public class CustomElytraItem extends Item {
  private final RegistryKey<EquipmentAsset> wornAssetKey;
  private final RegistryKey<EquipmentAsset> brokenAssetKey;
  @Nullable
  private final RegistryKey<EquipmentAsset> shockedAssetKey;

  public CustomElytraItem(
    Settings settings,
    RegistryKey<EquipmentAsset> wornAssetKey,
    RegistryKey<EquipmentAsset> brokenAssetKey,
    @Nullable RegistryKey<EquipmentAsset> shockedAssetKey
  ) {
    super(settings);
    this.wornAssetKey = wornAssetKey;
    this.brokenAssetKey = brokenAssetKey;
    this.shockedAssetKey = shockedAssetKey;
  }

  @Override
  public void inventoryTick(ItemStack item, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
    boolean isShocked = Boolean.TRUE.equals(item.get(ModDataComponentTypes.SHOCKED));
    boolean isBroken = item.getDamage() + 1 >= item.getMaxDamage();

    RegistryKey<EquipmentAsset> assetKey;

    if (isShocked) {
      assetKey = shockedAssetKey;
    } else if (isBroken) {
      assetKey = brokenAssetKey;
    } else {
      assetKey = wornAssetKey;
    }

    EquippableComponent currentEquippable = item.get(DataComponentTypes.EQUIPPABLE);
    if (currentEquippable != null && !assetKey.equals(currentEquippable.assetId().orElse(null))) {
      EquippableComponent newEquippable = EquippableComponent.builder(EquipmentSlot.CHEST)
        .equipSound(currentEquippable.equipSound())
        .model(assetKey)
        .damageOnHurt(currentEquippable.damageOnHurt())
        .build();
      item.set(DataComponentTypes.EQUIPPABLE, newEquippable);
    }

    if (isShocked) {
      item.remove(DataComponentTypes.GLIDER);
      if (entity instanceof PlayerEntity player && player.isGliding()) {
        player.stopGliding();
      }
    } else if (item.get(DataComponentTypes.GLIDER) == null) {
      item.set(DataComponentTypes.GLIDER, Unit.INSTANCE); 
    }
  }
}