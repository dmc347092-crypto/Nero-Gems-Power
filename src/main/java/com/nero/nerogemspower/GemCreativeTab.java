package com.nero.nerogemspower;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class GemCreativeTab {

    public static final ItemGroup NERO_GEMS = Registry.register(
        Registries.ITEM_GROUP,
        Identifier.of("nerogemspower", "nero_gems"),
        FabricItemGroup.builder()
            .icon(() -> new ItemStack(GemItems.RED_GEM))
            .displayName(Text.literal("Nero Gems"))
            .entries((context, entries) -> {
                entries.add(GemItems.RED_GEM);
                entries.add(GemItems.BLACK_GEM);
                entries.add(GemItems.BLUE_GEM);
                entries.add(GemItems.GREEN_GEM);
                entries.add(GemItems.YELLOW_GEM);
            })
            .build()
    );

    public static void initialize() {
    }
}
