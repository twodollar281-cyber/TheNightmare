package com.thenightmare.event;

import com.thenightmare.TheNightmare;
import com.thenightmare.registry.ModEntities;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheNightmare.MODID)
public final class WatcherBiomeSpawns {
    private WatcherBiomeSpawns() {}

    @SubscribeEvent
    public static void addWatcherSpawn(BiomeLoadingEvent event) {
        // A rare hostile spawn in ordinary biomes; vanilla monster light checks still apply.
        event.getSpawns().addSpawn(
                MobCategory.MONSTER,
                new MobSpawnSettings.SpawnerData(ModEntities.WATCHER.get(), 5, 1, 1)
        );
    }
}
