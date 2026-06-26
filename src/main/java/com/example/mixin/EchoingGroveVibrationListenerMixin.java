package com.example.mixin;

import com.example.util.EchoingGroveStealth;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.Vibrations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Vibrations.VibrationListener.class)
public abstract class EchoingGroveVibrationListenerMixin {
    @Inject(method = "listen", at = @At("HEAD"), cancellable = true)
    private void cancelSilencedZoneVibrations(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos, CallbackInfoReturnable<Boolean> cir) {
        if (EchoingGroveStealth.shouldSilenceAt(world, BlockPos.ofFloored(emitterPos))) {
            cir.setReturnValue(false);
        }
    }
}
