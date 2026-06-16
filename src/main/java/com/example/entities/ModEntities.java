package com.example.entities;

import com.example.FeatheryElytra;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;


public class ModEntities {

    public static final EntityType<VoidVultureEntity> VOID_VULTURE = registerEntity("void_vulture",
        EntityType.Builder.create(VoidVultureEntity::new, SpawnGroup.MONSTER).dimensions(0.9f, 0.5f)
    );

    private static <T extends MobEntity> EntityType<T> registerEntity(String name, EntityType.Builder<T> builder) {
        Identifier id = Identifier.of(FeatheryElytra.MOD_ID, name);
        RegistryKey<EntityType<?>> key = RegistryKey.of(Registries.ENTITY_TYPE.getKey(), id);
        return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerModEntities() {
        FeatheryElytra.LOGGER.info("Registering Mod Entities for " + FeatheryElytra.MOD_ID);
        FabricDefaultAttributeRegistry.register(VOID_VULTURE, VoidVultureEntity.createVoidVultureAttributes());

        BiomeModifications.addSpawn(
            BiomeSelectors.includeByKey(BiomeKeys.END_BARRENS, BiomeKeys.END_HIGHLANDS, BiomeKeys.END_MIDLANDS),
            SpawnGroup.MONSTER,
            VOID_VULTURE,
            25,
            1,
            3
        );

        SpawnRestriction.register(
            VOID_VULTURE,
            SpawnLocationTypes.ON_GROUND,
            Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
            HostileEntity::canSpawnInDark
        );
    }
}
