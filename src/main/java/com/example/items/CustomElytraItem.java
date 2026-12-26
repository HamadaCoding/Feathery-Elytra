package com.example.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

import org.jetbrains.annotations.Nullable;

public class CustomElytraItem extends Item {
  private final RegistryKey<EquipmentAsset> wornAssetKey;
  private final RegistryKey<EquipmentAsset> brokenAssetKey;

  public CustomElytraItem(
    Settings settings,
    RegistryKey<EquipmentAsset> wornAssetKey,
    RegistryKey<EquipmentAsset> brokenAssetKey
  ) {
    super(settings);
    this.wornAssetKey = wornAssetKey;
    this.brokenAssetKey = brokenAssetKey;
  }

  @Override
  public void inventoryTick(ItemStack item, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {

    if (slot != EquipmentSlot.CHEST || !(entity instanceof ServerPlayerEntity player)) return;

    boolean isWet = player.isTouchingWater() || (world.isRaining() && world.hasRain(player.getBlockPos()));

    if (isWet) {
      ItemStack shockedElytraStack = new ItemStack(ModItems.PYRE_WEAVER_ELYTRA_SHOCKED, item.getCount());
      shockedElytraStack.setDamage(item.getDamage());
      player.equipStack(EquipmentSlot.CHEST, shockedElytraStack);
      if (player.isGliding()) {
        player.stopGliding();
      }
      return;
    }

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

    // English-only comments inside code per your style
    System.out.println("[FeatheryElytra][Item] item=" + item.getItem()
    + " shocked=" + item.get(ModDataComponentTypes.SHOCKED)
    + " hasGlider=" + (item.get(DataComponentTypes.GLIDER) != null)
    + " dmg=" + item.getDamage());
  }
}