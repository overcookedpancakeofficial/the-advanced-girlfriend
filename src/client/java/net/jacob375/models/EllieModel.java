package net.jacob375.models;

import org.jspecify.annotations.Nullable;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Ellie;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class EllieModel extends GeoModel<Ellie> {
    private Identifier ELLIE_NUDE = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/ellienude");
    private Identifier ELLIE_DRESSED = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID,
            "entity/elliedressed");

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        Integer model = renderState.getGeckolibData(Ellie.MODEL_TICKET);

        if (model != null && model == 1) {
            return ELLIE_NUDE;
        }

        return ELLIE_DRESSED;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/ellie.png");
    }

    @Override
    public Identifier getAnimationResource(Ellie animatable) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/ellie");
    }

    @Override
    public void addAdditionalStateData(Ellie animatable, @Nullable Object relatedObject, GeoRenderState renderState) {
        renderState.addGeckolibData(Ellie.MODEL_TICKET, animatable.getModelId());
    }
}
