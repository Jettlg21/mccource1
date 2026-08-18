package net.ty.mccource.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;
import net.ty.mccource.block.ModBlocks;
import net.ty.mccource.item.ModItemClass;
import net.ty.mccource.util.ModTags;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeGenerator extends FabricRecipeProvider {
    public ModRecipeGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItemClass.RAW_PINK_GARNET)
                .pattern("###")
                .pattern("#p#")
                .pattern("###")
                .input('#', Items.STONE)
                .input('p', ModItemClass.Pink_Garnet)
                .criterion(hasItem(ModItemClass.Pink_Garnet), conditionsFromItem(ModItemClass.Pink_Garnet))
                .criterion(hasItem(Items.STONE), conditionsFromItem(Items.STONE))
                .offerTo(exporter, new Identifier(getRecipeName(ModItemClass.RAW_PINK_GARNET)+"+"));


        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, ModItemClass.Pink_Garnet, RecipeCategory.MISC, ModBlocks.PINK_GARNET_BLOCK);


        offerSmelting(exporter, List.of(ModItemClass.RAW_PINK_GARNET, ModBlocks.PINK_GARNET_ORE, ModBlocks.DEEPSLATE_PINK_GARNET_ORE,
                ModBlocks.NETHER_PINK_GARNET_ORE, ModBlocks.END_STONE_PINK_GARNET_ORE), RecipeCategory.MISC, ModItemClass.Pink_Garnet,
                0.25f, 200, "pink_garnet");
        offerBlasting(exporter, List.of(ModItemClass.RAW_PINK_GARNET, ModBlocks.PINK_GARNET_ORE, ModBlocks.DEEPSLATE_PINK_GARNET_ORE,
                ModBlocks.NETHER_PINK_GARNET_ORE, ModBlocks.END_STONE_PINK_GARNET_ORE), RecipeCategory.MISC, ModItemClass.Pink_Garnet,
                0.25f, 200, "pink_garnet");
}
