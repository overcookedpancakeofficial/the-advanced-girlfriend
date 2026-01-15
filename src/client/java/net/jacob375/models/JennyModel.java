package net.jacob375.models;

import org.jspecify.annotations.Nullable;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Jenny;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class JennyModel extends GeoModel<Jenny> {
    private Identifier JENNY_NUDE = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/jennynude");
    private Identifier JENNY_DRESSED = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/jennydressed");

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        Integer model = renderState.getGeckolibData(Jenny.MODEL_TICKET);

        if (model != null && model == 1) {
            return JENNY_NUDE;
        }

        return JENNY_DRESSED;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/jenny.png");
    }

    @Override
    public Identifier getAnimationResource(Jenny animatable) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/jenny");
    }

    @Override
    public void addAdditionalStateData(Jenny animatable, @Nullable Object relatedObject, GeoRenderState renderState) {
        renderState.addGeckolibData(Jenny.MODEL_TICKET, animatable.getModelId());
    }
}