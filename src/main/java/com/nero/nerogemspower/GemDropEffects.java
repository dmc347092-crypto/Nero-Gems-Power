package com.nero.nerogemspower;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.ItemEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;

public class GemDropEffects {

    public static void initialize() {
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            if (world.getTime() % 5 != 0) return;

            for (var player : world.getPlayers()) {
                var items = world.getEntitiesByClass(
                    ItemEntity.class,
                    player.getBoundingBox().expand(32),
                    item -> item.isAlive()
                );

                for (ItemEntity item : items) {
                    var stack = item.getStack();

                    if (stack.isOf(GemItems.RED_GEM)) {
                        world.spawnParticles(
                            ParticleTypes.FLAME,
                            item.getX(), item.getY() + 0.3, item.getZ(),
                            3, 0.15, 0.15, 0.15, 0.01
                        );
                    }

                    if (stack.isOf(GemItems.BLACK_GEM)) {
                        world.spawnParticles(
                            ParticleTypes.SMOKE,
                            item.getX(), item.getY() + 0.3, item.getZ(),
                            3, 0.15, 0.15, 0.15, 0.01
                        );
                    }

                    if (stack.isOf(GemItems.BLUE_GEM)) {
                        world.spawnParticles(
                            ParticleTypes.SOUL_FIRE_FLAME,
                            item.getX(), item.getY() + 0.3, item.getZ(),
                            3, 0.15, 0.15, 0.15, 0.01
                        );
                    }

                    if (stack.isOf(GemItems.GREEN_GEM)) {
                        world.spawnParticles(
                            ParticleTypes.HAPPY_VILLAGER,
                            item.getX(), item.getY() + 0.3, item.getZ(),
                            3, 0.15, 0.15, 0.15, 0.01
                        );
                    }

                    if (stack.isOf(GemItems.YELLOW_GEM)) {
                        world.spawnParticles(
                            ParticleTypes.WAX_ON,
                            item.getX(), item.getY() + 0.3, item.getZ(),
                            3, 0.15, 0.15, 0.15, 0.01
                        );
                    }
                }
            }
        });
    }
}
