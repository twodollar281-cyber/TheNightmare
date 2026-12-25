package com.thenightmare.entity.ai;

import com.thenightmare.entity.WatcherEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class WatcherStalkGoal extends Goal {
    private final WatcherEntity watcher;
    private ServerPlayer prey;

    public WatcherStalkGoal(WatcherEntity watcher) {
        this.watcher = watcher;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (!WatcherEntity.isNight(this.watcher.level())) return false;
        var candidate = this.watcher.level().getNearestPlayer(this.watcher, 30.0D);
        if (!(candidate instanceof ServerPlayer player)) return false;
        if (player.isCreative() || player.isSpectator() || !player.isAlive()) return false;
        this.prey = player;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        return this.prey != null && this.prey.isAlive()
                && !this.prey.isCreative() && !this.prey.isSpectator()
                && this.watcher.distanceToSqr(this.prey) < 900.0D
                && WatcherEntity.isNight(this.watcher.level());
    }

    @Override
    public void tick() {
        if (this.prey == null) return;
        this.watcher.getLookControl().setLookAt(this.prey, 25.0F, 25.0F);
        double distance = this.watcher.distanceToSqr(this.prey);

        if (distance > 144.0D) {
            this.watcher.getNavigation().moveTo(this.prey, 0.72D);
        } else {
            this.watcher.getNavigation().stop();
        }

        // It disappears when the player catches it watching them at close range.
        if (distance < 100.0D && this.watcher.canVanish()
                && this.prey.hasLineOfSight(this.watcher)) {
            this.watcher.vanishFrom(this.prey);
        }
    }

    @Override
    public void stop() {
        this.prey = null;
        this.watcher.getNavigation().stop();
    }
}
