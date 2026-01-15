package net.jacob375;

import net.fabricmc.api.ClientModInitializer;
import net.jacob375.renderers.EllieRenderer;
import net.jacob375.renderers.JennyRenderer;
import net.jacob375.renderers.LunaRenderer;
import net.jacob375.renderers.ManglelieRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TheAdvancedGirlfriendClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRenderers.register(ModEntities.JENNY, JennyRenderer::new);
		EntityRenderers.register(ModEntities.ELLIE, EllieRenderer::new);
		EntityRenderers.register(ModEntities.MANGLELIE, ManglelieRenderer::new);
		EntityRenderers.register(ModEntities.LUNA, LunaRenderer::new);
		new ModNetworking();
	}
}