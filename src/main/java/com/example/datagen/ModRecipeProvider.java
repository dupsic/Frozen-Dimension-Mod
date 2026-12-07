package com.example.datagen;

import com.example.block.ModBlocks;
import com.example.item.ModItems;
import com.example.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;


// Nodrošina paplašinājuma izgatavošanas un kausēšanas recepšu ģenerēšanu.
public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }


    // Izveido paplašinājuma recepšu ģenerētāju.
    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {

            // Definē paplašinājuma bloku un priekšmetu receptes.
            @Override
            public void buildRecipes() {


                // Definē Cryonite lietņa iegūšanas receptes parastajā un domnu krāsnī.
                oreSmelting(List.of(ModItems.RAW_CRYONITE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CRYONITE_INGOT, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModItems.RAW_CRYONITE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CRYONITE_INGOT, 0.25F, 100, "cryonite" );

                // Definē sasalušo rūdu kausēšanas receptes.
                oreSmelting(List.of(ModBlocks.FROZEN_COAL_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.FROZEN_COAL, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_COAL_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.FROZEN_COAL, 0.25F, 100, "cryonite" );

                oreSmelting(List.of(ModBlocks.FROZEN_COPPER_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_COPPER_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.25F, 100, "cryonite" );

                oreSmelting(List.of(ModBlocks.FROZEN_DIAMOND_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_DIAMOND_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 0.25F, 100, "cryonite" );

                oreSmelting(List.of(ModBlocks.FROZEN_EMERALD_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_EMERALD_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 0.25F, 100, "cryonite" );

                oreSmelting(List.of(ModBlocks.FROZEN_GOLD_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_GOLD_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 0.25F, 100, "cryonite" );

                oreSmelting(List.of(ModBlocks.FROZEN_IRON_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_IRON_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.25F, 100, "cryonite" );

                oreSmelting(List.of(ModBlocks.FROZEN_LAPIS_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_LAPIS_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0.25F, 100, "cryonite" );

                oreSmelting(List.of(ModBlocks.FROZEN_REDSTONE_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.25F, 200, "cryonite" );
                oreBlasting(List.of(ModBlocks.FROZEN_REDSTONE_ORE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.25F, 100, "cryonite" );


                // Definē sasalušās augsnes un akmens pārveidošanas receptes.
                oreSmelting(List.of(ModBlocks.FROZEN_DIRT), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Blocks.DIRT, 0.25f, 200, "frozen");
                oreBlasting(List.of(ModBlocks.FROZEN_DIRT), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Blocks.DIRT, 0.25f, 100, "frozen");

                oreSmelting(List.of(ModBlocks.LIGHT_BLUE_STONE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Blocks.STONE, 0.25f, 200, "frozen");
                oreBlasting(List.of(ModBlocks.LIGHT_BLUE_STONE), RecipeCategory.MISC, CookingBookCategory.BLOCKS, Blocks.STONE, 0.25f, 100, "frozen");

                // Definē Cryonite rīku un ieroču izgatavošanas receptes.
                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_PICKAXE)
                        .pattern("CCC")
                        .pattern(" S ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_pickaxe")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_SWORD)
                        .pattern(" C ")
                        .pattern(" C ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_sword")
                        .save(output);

                // Definē cirvja izgatavošanas recepti ar spoguļattēlā izvietotiem materiāliem.
                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_AXE)
                        .pattern("CC ")
                        .pattern("CS ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_axe")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_AXE)
                        .pattern(" CC")
                        .pattern(" SC")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_axe")
                        .save(output, "cryonite_axe_reversed");

                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_SHOVEL)
                        .pattern(" C ")
                        .pattern(" S ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_shovel")
                        .save(output);

                // Definē kapļa izgatavošanas recepti ar spoguļattēlā izvietotiem materiāliem.
                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_HOE)
                        .pattern(" CC")
                        .pattern(" S ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_hoe")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_HOE)
                        .pattern("CC ")
                        .pattern(" S ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_hoe")
                        .save(output, "cryonite_hoe_reversed");

                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_BOW)
                        .pattern(" CS")
                        .pattern("C S")
                        .pattern(" CS")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STRING)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_bow")
                        .save(output);


                // Definē Cryonite, Ember un Rift zižļu izgatavošanas receptes.
                shaped(RecipeCategory.TOOLS, ModItems.CRYONITE_STAFF)
                        .pattern("DCD")
                        .pattern(" F ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .define('F', ModBlocks.ICEBLOOM_FLOWER)
                        .define('D', Items.DIAMOND)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("cryonite_staff")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.EMBER_STAFF)
                        .pattern("BCB")
                        .pattern(" F ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .define('F', ModBlocks.MAGIC_FLOWER)
                        .define('B', Items.BLAZE_POWDER)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("ember_staff")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.RIFT_STAFF)
                        .pattern("ECE")
                        .pattern(" F ")
                        .pattern(" S ")
                        .define('C', ModItems.CRYONITE_INGOT)
                        .define('S', Items.STICK)
                        .define('F', ModBlocks.WASTELAND_FLOWER)
                        .define('E', Items.ENDER_PEARL)
                        .unlockedBy(getHasName(ModItems.CRYONITE_INGOT), has(ModItems.CRYONITE_INGOT))
                        .group("rift_staff")
                        .save(output);


                // Definē Cryonite resursu apvienošanu blokos un sadalīšanu atpakaļ priekšmetos.
                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.CRYONITE_INGOT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRYONITE_BLOCK);
                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.RAW_CRYONITE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_CRYONITE_BLOCK);

                // Definē Icebloom koksnes un dēļu izgatavošanas receptes.
                woodFromLogs(ModBlocks.ICEBLOOM_WOOD, ModBlocks.ICEBLOOM_LOG);
                woodFromLogs(ModBlocks.STRIPPED_ICEBLOOM_WOOD, ModBlocks.STRIPPED_ICEBLOOM_LOG);
                planksFromLogs(ModBlocks.ICEBLOOM_PLANKS, ModTags.Items.ICEBLOOM_LOGS, 4);


                // Definē Willow koksnes un dēļu izgatavošanas receptes.
                woodFromLogs(ModBlocks.WILLOW_WOOD, ModBlocks.WILLOW_LOG);
                woodFromLogs(ModBlocks.STRIPPED_WILLOW_WOOD, ModBlocks.STRIPPED_WILLOW_LOG);
                planksFromLogs(ModBlocks.WILLOW_PLANKS, ModTags.Items.WILLOW_LOGS, 4);

            }
        };
    };


    // Atgriež recepšu ģenerētāja nosaukumu.
    @Override
    public String getName() {
        return "Frozen Dimension Recipes";
    }
}
