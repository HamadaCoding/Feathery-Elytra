package com.example.entities;

import com.example.items.ModItems;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.PhantomEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class VoidVultureEntity extends PhantomEntity {

    public VoidVultureEntity(EntityType<? extends PhantomEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 10;
        this.setPhantomSize(3);
        this.calculateDimensions();
    }

    public static DefaultAttributeContainer.Builder createVoidVultureAttributes() {
        return PhantomEntity.createMobAttributes()
            .add(EntityAttributes.MAX_HEALTH, 30.0)
            .add(EntityAttributes.ATTACK_DAMAGE, 6.0);
    }

    @Override
    public int getPhantomSize() {
        return 3;
    }

    @Override
    public EntityDimensions getBaseDimensions(EntityPose pose) {
        return super.getBaseDimensions(pose).scaled(2.5f);
    }

    @Override
    public void onDeath(DamageSource damageSource) {
        super.onDeath(damageSource);

        if (!this.getEntityWorld().isClient()) {

            float endFeatherDropChance = 0.2F;

            if (this.random.nextFloat() <= endFeatherDropChance) {
                ItemStack endFeatherStack = new ItemStack(ModItems.END_FEATHER);

                ItemEntity itemEntity = new ItemEntity(
                        this.getEntityWorld(),
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        endFeatherStack
                );
                this.getEntityWorld().spawnEntity(itemEntity);
            }

            float pulseCrystalDropChance = 0.05F;

            if (this.random.nextFloat() <= pulseCrystalDropChance) {
                ItemStack pulseCrystalStack = new ItemStack(ModItems.PULSE_CRYSTAL);

                ItemEntity itemEntity = new ItemEntity(
                        this.getEntityWorld(),
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        pulseCrystalStack
                );
                this.getEntityWorld().spawnEntity(itemEntity);
            }
        }
    }
}
