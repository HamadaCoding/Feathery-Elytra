package com.example.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.example.items.ModItems;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

@Mixin(PlayerEntity.class)
public class PyreWeaverThermalMixin {
  
  @Inject(method = "tick", at = @At("TAIL"))
  private void pyreWeaverElytra$thermalBuoyancy(CallbackInfo ci) {
    PlayerEntity player = (PlayerEntity) (Object) this;

    if (!player.getEntityWorld().getRegistryKey().equals(World.NETHER)) return;

    if (!player.isGliding()) return;

    ItemStack chestStack = player.getEquippedStack(EquipmentSlot.CHEST);
    if (!chestStack.isOf(ModItems.PYRE_WEAVER_ELYTRA)) return;

    BlockPos.Mutable cursorPos = player.getBlockPos().mutableCopy();
    boolean overLava = false;
    for (int i = 0; i < 30; i++) {
      cursorPos.move(0, -1, 0);
      BlockState state = player.getEntityWorld().getBlockState(cursorPos);
      if (state.isOf(Blocks.LAVA)) {
        overLava = true;
        break;
      }

      if (!state.isAir()) break;
    }

    if (!overLava) return;

    Vec3d velocity = player.getVelocity();
    if (velocity.y < 0.0f) {
      player.setVelocity(velocity.x * 0.99, 0.0, velocity.z * 0.99);
      player.velocityDirty = true;
    }

    if (!player.getEntityWorld().isClient()) {
      if (player.age % 50 == 0 && chestStack.getDamage() > 0) {
        chestStack.setDamage(chestStack.getDamage() - 1);
      }
    }
  }
}
