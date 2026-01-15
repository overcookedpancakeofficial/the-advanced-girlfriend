package net.jacob375.renderers;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Jenny;
import net.jacob375.models.JennyModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class JennyRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<Jenny, R> {

    public JennyRenderer(EntityRendererProvider.Context context) {
        super(context, new JennyModel());
    }

    @Override
    public Identifier getTextureLocation(R renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/jenny.png");
    }
}
