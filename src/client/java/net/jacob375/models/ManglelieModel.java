package net.jacob375.models;

import org.jspecify.annotations.Nullable;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.entities.Luna;
import net.jacob375.entities.Manglelie;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class ManglelieModel extends GeoModel<Manglelie> {
    private Identifier MANGLELIE_NUDE = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID,
            "entity/manglelienude");
    private Identifier MANGLELIE_DRESSED = Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID,
            "entity/mangleliedressed");

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        Integer model = renderState.getGeckolibData(Luna.MODEL_TICKET);

        if (model != null && model == 1) {
            return MANGLELIE_NUDE;
        }

        return MANGLELIE_DRESSED;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "textures/entity/manglelie.png");
    }

    @Override
    public Identifier getAnimationResource(Manglelie animatable) {
        return Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "entity/manglelie");
    }

    @Override
    public void addAdditionalStateData(Manglelie animatable, @Nullable Object relatedObject,
            GeoRenderState renderState) {
        renderState.addGeckolibData(Luna.MODEL_TICKET, animatable.getModelId());
    }
}