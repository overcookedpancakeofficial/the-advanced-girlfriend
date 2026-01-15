package net.jacob375.renderers;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Luna;
import net.jacob375.models.LunaModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class LunaRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<Luna, R> {

    public LunaRenderer(EntityRendererProvider.Context context) {
        super(context, new LunaModel());
    }

    @Override
    public Identifier getTextureLocation(R renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/luna.png");
    }
}
