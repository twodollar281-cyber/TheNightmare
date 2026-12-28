package com.thenightmare.registry;

import com.thenightmare.TheNightmare;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = TheNightmare.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TheNightmare.MODID);

    public static final RegistryObject<Item> WATCHER_SPAWN_EGG = ITEMS.register("watcher_spawn_egg",
            () -> new SpawnEggItem(ModEntities.WATCHER.get(), 0x17151A, 0xD9A13B, new Item.Properties()));
    public static final RegistryObject<Item> MAW_SPAWN_EGG = ITEMS.register("maw_spawn_egg",
            () -> new SpawnEggItem(ModEntities.MAW.get(), 0x171019, 0xA6C85A, new Item.Properties()));

    private ModItems() {}

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }

    @SubscribeEvent
    public static void addSpawnEggToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(WATCHER_SPAWN_EGG);
            event.accept(MAW_SPAWN_EGG);
        }
    }
}
