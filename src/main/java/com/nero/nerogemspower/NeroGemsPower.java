package com.nero.nerogemspower;

import net.fabricmc.api.ModInitializer;

public class NeroGemsPower implements ModInitializer {

    public static final String MOD_ID = "nerogemspower";

    @Override
    public void onInitialize() {
        GemItems.initialize();
        GemCreativeTab.initialize();
        GemEffects.initialize();
        GemPlayerColors.initialize();
        GemDropEffects.initialize();

        System.out.println("Nero Gems power loaded!");
    }
}
