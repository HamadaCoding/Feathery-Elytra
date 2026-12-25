package com.example.items;

import com.example.FeatheryElytra;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.UnaryOperator;

public class ModDataComponentTypes {
  public static final ComponentType<Boolean> SHOCKED = register("shocked",
    builder -> builder.codec(Codec.BOOL).packetCodec(PacketCodecs.BOOLEAN));

  private static <T> ComponentType<T> register(String name, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
    return Registry.register(
      Registries.DATA_COMPONENT_TYPE,
      Identifier.of(FeatheryElytra.MOD_ID, name),
      builderOperator.apply(ComponentType.builder()).build()
    );
  }

  public static void registerDataComponentTypes() {
    FeatheryElytra.LOGGER.info("Registering data component types for " + FeatheryElytra.MOD_ID);
  }
}
