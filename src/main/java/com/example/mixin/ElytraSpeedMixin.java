package com.example.mixin;

import com.example.items.ModItems;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class ElytraSpeedMixin {
    private static final double FEATHERY_ELYTRA_HORIZONTAL_SPEED_MULTIPLIER = 0.75D;

    @Inject(method = "travel", at = @At("TAIL"))
    private void slowDownElytra(Vec3d movementInput, CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity.isGliding()) {
            ItemStack chestStack = entity.getEquippedStack(EquipmentSlot.CHEST);

            if (chestStack.isOf(ModItems.FEATHERY_ELYTRA)) {
                Vec3d velocity = entity.getVelocity();
                entity.setVelocity(velocity.multiply(FEATHERY_ELYTRA_HORIZONTAL_SPEED_MULTIPLIER, 1.0D, FEATHERY_ELYTRA_HORIZONTAL_SPEED_MULTIPLIER));
            }
        }
    }
}
