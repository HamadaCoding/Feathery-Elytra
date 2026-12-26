package com.example;

import com.example.entities.ModEntities;
import com.example.items.ModDataComponentTypes;
import com.example.items.ModItems;
//import com.example.network.AeroShockAnimationPayload;
import com.example.network.SonicSonicBoomPayload;
import com.example.recipe.ShockedElytraSmeltingRecipe;
import com.example.util.ElytraQuirks;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SmeltingRecipe;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class FeatheryElytra implements ModInitializer {
	public static final String MOD_ID = "feathery-elytra";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static RecipeSerializer<SmeltingRecipe> SHOCKED_SMELTING;


	@Override
	public void onInitialize() {
		ModDataComponentTypes.registerDataComponentTypes();
		ModItems.registerModItems();
		ModEntities.registerModEntities();
		ModLootTableModifiers.registerLootTableModifiers();
		LOGGER.info("Hello Fabric world!");

		if (Registries.RECIPE_SERIALIZER.getId(ShockedElytraSmeltingRecipe.serializer) == null) {
			Identifier id = Identifier.of(MOD_ID, "shocked_elytra_smelting");
			SHOCKED_SMELTING = Registry.register(
				Registries.RECIPE_SERIALIZER,
				id,
				new SmeltingRecipe.Serializer<>(ShockedElytraSmeltingRecipe::new, 200)
			);
			ShockedElytraSmeltingRecipe.serializer = SHOCKED_SMELTING;
		}

		PayloadTypeRegistry.playC2S().register(SonicSonicBoomPayload.ID, SonicSonicBoomPayload.CODEC);
//		PayloadTypeRegistry.playS2C().register(AeroShockAnimationPayload.ID, AeroShockAnimationPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(SonicSonicBoomPayload.ID, (payload, context) -> {
			context.server().execute(() -> {
				ServerPlayerEntity player = context.player();
				ElytraQuirks.sonicSonicBoom(player.getUuid());
			});
		});
	}
}
