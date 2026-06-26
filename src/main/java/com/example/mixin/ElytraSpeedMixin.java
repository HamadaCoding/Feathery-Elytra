package com.example.mixin;

import com.example.FeatheryElytra;
import com.example.items.ModItems;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class ElytraSpeedMixin {
    @Shadow
    public abstract boolean damage(ServerWorld world, DamageSource source, float amount);

    @Unique
    private static final double FEATHERY_ELYTRA_SPEED = 0.5D; // 30 blocks per second

//    @Unique
//    private static final double ADVANCED_FEATHERY_ELYTRA_SPEED = 1.6D;

    @Inject(method = "travel", at = @At("TAIL"))
    private void slowDownElytra(Vec3d movementInput, CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity.isGliding()) {
            ItemStack chestStack = entity.getEquippedStack(EquipmentSlot.CHEST);

            if (chestStack.isOf(ModItems.FEATHERY_ELYTRA)) {
                Vec3d velocity = entity.getVelocity();
                double horizontalSpeed = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);

                if (horizontalSpeed > FEATHERY_ELYTRA_SPEED) {
                    double scale = FEATHERY_ELYTRA_SPEED / horizontalSpeed;
                    entity.setVelocity(velocity.x * scale, velocity.y, velocity.z * scale);
                }
            }
        }
    }

//    @Inject(method = "travel", at = @At("TAIL"))
//    private void speedUpElytra(Vec3d movementInput, CallbackInfo ci) {
//        LivingEntity entity = (LivingEntity) (Object) this;
//
//        if (entity.isGliding()) {
//            ItemStack chestStack = entity.getEquippedStack(EquipmentSlot.CHEST);
//
//            if (chestStack.isOf(ModItems.ADVANCED_FEATHERY_ELYTRA)) {
//                Vec3d velocity = entity.getVelocity();
//                double horizontalSpeed = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
//
//                if (horizontalSpeed > ADVANCED_FEATHERY_ELYTRA_SPEED) {
//                    double scale = ADVANCED_FEATHERY_ELYTRA_SPEED / horizontalSpeed;
//                    entity.setVelocity(velocity.x * scale, velocity.y, velocity.z * scale);
//                }
//            }
//        }
//    }

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    public void blockFireworkdamage(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (source.isOf(net.minecraft.entity.damage.DamageTypes.FIREWORKS)) {
            cir.setReturnValue(false);
        }
    }
}
