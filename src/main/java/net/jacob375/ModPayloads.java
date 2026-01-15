package net.jacob375;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public class ModPayloads {
    public ModPayloads() {
        registerPayloads();
    }

    private static void registerPayloads() {
        PayloadTypeRegistry.playS2C().register(ModPayloads.OpenScreenS2CPayload.ID, ModPayloads.OpenScreenS2CPayload.CODEC);
    }

    public record OpenScreenS2CPayload(int entityId) implements CustomPacketPayload {
        public static final Identifier OPEN_SCREEN_PAYLOAD_ID = Identifier
                .fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "open_screen");
        public static final CustomPacketPayload.Type<OpenScreenS2CPayload> ID = new CustomPacketPayload.Type<>(
                OPEN_SCREEN_PAYLOAD_ID);
        public static final StreamCodec<RegistryFriendlyByteBuf, OpenScreenS2CPayload> CODEC = StreamCodec
                .composite(ByteBufCodecs.INT, OpenScreenS2CPayload::entityId, OpenScreenS2CPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return ID;
        }
    }
}
