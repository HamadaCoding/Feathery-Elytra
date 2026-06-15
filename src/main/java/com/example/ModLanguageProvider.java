package com.example;

import com.example.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {
    public ModLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.ADVANCED_FEATHERY_ELYTRA, "Advanced Feathery Elytra");
        translationBuilder.add(ModItems.FEATHERY_ELYTRA, "Feathery Elytra");
        translationBuilder.add(ModItems.CHARGED_FIREWORK_ROCKET, "Charged Firework Rocket");
        translationBuilder.add(ModItems.END_FEATHER, "End Feather");
    }
}
