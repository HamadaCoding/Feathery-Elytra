package com.example.network;

import com.example.FeatheryElytra;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record SonicSonicBoomPayload() implements CustomPayload {
    public static final CustomPayload.Id<SonicSonicBoomPayload> ID = new CustomPayload.Id<>(Identifier.of(FeatheryElytra.MOD_ID, "sonic_sonic_boom"));

    public static final PacketCodec<PacketByteBuf, SonicSonicBoomPayload> CODEC = PacketCodec.unit(new SonicSonicBoomPayload());

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
