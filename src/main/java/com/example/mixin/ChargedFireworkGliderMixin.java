package com.example.mixin;

import com.example.items.ModItems;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(net.minecraft.item.Item.class)
public class ChargedFireworkGliderMixin {
    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void allowChargedFireworkGlider(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        ItemStack itemStack = user.getStackInHand(hand);

        if (!itemStack.isOf(ModItems.CHARGED_FIREWORK_ROCKET) || !user.isGliding()) {
            return;
        }

        if (world instanceof ServerWorld serverWorld ) {
            if (user.detachAllHeldLeashes(null)) {
                world.playSoundFromEntity(null, user, SoundEvents.ITEM_LEAD_BREAK, SoundCategory.NEUTRAL, 1.0F, 1.0F);
            }

            ProjectileEntity.spawn(new FireworkRocketEntity(world, itemStack, user), serverWorld, itemStack);
            itemStack.decrementUnlessCreative(1, user);
            user.incrementStat(Stats.USED.getOrCreateStat(ModItems.CHARGED_FIREWORK_ROCKET));
        }

        cir.setReturnValue(ActionResult.SUCCESS);
    }
}
