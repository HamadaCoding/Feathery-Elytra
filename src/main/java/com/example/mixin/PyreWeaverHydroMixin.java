package com.example.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.example.items.ModDataComponentTypes;
import com.example.items.ModItems;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

@Mixin(PlayerEntity.class)
public class PyreWeaverHydroMixin {
  
  @Inject(method = "tick", at = @At("TAIL"))
  private void featheryElytra$shockOnWater(CallbackInfo ci) {
    PlayerEntity player = (PlayerEntity) (Object) this;
    if (player.getEntityWorld().isClient()) return;

    ItemStack chestStack = player.getEquippedStack(EquipmentSlot.CHEST);
    if (!chestStack.isOf(ModItems.PYRE_WEAVER_ELYTRA)) return;

    boolean isRainingOnPlayer = player.getEntityWorld().isRaining() && player.getEntityWorld().hasRain(player.getBlockPos());

    if (player.isTouchingWater() || isRainingOnPlayer) {
      Boolean isShocked = chestStack.get(ModDataComponentTypes.SHOCKED);
      if (isShocked == null || !isShocked) {
        chestStack.set(ModDataComponentTypes.SHOCKED, true);
        if (player.isGliding()) {
          player.stopGliding();
        }
      }
    }
  }
}
