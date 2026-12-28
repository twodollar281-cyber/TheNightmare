package com.thenightmare.client;

import com.thenightmare.TheNightmare;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public final class ClientModelLayers {
    public static final ModelLayerLocation WATCHER =
            new ModelLayerLocation(new ResourceLocation(TheNightmare.MODID, "watcher"), "main");
    public static final ModelLayerLocation MAW =
            new ModelLayerLocation(new ResourceLocation(TheNightmare.MODID, "maw"), "main");

    private ClientModelLayers() {}
}
