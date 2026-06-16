package com.example.items;

import com.example.entities.ModEntities;
import net.minecraft.entity.SpawnReason;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class VoidVultureSpawnEgg extends Item {

    public VoidVultureSpawnEgg(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();

        if (!world.isClient()) {
            ServerWorld serverWorld = (ServerWorld) world;
            BlockPos targetPos = context.getBlockPos().offset(context.getSide());

            ModEntities.VOID_VULTURE.spawn(
                    serverWorld,
                    targetPos,
                    SpawnReason.SPAWN_ITEM_USE
            );

            if (context.getPlayer() != null && !context.getPlayer().getAbilities().creativeMode) {
                context.getStack().decrement(1);
            }
        }
        return ActionResult.SUCCESS;
    }
}
