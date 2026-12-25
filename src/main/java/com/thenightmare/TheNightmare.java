package com.thenightmare;

import com.thenightmare.registry.ModEntities;
import com.thenightmare.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TheNightmare.MODID)
public class TheNightmare {
    public static final String MODID = "thenightmare";

    public TheNightmare() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.register(modBus);
        ModItems.register(modBus);
    }
}
