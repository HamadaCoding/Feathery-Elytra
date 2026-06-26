package com.example.util;

import com.example.items.ModItems;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public final class EchoingGroveStealth {
    private static final HashMap<RegistryKey<World>, List<SilencedZone>> silencedZones = new HashMap<>();

    private EchoingGroveStealth() {
    }

    public static boolean isWearingEchoingGroveElytra(LivingEntity entity) {
        ItemStack chestItem = entity.getEquippedStack(EquipmentSlot.CHEST);
        return chestItem.isOf(ModItems.ECHOING_GROVE_ELYTRA);
    }

    public static boolean isStealthedPlayer(@Nullable Object entity) {
        return entity instanceof ServerPlayerEntity player && isWearingEchoingGroveElytra(player);
    }

    public static boolean hasStealthedSource(GameEvent.Emitter emitter) {
        if (emitter == null) {
            return false;
        }

        Entity source = emitter.sourceEntity();
        if (isStealthedPlayer(source)) {
            return true;
        }

        if (source instanceof ProjectileEntity projectile) {
            return isStealthedPlayer(projectile.getOwner());
        }

        return false;
    }

    public static void silenceZone(ServerWorld world, BlockPos center, double radius, long ticks) {
        silencedZones.computeIfAbsent(world.getRegistryKey(), key -> new ArrayList<>())
            .add(new SilencedZone(center.toImmutable(), radius * radius, world.getTime() + ticks));
    }

    public static boolean shouldSilenceAt(ServerWorld world, BlockPos pos) {
        List<SilencedZone> zones = silencedZones.get(world.getRegistryKey());
        if (zones == null) {
            return false;
        }

        boolean silenced = false;
        Iterator<SilencedZone> iterator = zones.iterator();
        while (iterator.hasNext()) {
            SilencedZone zone = iterator.next();
            if (world.getTime() > zone.untilTick()) {
                iterator.remove();
                continue;
            }

            if (zone.center().getSquaredDistance(pos) <= zone.radiusSquared()) {
                silenced = true;
            }
        }

        if (zones.isEmpty()) {
            silencedZones.remove(world.getRegistryKey());
        }

        return silenced;
    }

    private record SilencedZone(BlockPos center, double radiusSquared, long untilTick) {
    }
}
