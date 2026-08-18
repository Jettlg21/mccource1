package net.ty.mccource.util;

import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.ty.mccource.item.ModItemClass;

public class ModRegistries {
    public static void registerModStuffs() {
        registerFuels();
    }

    private static void registerFuels() {
        FuelRegistry registry = FuelRegistry.INSTANCE;

        registry.add(ModItemClass.PEAT_BRICK, 200);
    }

}
