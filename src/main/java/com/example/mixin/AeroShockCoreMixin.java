package com.example.mixin;

import com.example.items.ModItems;
//import com.example.network.AeroShockAnimationPayload;
import com.example.util.EchoingGroveStealth;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import java.util.function.Predicate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(PlayerEntity.class)
public class AeroShockCoreMixin {
    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void onAeroShockDamage(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;

        if (source.isOf(DamageTypes.FLY_INTO_WALL) || source.isOf(DamageTypes.FALL)) {

            ItemStack coreStack = ItemStack.EMPTY;
            for (int i = 0; i < player.getInventory().size(); i++) {
                ItemStack stack = player.getInventory().getStack(i);
                if (stack.isOf(ModItems.AERO_SHOCK_CORE)) {
                    coreStack = stack;
                    break;
                }
            }

            if (!coreStack.isEmpty()) {
                cir.setReturnValue(false);

                float shockwaveRadius = Math.min(3.0f + (amount / 4.0f), 7.0f);
                if (EchoingGroveStealth.isWearingEchoingGroveElytra(player)) {
                    EchoingGroveStealth.silenceZone(world, player.getBlockPos(), shockwaveRadius + 2.0, 8L);
                }

//                AeroShockAnimationPayload payload = new AeroShockAnimationPayload(player.getId());
//                ServerPlayNetworking.send((ServerPlayerEntity) player, payload);
//                for (ServerPlayerEntity trackingPlayer : PlayerLookup.tracking(player)) {
//                    ServerPlayNetworking.send(trackingPlayer, payload);
//                }

                world.spawnParticles(ParticleTypes.EXPLOSION_EMITTER, player.getX(), player.getY(), player.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_WIND_CHARGE_THROW, SoundCategory.PLAYERS, 2.0F, 0.5F);
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.PLAYERS, 1.0F, 1.2F);

                Box searchBox = player.getBoundingBox().expand(shockwaveRadius);
                List<LivingEntity> targets = world.getEntitiesByClass(LivingEntity.class, searchBox,
                    new Predicate<LivingEntity>() {
                        @Override
                        public boolean test(LivingEntity entity) {
                            return entity != player && entity.isAlive();
                        }
                    }
                );

                for (LivingEntity target : targets) {
                    target.damage(world, world.getDamageSources().explosion(player, player), amount * 1.5f);

                    double dX = target.getX() - player.getX();
                    double dZ = target.getZ() - player.getZ();
                    target.takeKnockback(1.5, -dX, -dZ);
                }

                if (player.isCreative()) return;

                coreStack.damage(1, (ServerWorld) world, null, item -> {
                    player.playSound(SoundEvents.ITEM_LEAD_BREAK, 1.0f, 1.0f);
                });
            }
        }
    }
}
