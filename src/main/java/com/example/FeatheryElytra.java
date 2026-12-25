package com.example;

import com.example.entities.ModEntities;
import com.example.items.ModDataComponentTypes;
import com.example.items.ModItems;
//import com.example.network.AeroShockAnimationPayload;
import com.example.network.SonicSonicBoomPayload;
import com.example.renderer.VoidVultureRenderer;
import com.example.util.ElytraQuirks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class FeatheryElytra implements ModInitializer, ClientModInitializer {
	public static final String MOD_ID = "feathery-elytra";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModDataComponentTypes.registerDataComponentTypes();
		ModItems.registerModItems();
		ModEntities.registerModEntities();
		ModLootTableModifiers.registerLootTableModifiers();
		LOGGER.info("Hello Fabric world!");

		PayloadTypeRegistry.playC2S().register(SonicSonicBoomPayload.ID, SonicSonicBoomPayload.CODEC);
//		PayloadTypeRegistry.playS2C().register(AeroShockAnimationPayload.ID, AeroShockAnimationPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(SonicSonicBoomPayload.ID, (payload, context) -> {
			context.server().execute(() -> {
				ServerPlayerEntity player = context.player();
				ElytraQuirks.sonicSonicBoom(player.getUuid());
			});
		});
	}

	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.VOID_VULTURE, VoidVultureRenderer::new);
//		ClientPlayNetworking.registerGlobalReceiver(AeroShockAnimationPayload.ID, (payload, context) -> {
//			context.client().execute(() -> AeroShockManager.start(payload.entityId()));
//		});

		KeyBinding sonicSonicBoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.feathery-elytra.elytra_quirk",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_G,
				KeyBinding.Category.create(Identifier.of(FeatheryElytra.MOD_ID + ":quirks"))
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
//			AeroShockManager.tick();
			while (sonicSonicBoomKey.wasPressed()) {
				if (client.player != null) {
					ClientPlayNetworking.send(new SonicSonicBoomPayload());
				}
			}
		});
	}
}
