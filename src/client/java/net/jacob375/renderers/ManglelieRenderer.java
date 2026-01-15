package net.jacob375.renderers;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Manglelie;
import net.jacob375.models.ManglelieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class ManglelieRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<Manglelie, R> {

    public ManglelieRenderer(EntityRendererProvider.Context context) {
        super(context, new ManglelieModel());
    }

    @Override
    public Identifier getTextureLocation(R renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/manglelie.png");
    }
}
