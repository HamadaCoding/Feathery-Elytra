package com.example.mixin;

import com.example.util.EchoingGroveStealth;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireworkRocketEntity.class)
public abstract class EchoingGroveFireworkRocketEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void silenceStealthedOwnerFirework(CallbackInfo ci) {
        Entity owner = ((ProjectileEntity) (Object) this).getOwner();
        if (EchoingGroveStealth.isStealthedPlayer(owner)) {
            ((FireworkRocketEntity) (Object) this).setSilent(true);
        }
    }
}
