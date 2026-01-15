package net.jacob375;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.jacob375.entities.Jenny;
import net.jacob375.screens.JennyModelScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;

public class ModNetworking {
    public ModNetworking() {
        initializeNetworking();
    }

    private void initializeNetworking() {
        ClientPlayNetworking.registerGlobalReceiver(ModPayloads.OpenScreenS2CPayload.ID, (payload, context) -> {
            ClientLevel world = context.client().level;
            if (world == null) return;

            Entity jenny = world.getEntity(payload.entityId());
            if (jenny instanceof Jenny) {
                context.client().setScreen(new JennyModelScreen(Component.literal("Jenny Services"), jenny));
            }
        });
    }
}
