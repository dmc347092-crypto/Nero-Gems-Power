package com.nero.nerogemspower;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;

public class GemEffects {

    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                // نفحص الإنفنتوري بدون الهوتبار
                for (int i = 9; i < 36; i++) {

                    var item = player.getInventory().getStack(i);

                    if (item.isOf(GemItems.RED_GEM)) {
                        apply(player, StatusEffects.REGENERATION);
                    }

                    if (item.isOf(GemItems.BLACK_GEM)) {
                        apply(player, StatusEffects.RESISTANCE);
                    }

                    if (item.isOf(GemItems.BLUE_GEM)) {
                        apply(player, StatusEffects.SPEED);
                    }

                    if (item.isOf(GemItems.GREEN_GEM)) {
                        apply(player, StatusEffects.SATURATION);
                    }

                    if (item.isOf(GemItems.YELLOW_GEM)) {
                        apply(player, StatusEffects.STRENGTH);
                    }
                }
            }
        });
    }

    private static void apply(ServerPlayerEntity player,
            net.minecraft.entity.effect.StatusEffect effect) {

        player.addStatusEffect(
            new StatusEffectInstance(
                effect,
                40,
                1,
                false,
                false,
                true
            )
        );
    }
}
