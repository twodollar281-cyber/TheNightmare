package com.thenightmare.client;

import com.thenightmare.TheNightmare;
import com.thenightmare.client.model.MawModel;
import com.thenightmare.client.model.WatcherModel;
import com.thenightmare.client.renderer.MawRenderer;
import com.thenightmare.client.renderer.WatcherRenderer;
import com.thenightmare.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheNightmare.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ClientModelLayers.WATCHER, WatcherModel::createBodyLayer);
        event.registerLayerDefinition(ClientModelLayers.MAW, MawModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.WATCHER.get(), WatcherRenderer::new);
        event.registerEntityRenderer(ModEntities.MAW.get(), MawRenderer::new);
    }
}
