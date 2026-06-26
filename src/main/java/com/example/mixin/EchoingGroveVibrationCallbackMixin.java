package com.example.mixin;

import com.example.util.EchoingGroveStealth;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.Vibrations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Vibrations.Callback.class)
public interface EchoingGroveVibrationCallbackMixin {
    @Inject(method = "canAccept", at = @At("HEAD"), cancellable = true)
    private void cancelStealthedPlayerVibrations(RegistryEntry<GameEvent> gameEvent, GameEvent.Emitter emitter, CallbackInfoReturnable<Boolean> cir) {
        if (EchoingGroveStealth.hasStealthedSource(emitter)) {
            cir.setReturnValue(false);
        }
    }
}
