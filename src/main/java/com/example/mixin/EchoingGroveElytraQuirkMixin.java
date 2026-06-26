package com.example.mixin;

import com.example.items.ModItems;
import com.example.util.ElytraQuirks;
import com.example.util.EchoingGroveStealth;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Unit;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.gen.structure.StructureKeys;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;

@Mixin(LivingEntity.class)
public abstract class EchoingGroveElytraQuirkMixin{
    @Unique
    private static final HashSet<UUID> echoingGroveStealthedPlayers = new HashSet<>();

    @Inject(method = "tick", at = @At("HEAD"))
    private void fullStealth(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (!entity.getEntityWorld().isClient() && entity instanceof ServerPlayerEntity player) {

            if (EchoingGroveStealth.isWearingEchoingGroveElytra(player)) {
                echoingGroveStealthedPlayers.add(player.getUuid());

                if (player.hasStatusEffect(StatusEffects.DARKNESS)) {
                    player.removeStatusEffect(StatusEffects.DARKNESS);
                }

                ServerWorld world = (ServerWorld) player.getEntityWorld();
                Box box = player.getBoundingBox().expand(32.0);

                for (Entity nearbyEntity : world.getOtherEntities(player, box)) {
                    if (nearbyEntity instanceof WardenEntity warden) {
                        warden.removeSuspect(player);
                        if (warden.getTarget() == player) {
                            warden.setTarget(null);
                        }
                        warden.getNavigation().stop();
                        warden.getBrain().forget(MemoryModuleType.DISTURBANCE_LOCATION);
                        warden.getBrain().forget(MemoryModuleType.ATTACK_TARGET);
                        warden.getBrain().forget(MemoryModuleType.ROAR_TARGET);
                        warden.getBrain().forget(MemoryModuleType.WALK_TARGET);
                        warden.getBrain().forget(MemoryModuleType.LOOK_TARGET);
                        warden.getBrain().forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
                        warden.getBrain().forget(MemoryModuleType.RECENT_PROJECTILE);
                        warden.getBrain().remember(MemoryModuleType.VIBRATION_COOLDOWN, Unit.INSTANCE, 2L);
                    }
                }
            } else if (echoingGroveStealthedPlayers.remove(player.getUuid())) {
                ServerWorld world = (ServerWorld) player.getEntityWorld();
                Box box = player.getBoundingBox().expand(32.0);
                for (Entity nearbyEntity : world.getOtherEntities(player, box)) {
                    if (nearbyEntity instanceof WardenEntity warden) {
                        warden.getBrain().forget(MemoryModuleType.VIBRATION_COOLDOWN);
                    }
                }
            }
        }
    }

    @Unique
    private static final HashMap<UUID, Long> sonicSonicBoomCooldowns = new HashMap<>();
    @Unique
    private static final long SONIC_SONIC_BOOM_COOLDOWN_NANOS = 30_000_000_000L;


    @Inject(method = "tick", at = @At("TAIL"))
    private void sonicSonicBoom(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (!entity.getEntityWorld().isClient() && entity instanceof ServerPlayerEntity player) {
            ItemStack chestItem = player.getEquippedStack(EquipmentSlot.CHEST);

            if (chestItem.isOf(ModItems.ECHOING_GROVE_ELYTRA)) {
                ServerWorld world = (ServerWorld) player.getEntityWorld();

                if (ElytraQuirks.shouldTriggerAndReset(player.getUuid())) {
                    long currentTime = System.nanoTime();
                    UUID playerUUID = player.getUuid();

                    if (sonicSonicBoomCooldowns.containsKey(playerUUID) && currentTime < sonicSonicBoomCooldowns.get(playerUUID)) {
                        long secondsLeft = Math.max(1L, (sonicSonicBoomCooldowns.get(playerUUID) - currentTime + 999_999_999L) / 1_000_000_000L);
                        player.sendMessage(Text.literal("The quirk is in cooldown wait " + secondsLeft + " seconds to activate again!"), true);
                        return;
                    }

                    Vec3d lookVec = player.getRotationVec(1.0F);
                    Vec3d startPos = player.getEyePos();

                    for (int i = 0; i < 20; ++i) {
                        Vec3d particlePos = startPos.add(lookVec.multiply(i));
                        world.spawnParticles(ParticleTypes.SONIC_BOOM, particlePos.x, particlePos.y, particlePos.z, 1, 0, 0, 0, 0);
                    }

                    Box attackBox = player.getBoundingBox().stretch(lookVec.multiply(20)).expand(2.0);

                    for (Entity target : world.getOtherEntities(player, attackBox)) {
                        if (target instanceof LivingEntity livingTarget) {
                            livingTarget.damage(world, world.getDamageSources().sonicBoom(player), (15.0F * 2));
                            livingTarget.takeKnockback(3.0, -lookVec.x, -lookVec.z);
                        }
                    }
                    world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_WARDEN_SONIC_BOOM, SoundCategory.PLAYERS, 3.0F, 1.0F);
                    sonicSonicBoomCooldowns.put(player.getUuid(), currentTime + SONIC_SONIC_BOOM_COOLDOWN_NANOS);
                }
            }
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void freshAirDependant(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (!entity.getEntityWorld().isClient() && entity.isGliding()) {
            ItemStack chestItem = entity.getEquippedStack(EquipmentSlot.CHEST);

            if (chestItem.isOf(ModItems.ECHOING_GROVE_ELYTRA)) {
                if (entity.getY() < 0 && entity instanceof ServerPlayerEntity player) {
                    ServerWorld serverWorld = player.getEntityWorld();
                    var structureRegistry = serverWorld.getRegistryManager().getOrThrow(RegistryKeys.STRUCTURE);
                    Structure ancientCity = structureRegistry.get(StructureKeys.ANCIENT_CITY);

                    boolean isInAncientCity = false;
                    if (ancientCity != null) {
                        isInAncientCity = serverWorld.getStructureAccessor().getStructureAt(player.getBlockPos(), ancientCity).hasChildren();
                    }

                    if (!isInAncientCity) {
                        if (entity.age % 20 == 0) {
                            chestItem.damage(1, player, EquipmentSlot.CHEST);
                        }
                    }
                }
            }
        }
    }

}
