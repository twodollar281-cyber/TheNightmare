package com.thenightmare.client.renderer;

import com.thenightmare.TheNightmare;
import com.thenightmare.client.ClientModelLayers;
import com.thenightmare.client.model.MawModel;
import com.thenightmare.entity.MawEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MawRenderer extends MobRenderer<MawEntity, MawModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TheNightmare.MODID, "textures/entity/maw.png");

    public MawRenderer(EntityRendererProvider.Context context) {
        super(context, new MawModel(context.bakeLayer(ClientModelLayers.MAW)), 0.42F);
    }

    @Override
    public ResourceLocation getTextureLocation(MawEntity entity) {
        return TEXTURE;
    }
}
