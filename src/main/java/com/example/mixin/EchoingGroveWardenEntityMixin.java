package com.example.mixin;

import com.example.util.EchoingGroveStealth;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WardenEntity.class)
public abstract class EchoingGroveWardenEntityMixin {
    @Inject(method = "tryAttack", at = @At("HEAD"), cancellable = true)
    private void cancelStealthedPlayerAttack(ServerWorld world, Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (EchoingGroveStealth.isStealthedPlayer(target)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "updateAttackTarget", at = @At("HEAD"), cancellable = true)
    private void cancelStealthedPlayerAttackTarget(LivingEntity target, CallbackInfo ci) {
        if (EchoingGroveStealth.isStealthedPlayer(target)) {
            ci.cancel();
        }
    }

    @Inject(method = "increaseAngerAt(Lnet/minecraft/entity/Entity;IZ)V", at = @At("HEAD"), cancellable = true)
    private void cancelStealthedPlayerAnger(@Nullable Entity entity, int amount, boolean listening, CallbackInfo ci) {
        if (EchoingGroveStealth.isStealthedPlayer(entity)) {
            ci.cancel();
        }
    }
}
