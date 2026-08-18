package net.ty.mccource.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.ty.mccource.MCCourceMod;
import net.ty.mccource.block.ModBlocks;

public class ModItemGroup {

    public static final ItemGroup PINK_GARNET_GROUP = Registry.register(Registries.ITEM_GROUP,
            new Identifier(MCCourceMod.MOD_ID, "pink_garnet_group"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.pink_garnet_group"))
                    .icon(() -> new ItemStack(ModItemClass.Pink_Garnet)).entries((displayContext, entries) -> {
                        entries.add(ModItemClass.Pink_Garnet);
                        entries.add(ModItemClass.RAW_PINK_GARNET);
                        entries.add(ModItemClass.METAL_DETECTOR);
                        entries.add(ModItemClass.CAULIFLOWER);
                        entries.add(ModItemClass.PEAT_BRICK);
                        entries.add(ModItemClass.BANANA);

                        entries.add(ModBlocks.PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.RAW_PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.PINK_GARNET_ORE);
                        entries.add(ModBlocks.DEEPSLATE_PINK_GARNET_ORE);
                        entries.add(ModBlocks.NETHER_PINK_GARNET_ORE);
                        entries.add(ModBlocks.END_STONE_PINK_GARNET_ORE);
                        entries.add(ModBlocks.SOUND_BLOCK);


                    }).build());

    public static void registerItemGroups() {

    }
}
