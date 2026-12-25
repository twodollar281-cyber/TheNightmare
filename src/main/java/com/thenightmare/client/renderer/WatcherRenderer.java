package com.thenightmare.client.renderer;

import com.thenightmare.TheNightmare;
import com.thenightmare.client.ClientModelLayers;
import com.thenightmare.client.model.WatcherModel;
import com.thenightmare.entity.WatcherEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

// Dedicated renderer: this model layer and texture belong only to the Watcher.\npublic class WatcherRenderer extends MobRenderer<WatcherEntity, WatcherModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TheNightmare.MODID, "textures/entity/watcher.png");

    public WatcherRenderer(EntityRendererProvider.Context context) {
        super(context, new WatcherModel(context.bakeLayer(ClientModelLayers.WATCHER)), 0.38F);
    }

    @Override
    public ResourceLocation getTextureLocation(WatcherEntity entity) {
        return TEXTURE;
    }
}
