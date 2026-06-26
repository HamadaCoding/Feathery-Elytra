package com.example.network;

import com.example.FeatheryElytra;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record AeroShockAnimationPayload(int entityId) implements CustomPayload {
    public static final CustomPayload.Id<AeroShockAnimationPayload> ID = new CustomPayload.Id<>(Identifier.of(FeatheryElytra.MOD_ID, "aero_shock_animation"));

    public static final PacketCodec<PacketByteBuf, AeroShockAnimationPayload> CODEC = PacketCodec.tuple(
        PacketCodecs.VAR_INT,
        AeroShockAnimationPayload::entityId,
        AeroShockAnimationPayload::new
    );

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
