package com.example;

import org.lwjgl.glfw.GLFW;

import com.example.entities.ModEntities;
import com.example.network.SonicSonicBoomPayload;
import com.example.renderer.VoidVultureRenderer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;

/**
 * FeatheryElytraClient
 */
public class FeatheryElytraClient implements ClientModInitializer {
  @Override
	@SuppressWarnings("deprecation")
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