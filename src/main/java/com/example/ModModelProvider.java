package com.example;

import com.example.items.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.*;
public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.ADVANCED_FEATHERY_ELYTRA, Models.GENERATED);
        itemModelGenerator.register(ModItems.FEATHERY_ELYTRA, Models.GENERATED);
        itemModelGenerator.register(ModItems.CHARGED_FIREWORK_ROCKET, Models.GENERATED);
        itemModelGenerator.register(ModItems.END_FEATHER, Models.GENERATED);
    }
}
