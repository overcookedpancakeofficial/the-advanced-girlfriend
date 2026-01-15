package net.jacob375.models;

import org.jspecify.annotations.Nullable;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Luna;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class LunaModel extends GeoModel<Luna> {
    private Identifier LUNA_NUDE = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/lunanude");
    private Identifier LUNA_DRESSED = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID,
            "entity/lunadressed");

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        Integer model = renderState.getGeckolibData(Luna.MODEL_TICKET);

        if (model != null && model == 1) {
            return LUNA_NUDE;
        }

        return LUNA_DRESSED;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/luna.png");
    }

    @Override
    public Identifier getAnimationResource(Luna animatable) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/luna");
    }

    @Override
    public void addAdditionalStateData(Luna animatable, @Nullable Object relatedObject, GeoRenderState renderState) {
        renderState.addGeckolibData(Luna.MODEL_TICKET, animatable.getModelId());
    }
}