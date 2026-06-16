package com.example;

import com.example.entities.ModEntities;
import com.example.items.ModItems;
import com.example.renderer.VoidVultureRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class FeatheryElytra implements ModInitializer, ClientModInitializer {
	public static final String MOD_ID = "feathery-elytra";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModEntities.registerModEntities();
		ModLootTableModifiers.registerLootTableModifiers();
		LOGGER.info("Hello Fabric world!");
	}

	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.VOID_VULTURE, VoidVultureRenderer::new);
	}
}
