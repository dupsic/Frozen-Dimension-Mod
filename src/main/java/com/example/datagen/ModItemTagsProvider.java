package com.example.datagen;

import com.example.block.ModBlocks;
import com.example.item.ModItems;
import com.example.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;


// Nodrošina paplašinājuma priekšmetu tagu ģenerēšanu.
public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }


    // Definē un papildina priekšmetu kategorijas.
    @Override
    protected void addTags(HolderLookup.Provider registries) {


        // Definē Icebloom koka stumbru un koka priekšmetu kategoriju.
        tag(ModTags.Items.ICEBLOOM_LOGS)
                .add(ModItems.getRK(ModBlocks.ICEBLOOM_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.ICEBLOOM_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_ICEBLOOM_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_ICEBLOOM_LOG.asItem()));

        // Definē Willow koka stumbru un koka priekšmetu kategoriju.
        tag(ModTags.Items.WILLOW_LOGS)
                .add(ModItems.getRK(ModBlocks.WILLOW_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.WILLOW_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_LOG.asItem()));


        // Papildina degošo koka stumbru kategoriju.
        tag(ItemTags.LOGS_THAT_BURN)
                .addTag(ModTags.Items.ICEBLOOM_LOGS)
                .addTag(ModTags.Items.WILLOW_LOGS);

        // Papildina dēļu priekšmetu kategoriju.
        tag(ItemTags.PLANKS)
                .add(ModItems.getRK(ModBlocks.ICEBLOOM_PLANKS.asItem()))
                .add(ModItems.getRK(ModBlocks.WILLOW_PLANKS.asItem()));

        // Papildina lapu priekšmetu kategoriju.
        tag(ItemTags.LEAVES)
                .add(ModItems.getRK(ModBlocks.ICEBLOOM_LEAVES.asItem()))
                .add(ModItems.getRK(ModBlocks.WILLOW_LEAVES.asItem()));

        // Papildina koku stādu priekšmetu kategoriju.
        tag(ItemTags.SAPLINGS)
                .add(ModItems.getRK(ModBlocks.ICEBLOOM_SAPLING.asItem()))
                .add(ModItems.getRK(ModBlocks.WILLOW_SAPLING.asItem()));

    }

}
