package com.example.mixin;

import com.example.util.EchoingGroveStealth;
import net.minecraft.block.entity.SculkShriekerBlockEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SculkShriekerBlockEntity.class)
public abstract class EchoingGroveSculkShriekerBlockEntityMixin {
    @Inject(method = "shriek(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/server/network/ServerPlayerEntity;)V", at = @At("HEAD"), cancellable = true)
    private void cancelStealthedPlayerShriek(ServerWorld world, ServerPlayerEntity player, CallbackInfo ci) {
        if (EchoingGroveStealth.isStealthedPlayer(player)) {
            ci.cancel();
        }
    }
}
