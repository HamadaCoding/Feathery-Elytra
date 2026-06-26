package com.example;

import com.example.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(ModItemTags.ECHOING_GROVE_ELYTRA_REPAIRABLE).add(ModItems.VIBRATING_FEATHER);
        valueLookupBuilder(ModItemTags.ADVANCED_FEATHERY_ELYTRA_REPAIRABLE).add(ModItems.END_FEATHER);
        valueLookupBuilder(ModItemTags.FEATHERY_ELYTRA_REPAIRABLE).add(Items.FEATHER);
    }

    @Override
    public String getName() {
        return "Feathery Elytra Item Tags";
    }
}
