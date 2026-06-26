package com.example.mixin;

import com.example.items.ModItems;
import com.example.util.EchoingGroveStealth;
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
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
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

        if (!itemStack.isOf(ModItems.CHARGED_FIREWORK_ROCKET)) {
            return;
        }

        if (user.isGliding()) {
            if (world instanceof ServerWorld serverWorld) {
                if (user.detachAllHeldLeashes(null)) {
                    world.playSoundFromEntity(null, user, SoundEvents.ITEM_LEAD_BREAK, SoundCategory.NEUTRAL, 1.0F, 1.0F);
                }
                ProjectileEntity.spawn(new FireworkRocketEntity(world, itemStack, user), serverWorld, itemStack);
                itemStack.decrementUnlessCreative(1, user);
                user.incrementStat(Stats.USED.getOrCreateStat(ModItems.CHARGED_FIREWORK_ROCKET));
            }
            cir.setReturnValue(ActionResult.SUCCESS);
        } else {
            Vec3d cameraPos = user.getCameraPosVec(1.0F);
            Vec3d rotation = user.getRotationVec(1.0F);
            Vec3d endPos = cameraPos.add(rotation.x * 5.0, rotation.y * 5.0, rotation.z * 5.0);

            BlockHitResult blockHitResult = world.raycast(new RaycastContext(
                    cameraPos, endPos,
                    RaycastContext.ShapeType.OUTLINE,
                    RaycastContext.FluidHandling.NONE,
                    user
            ));

            if (blockHitResult.getType() != HitResult.Type.BLOCK) {
                cir.setReturnValue(ActionResult.FAIL);
                return;
            }

            if (world instanceof ServerWorld serverWorld) {
                Vec3d hitPos = blockHitResult.getPos();
                double spawnX = hitPos.x;
                double spawnY = hitPos.y + 0.1;
                double spawnZ = hitPos.z;

                FireworkRocketEntity fireworkRocketEntity = new FireworkRocketEntity(world, user, spawnX, spawnY, spawnZ, itemStack);
                fireworkRocketEntity.setVelocity(0.0, 0.6, 0.0);

                serverWorld.spawnEntity(fireworkRocketEntity);
                if (!EchoingGroveStealth.isWearingEchoingGroveElytra(user)) {
                    world.playSoundFromEntity(null, user, SoundEvents.ENTITY_FIREWORK_ROCKET_LAUNCH, SoundCategory.PLAYERS, 1.0F, 1.0F);
                }

                itemStack.decrementUnlessCreative(1, user);
                user.incrementStat(Stats.USED.getOrCreateStat(ModItems.CHARGED_FIREWORK_ROCKET));
            }
            cir.setReturnValue(ActionResult.SUCCESS);
        }
    }
}
