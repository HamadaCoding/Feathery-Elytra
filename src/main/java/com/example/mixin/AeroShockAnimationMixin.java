package com.example.mixin;

import com.example.AeroShockManager;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public abstract class AeroShockAnimationMixin {
    @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V", at = @At("TAIL"))
    private void applyAeroShockPose(PlayerEntityRenderState state, CallbackInfo ci) {
        if (!AeroShockManager.isAnimating(state.id)) {
            return;
        }

        PlayerEntityModel model = (PlayerEntityModel) (Object) this;
        int ticks = AeroShockManager.getTicks(state.id);

        if (ticks <= 8) {
            model.body.pitch = 0.15F;
            model.head.pitch = -0.25F;
            model.rightArm.pitch = -2.95F;
            model.leftArm.pitch = -2.95F;
            model.rightArm.yaw = -0.25F;
            model.leftArm.yaw = 0.25F;
            model.rightLeg.pitch = 0.35F;
            model.leftLeg.pitch = 0.35F;
        } else if (ticks <= 16) {
            model.body.pitch = 0.55F;
            model.head.pitch = -0.35F;
            model.rightArm.pitch = -0.85F;
            model.leftArm.pitch = -1.35F;
            model.rightArm.yaw = -0.35F;
            model.leftArm.yaw = 0.35F;
            model.rightLeg.pitch = -1.25F;
            model.leftLeg.pitch = 0.65F;
            model.rightLeg.roll = 0.12F;
            model.leftLeg.roll = -0.12F;
        } else {
            model.body.pitch = 0.72F;
            model.head.pitch = -0.45F;
            model.rightArm.pitch = -1.05F;
            model.leftArm.pitch = -0.25F;
            model.rightArm.yaw = -0.45F;
            model.leftArm.yaw = 0.35F;
            model.rightLeg.pitch = -1.45F;
            model.leftLeg.pitch = 0.45F;
            model.rightLeg.yaw = 0.25F;
            model.leftLeg.yaw = -0.15F;
        }
    }
}
