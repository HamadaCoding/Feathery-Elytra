package com.example;

import java.util.concurrent.CompletableFuture;

import com.example.items.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.data.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

public class ModRecipeProvider extends FabricRecipeProvider {

	public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) {
		return new RecipeGenerator(registries, exporter) {
			@Override
			public void generate() {
				ShapedRecipeJsonBuilder.create(registries.getOrThrow(RegistryKeys.ITEM), RecipeCategory.COMBAT, ModItems.FEATHERY_ELYTRA)
					.pattern("FSF")
					.pattern("FSF")
					.input('F', Items.FEATHER)
					.input('S', Items.STICK)
					.criterion("has_feather", this.conditionsFromItem(Items.FEATHER))
					.criterion("has_stick", this.conditionsFromItem(Items.STICK))
					.offerTo(exporter);

				ShapelessRecipeJsonBuilder.create(registries.getOrThrow(RegistryKeys.ITEM), RecipeCategory.MISC, ModItems.CHARGED_FIREWORK_ROCKET)
					.input(Items.FIREWORK_ROCKET)
					.input(Items.REDSTONE)
					.input(Items.GLOWSTONE_DUST)
					.criterion("has_firework_rocket", this.conditionsFromItem(Items.FIREWORK_ROCKET))
					.criterion("has_redstone", this.conditionsFromItem(Items.REDSTONE))
					.criterion("has_glowstone_dust", this.conditionsFromItem(Items.GLOWSTONE_DUST))
					.offerTo(exporter);

				ShapedRecipeJsonBuilder.create(registries.getOrThrow(RegistryKeys.ITEM), RecipeCategory.COMBAT, ModItems.ADVANCED_FEATHERY_ELYTRA)
					.pattern("EBE")
					.pattern("EBE")
					.input('E', ModItems.END_FEATHER)
					.input('B', Items.BREEZE_ROD)
					.criterion("has_end_feather", this.conditionsFromItem(ModItems.END_FEATHER))
					.criterion("has_breeze_rod", this.conditionsFromItem(Items.BREEZE_ROD))
					.offerTo(exporter);

				CookingRecipeJsonBuilder.createSmelting(
					Ingredient.ofItems(ModItems.PYRE_WEAVER_ELYTRA_SHOCKED), 
					RecipeCategory.COMBAT,
					ModItems.PYRE_WEAVER_ELYTRA,
					1.5f,
					200
				)
					.criterion("has_pyre_weaver_elytra_shocked", this.conditionsFromItem(ModItems.PYRE_WEAVER_ELYTRA_SHOCKED))
					.offerTo(exporter);
			};
		};
	};

	@Override
	public String getName() {
		return "Feathery Elytra Recipes";
	}
}
