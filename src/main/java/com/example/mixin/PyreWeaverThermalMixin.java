package com.example.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.example.items.ModItems;

import net.minecraft.block.Blocks;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

@Mixin(PlayerEntity.class)
public class PyreWeaverThermalMixin {
  
  @Inject(method = "tick", at = @At("TAIL"))
  private void pyreWeaverElytra$thermalBuoyancy(CallbackInfo ci) {
    PlayerEntity player = (PlayerEntity) (Object) this;
    if (player.getEntityWorld().isClient()) return;

    if (player.getEntityWorld().getRegistryKey() != World.NETHER) return;

    if (!player.isGliding()) return;

    ItemStack chestStack = player.getEquippedStack(EquipmentSlot.CHEST);
    if (!chestStack.isOf(ModItems.PYRE_WEAVER_ELYTRA)) return;

    BlockPos.Mutable cursorPos = player.getBlockPos().mutableCopy();
    boolean overLava = false;
    for (int i = 0; i < 8; i++) {
      cursorPos.move(0, -1, 0);
      if (player.getEntityWorld().getBlockState(cursorPos).isOf(Blocks.LAVA)) {
        overLava = true;
        break;
      }

      if (!player.getEntityWorld().getBlockState(cursorPos).isAir()) {
        break;
      }
    }

    if (!overLava) return;

    Vec3d velocity = player.getVelocity();
    if (velocity.y < 0.0f) {
      player.setVelocity(velocity.x * 0.99, 0.0, velocity.z * 0.99);
      player.velocityDirty = true;
    }

    if (player.age % 100 == 0 && chestStack.getDamage() > 0) {
      chestStack.setDamage(chestStack.getDamage() - 1);
    }

    if (player.age % 4 == 0 && player.getEntityWorld() instanceof ServerWorld world) {
      world.spawnParticles(ParticleTypes.SMOKE, player.getX(), player.getY() + 0.3, player.getZ(), 2, 0.15, 0.05, 0.15, 0.01);
      world.spawnParticles(ParticleTypes.FLAME, player.getX(), player.getY() + 0.2, player.getZ(), 1, 0.1, 0.02, 0.1, 0.01);
    }
    // English-only comments inside code per your style
    System.out.println("[FeatheryElytra][Thermal] dim=" + player.getEntityWorld().getRegistryKey().getValue()
    + " gliding=" + player.isGliding()
    + " overLava=" + overLava
    + " velY=" + player.getVelocity().y
    + " dmg=" + chestStack.getDamage());
  }
}
