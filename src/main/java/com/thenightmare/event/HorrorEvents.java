package com.thenightmare.event;

import com.thenightmare.TheNightmare;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheNightmare.MODID)
public final class HorrorEvents {
    private HorrorEvents() {}

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) {
            return;
        }
        if (!player.level().isNight() || player.isSpectator()) {
            return;
        }
        // Rare server-side sound cue; works in singleplayer and multiplayer.
        if (player.getRandom().nextInt(2400) == 0) {
            int angle = player.getRandom().nextInt(360);
            double radians = Math.toRadians(angle);
            int distance = 10 + player.getRandom().nextInt(7);
            BlockPos soundPos = BlockPos.containing(
                player.getX() + Math.cos(radians) * distance,
                player.getY(),
                player.getZ() + Math.sin(radians) * distance
            );
            float pitch = 0.65F + player.getRandom().nextFloat() * 0.25F;
            player.level().playSound(null, soundPos, SoundEvents.AMBIENT_CAVE.value(), SoundSource.AMBIENT, 0.8F, pitch);
        }
    }
}
