package com.thenightmare.entity;

import com.thenightmare.entity.ai.WatcherStalkGoal;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class WatcherEntity extends Monster {
    private int vanishTicks;
    private int vanishCooldown;
    private int vanishCount;
    private int huntTicks;

    public WatcherEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
        this.xpReward = 12;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 38.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.29D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.45D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WatcherStalkGoal(this));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 0.55D));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.vanishCooldown > 0) this.vanishCooldown--;
        if (this.huntTicks > 0) this.huntTicks--;

        if (this.vanishTicks > 0) {
            this.vanishTicks--;
            if (this.vanishTicks == 0 && !this.level().isClientSide) {
                this.setInvisible(false);
                this.playSound(SoundEvents.ENDERMAN_TELEPORT, 0.75F, 0.75F);
            }
        }
    }

    public boolean canVanish() {
        return this.vanishCooldown <= 0 && !this.level().isClientSide && this.huntTicks <= 0;
    }

    public boolean isHunting() {
        return this.huntTicks > 0;
    }

    public boolean vanishFrom(ServerPlayer player) {
        if (!canVanish()) return false;

        double baseAngle = Math.toRadians(player.getYRot());
        for (int attempt = 0; attempt < 10; attempt++) {
            double angle = baseAngle + Math.PI + (this.random.nextDouble() - 0.5D) * 1.8D;
            double distance = 13.0D + this.random.nextDouble() * 8.0D;
            double x = player.getX() + Math.sin(angle) * distance;
            double z = player.getZ() + Math.cos(angle) * distance;

            if (this.randomTeleport(x, player.getY(), z, true)) {
                this.getNavigation().stop();
                this.setDeltaMovement(0.0D, 0.0D, 0.0D);
                this.setInvisible(true);
                this.vanishTicks = 24;
                this.vanishCooldown = 100;
                this.vanishCount++;
                // After repeatedly being spotted, it stops playing and begins a short hunt.
                if (this.vanishCount >= 2) {
                    this.vanishCount = 0;
                    this.huntTicks = 200;
                }
                this.playSound(SoundEvents.ENDERMAN_TELEPORT, 0.65F, 0.45F);
                return true;
            }
        }
        this.vanishCooldown = 30;
        return false;
    }

    public static boolean isNight(Level level) {
        long time = level.getDayTime() % 24000L;
        return time >= 13000L && time <= 23000L;
    }
}
