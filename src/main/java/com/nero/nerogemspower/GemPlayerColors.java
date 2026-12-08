package com.nero.nerogemspower;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.item.Item;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Formatting;

public class GemPlayerColors {

    private static final Map<UUID, Item> LAST_GEM = new HashMap<>();
    private static final Map<UUID, Map<Item, Integer>> PREVIOUS_COUNTS = new HashMap<>();

    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                UUID uuid = player.getUuid();

                Map<Item, Integer> counts = new HashMap<>();

                Item[] gems = {
                    GemItems.RED_GEM,
                    GemItems.BLACK_GEM,
                    GemItems.BLUE_GEM,
                    GemItems.GREEN_GEM,
                    GemItems.YELLOW_GEM
                };

                for (Item gem : gems) {
                    counts.put(gem, 0);
                }

                for (int slot = 9; slot < 36; slot++) {
                    var stack = player.getInventory().getStack(slot);

                    for (Item gem : gems) {
                        if (stack.isOf(gem)) {
                            counts.put(gem, counts.get(gem) + stack.getCount());
                        }
                    }
                }

                Map<Item, Integer> previous =
                    PREVIOUS_COUNTS.getOrDefault(uuid, new HashMap<>());

                for (Item gem : gems) {
                    if (counts.get(gem) > previous.getOrDefault(gem, 0)) {
                        LAST_GEM.put(uuid, gem);
                    }
                }

                PREVIOUS_COUNTS.put(uuid, counts);

                Item activeGem = LAST_GEM.get(uuid);

                if (activeGem == null) {
                    clearColor(player);
                } else {
                    applyColor(player, activeGem);
                }
            }
        });
    }

    private static void applyColor(ServerPlayerEntity player, Item gem) {
        Formatting color;
        String teamName;

        if (gem == GemItems.RED_GEM) {
            color = Formatting.RED;
            teamName = "nero_red";
        } else if (gem == GemItems.BLACK_GEM) {
            color = Formatting.DARK_GRAY;
            teamName = "nero_black";
        } else if (gem == GemItems.BLUE_GEM) {
            color = Formatting.BLUE;
            teamName = "nero_blue";
        } else if (gem == GemItems.GREEN_GEM) {
            color = Formatting.GREEN;
            teamName = "nero_green";
        } else {
            color = Formatting.YELLOW;
            teamName = "nero_yellow";
        }

        Scoreboard scoreboard = player.getScoreboard();
        Team team = scoreboard.getTeam(teamName);

        if (team == null) {
            team = scoreboard.addTeam(teamName);
            team.setColor(color);
        }

        scoreboard.clearPlayerTeam(player.getNameForScoreboard());
        scoreboard.addPlayerToTeam(player.getNameForScoreboard(), team);
        player.setGlowing(true);
    }

    private static void clearColor(ServerPlayerEntity player) {
        player.getScoreboard().clearPlayerTeam(player.getNameForScoreboard());
        player.setGlowing(false);
    }
}
