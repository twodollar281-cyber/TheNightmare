package com.thenightmare.registry;

import com.thenightmare.TheNightmare;
import com.thenightmare.entity.MawEntity;
import com.thenightmare.entity.WatcherEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = TheNightmare.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TheNightmare.MODID);

    public static final RegistryObject<EntityType<WatcherEntity>> WATCHER =
            ENTITY_TYPES.register("watcher", () -> EntityType.Builder
                    .of(WatcherEntity::new, MobCategory.MONSTER)
                    .sized(0.72F, 2.85F).clientTrackingRange(12).updateInterval(2).build("watcher"));

    public static final RegistryObject<EntityType<MawEntity>> MAW =
            ENTITY_TYPES.register("maw", () -> EntityType.Builder
                    .of(MawEntity::new, MobCategory.MONSTER)
                    .sized(1.35F, 0.95F).clientTrackingRange(10).updateInterval(2).build("maw"));

    private ModEntities() {}

    public static void register(IEventBus modBus) {
        ENTITY_TYPES.register(modBus);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(WATCHER.get(), WatcherEntity.createAttributes().build());
        event.put(MAW.get(), MawEntity.createAttributes().build());
    }
}
