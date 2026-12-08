package com.nero.nerogemspower;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class GemItems {

    public static final Item RED_GEM = register("gem_red");
    public static final Item BLACK_GEM = register("gem_black");
    public static final Item BLUE_GEM = register("gem_blue");
    public static final Item GREEN_GEM = register("gem_green");
    public static final Item YELLOW_GEM = register("gem_yellow");

    private static Item register(String name) {
        Identifier id = Identifier.of("nerogemspower", name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);

        return Registry.register(
            Registries.ITEM,
            key,
            new Item(new Item.Settings().registryKey(key))
        );
    }

    public static void initialize() {
    }
}
