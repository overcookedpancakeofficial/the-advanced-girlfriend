package net.jacob375.renderers;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Ellie;
import net.jacob375.models.EllieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class EllieRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<Ellie, R> {

    public EllieRenderer(EntityRendererProvider.Context context) {
        super(context, new EllieModel());
    }

    @Override
    public Identifier getTextureLocation(R renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/ellie.png");
    }
}
