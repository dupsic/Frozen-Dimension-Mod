package com.example.datagen;

import com.example.block.ModBlocks;
import com.example.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

// Nodrošina paplašinājuma bloku izkrišanas tabulu ģenerēšanu.
public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {

    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }


    // Definē bloku un priekšmetu izkrišanas noteikumus.
    @Override
    public void generate() {

        // Nosaka blokus, kuri pēc iznīcināšanas izkrīt paši.
        dropSelf(ModBlocks.FROZEN_DIRT);
        dropSelf(ModBlocks.LIGHT_BLUE_STONE);
        dropSelf(ModBlocks.DARK_BLUE_STONE);
        dropSelf(ModBlocks.RAW_CRYONITE_BLOCK);
        dropSelf(ModBlocks.CRYONITE_BLOCK);

        // Nosaka sasalušās zāles bloka izkrišanu ar apburumu, pretējā gadījumā izkrīt sasalušās augsnes bloks.
        add(ModBlocks.FROZEN_GRASS, block -> createSingleItemTableWithSilkTouch(block, ModBlocks.FROZEN_DIRT));


        // Definē rūdu bloku izkrišanas noteikumus un iegūstamos resursus.
        add(ModBlocks.CRYONITE_ORE, createOreDrop(ModBlocks.CRYONITE_ORE, ModItems.RAW_CRYONITE));
        add(ModBlocks.FROZEN_COAL_ORE, createOreDrop(ModBlocks.FROZEN_COAL_ORE, ModItems.FROZEN_COAL));
        add(ModBlocks.FROZEN_COPPER_ORE, createCopperOreDrops(ModBlocks.FROZEN_COPPER_ORE));
        add(ModBlocks.FROZEN_DIAMOND_ORE, createOreDrop(ModBlocks.FROZEN_DIAMOND_ORE, Items.DIAMOND));
        add(ModBlocks.FROZEN_EMERALD_ORE, createOreDrop(ModBlocks.FROZEN_EMERALD_ORE, Items.EMERALD));
        add(ModBlocks.FROZEN_GOLD_ORE, createOreDrop(ModBlocks.FROZEN_GOLD_ORE, Items.RAW_GOLD));
        add(ModBlocks.FROZEN_IRON_ORE, createOreDrop(ModBlocks.FROZEN_IRON_ORE, Items.RAW_IRON));
        add(ModBlocks.FROZEN_LAPIS_ORE, createLapisOreDrops(ModBlocks.FROZEN_LAPIS_ORE));
        add(ModBlocks.FROZEN_REDSTONE_ORE, createRedstoneOreDrops(ModBlocks.FROZEN_REDSTONE_ORE));

        // Definē Icebloom koka bloku izkrišanu.
        dropSelf(ModBlocks.ICEBLOOM_WOOD);
        dropSelf(ModBlocks.ICEBLOOM_LOG);
        dropSelf(ModBlocks.STRIPPED_ICEBLOOM_LOG);
        dropSelf(ModBlocks.ICEBLOOM_PLANKS);
        dropSelf(ModBlocks.STRIPPED_ICEBLOOM_WOOD);

        // Nosaka Icebloom stādu izkrišanas iespējamību no lapu blokiem.
        add(ModBlocks.ICEBLOOM_LEAVES, block -> createLeavesDrops(block, ModBlocks.ICEBLOOM_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));

        // Definē Icebloom stāda un puķupodā ievietotā stāda izkrišanu.
        dropSelf(ModBlocks.ICEBLOOM_SAPLING);
        add(ModBlocks.POTTED_ICEBLOOM_SAPLING, block -> createPotFlowerItemTable(ModBlocks.ICEBLOOM_SAPLING));

        // Definē Willow koka bloku izkrišanu.
        dropSelf(ModBlocks.WILLOW_WOOD);
        dropSelf(ModBlocks.WILLOW_LOG);
        dropSelf(ModBlocks.STRIPPED_WILLOW_LOG);
        dropSelf(ModBlocks.WILLOW_PLANKS);
        dropSelf(ModBlocks.STRIPPED_WILLOW_WOOD);

        // Nosaka Willow stādu izkrišanas iespējamību no lapu blokiem.
        add(ModBlocks.WILLOW_LEAVES, block -> createLeavesDrops(block, ModBlocks.WILLOW_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));

        // Definē Willow stāda un puķupodā ievietotā stāda izkrišanu.
        dropSelf(ModBlocks.WILLOW_SAPLING);
        add(ModBlocks.POTTED_WILLOW_SAPLING, block -> createPotFlowerItemTable(ModBlocks.WILLOW_SAPLING));




        // Definē ziedu un puķupodos ievietoto ziedu izkrišanas noteikumus.
        dropSelf(ModBlocks.ICEBLOOM_FLOWER);
        add(ModBlocks.POTTED_ICEBLOOM_FLOWER, block -> createPotFlowerItemTable(ModBlocks.ICEBLOOM_FLOWER));

        dropSelf(ModBlocks.MAGIC_FLOWER);
        add(ModBlocks.POTTED_MAGIC_FLOWER, block -> createPotFlowerItemTable(ModBlocks.MAGIC_FLOWER));

        dropSelf(ModBlocks.WASTELAND_FLOWER);
        add(ModBlocks.POTTED_WASTELAND_FLOWER, block -> createPotFlowerItemTable(ModBlocks.WASTELAND_FLOWER));


    }
}


