package com.darina.condommod;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record CondomPayload(int entityId, int ticks) implements CustomPacketPayload {
    public static final Type<CondomPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(CondomMod.MODID, "condom"));
    public static final StreamCodec<ByteBuf, CondomPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, CondomPayload::entityId,
            ByteBufCodecs.VAR_INT, CondomPayload::ticks,
            CondomPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
