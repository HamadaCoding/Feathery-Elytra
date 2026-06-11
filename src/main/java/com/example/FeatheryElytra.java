package com.example;

import com.example.items.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class FeatheryElytra implements ModInitializer {
	public static final String MOD_ID = "feathery-elytra";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		LOGGER.info("Hello Fabric world!");

		AttackBlockCallback.EVENT.register((player, world, hand, pos, direction) -> {
				if (!world.isClient() && player instanceof ServerPlayerEntity serverPlayer) {
					AdvancementEntry advancement = serverPlayer.getEntityWorld().getServer()
						.getAdvancementLoader()
						.get(Identifier.of(FeatheryElytra.MOD_ID, "punch_a_block"));
					if (advancement != null) {
						serverPlayer.getAdvancementTracker().grantCriterion(advancement, "java_trigger");
					}
				}
				return ActionResult.PASS;
		});
	}
}