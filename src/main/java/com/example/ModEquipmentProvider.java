package com.example;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ModEquipmentProvider implements DataProvider {
    private final DataOutput.PathResolver pathResolver;

    public ModEquipmentProvider(FabricDataOutput output) {
        this.pathResolver = output.getResolver(DataOutput.OutputType.RESOURCE_PACK, "equipment");
    }

    @Override
    public CompletableFuture<?> run(DataWriter writer) {
        Map<RegistryKey<EquipmentAsset>, EquipmentModel> equipmentAssets = new HashMap<>();
        configure(equipmentAssets);
        return DataProvider.writeAllToPath(writer, EquipmentModel.CODEC, pathResolver::resolveJson, equipmentAssets);
    }

    private void configure(Map<RegistryKey<EquipmentAsset>, EquipmentModel> equipmentAssets) {
        addWingModel(equipmentAssets, "feathery_elytra");
        addWingModel(equipmentAssets, "advanced_feathery_elytra");
    }

    private void addWingModel(Map<RegistryKey<EquipmentAsset>, EquipmentModel> equipmentAssets, String name) {
        RegistryKey<EquipmentAsset> assetKey = RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(FeatheryElytra.MOD_ID, name));

        EquipmentModel model = EquipmentModel.builder()
            .addLayers(
                EquipmentModel.LayerType.WINGS,
                new EquipmentModel.Layer(Identifier.of(FeatheryElytra.MOD_ID, name))
            )
            .build();

        equipmentAssets.put(assetKey, model);
    }

    @Override
    public String getName() {
        return "Equipment Assets";
    }
}
