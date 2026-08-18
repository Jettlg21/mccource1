package net.ty.mccource.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.ty.mccource.item.custom.MetalDetectorItem;
import net.minecraft.util.Identifier;
import net.ty.mccource.MCCourceMod;
import net.ty.mccource.block.ModBlocks;

public class ModItemClass {

    public static final Item Pink_Garnet = registerItem("pink_garnet",
            new Item(new FabricItemSettings()));
    public static final  Item RAW_PINK_GARNET = registerItem("raw_pink_garnet",
        new Item(new FabricItemSettings()));

    public static final  Item METAL_DETECTOR = registerItem("metal_detector",
        new MetalDetectorItem(new FabricItemSettings().maxDamage(256)));

    public static final  Item CAULIFLOWER = registerItem("cauliflower",
            new Item(new FabricItemSettings().food(ModFoodComponents.CAULIFLOWER)));
    public static final  Item PEAT_BRICK = registerItem("peat_brick",
            new Item(new FabricItemSettings()));
    public static final  Item BANANA = registerItem("banana",
            new Item(new FabricItemSettings().food(ModFoodComponents.BANANA)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(MCCourceMod.MOD_ID, name), item);
    }
    private static void itemGroupIngridients(FabricItemGroupEntries entries) {
        entries.add(Pink_Garnet);
        entries.add(RAW_PINK_GARNET);
        entries.add(ModBlocks.PINK_GARNET_BLOCK);
        entries.add(ModBlocks.RAW_PINK_GARNET_BLOCK);
    }


    public static void registerModItem() {


        MCCourceMod.LOGGER.info("registering items");
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItemClass::itemGroupIngridients);

    }


}
