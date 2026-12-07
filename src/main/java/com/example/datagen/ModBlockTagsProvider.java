package com.example.datagen;

import com.example.block.ModBlocks;
import com.example.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

// Nodrošina paplašinājuma bloku tagu ģenerēšanu.
public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider{
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    // Definē un papildina bloku kategorijas.
    @Override
    protected void addTags(HolderLookup.Provider registries) {

        // Papildina ar cērti iegūstamo bloku kategoriju.
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.CRYONITE_ORE))
                .add(ModBlocks.getRK(ModBlocks.DARK_BLUE_STONE))
                .add(ModBlocks.getRK(ModBlocks.LIGHT_BLUE_STONE))
                .add(ModBlocks.getRK(ModBlocks.RAW_CRYONITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_COPPER_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_COAL_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_DIAMOND_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_EMERALD_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_GOLD_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_IRON_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_LAPIS_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_REDSTONE_ORE))
                .add(ModBlocks.getRK(ModBlocks.CRYONITE_BLOCK));

        // Nosaka blokus, kuru ieguvei nepieciešams vismaz dzelzs līmeņa rīks
        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.CRYONITE_ORE))
                .add(ModBlocks.getRK(ModBlocks.DARK_BLUE_STONE))
                .add(ModBlocks.getRK(ModBlocks.LIGHT_BLUE_STONE))
                .add(ModBlocks.getRK(ModBlocks.RAW_CRYONITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_DIAMOND_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_REDSTONE_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_GOLD_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_EMERALD_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_LAPIS_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_COPPER_ORE))
                .add(ModBlocks.getRK(ModBlocks.CRYONITE_BLOCK));

        // Nosaka blokus, kuru ieguvei nepieciešams vismaz akmens līmeņa rīks.
        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.getRK(ModBlocks.FROZEN_COAL_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_IRON_ORE));

        // Papildina ar lāpstu rokamo bloku kategoriju
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.getRK(ModBlocks.FROZEN_DIRT))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_GRASS));


        // Definē Cryonite ieguvei paredzēto bloku kategoriju.
        tag(ModTags.Blocks.CRYONITE_MINEABLE)
                .add(ModBlocks.getRK(ModBlocks.CRYONITE_ORE));



        // Definē Icebloom koka stumbru un koksnes bloku kategoriju.
        tag(ModTags.Blocks.ICEBLOOM_LOGS)
                .add(ModBlocks.getRK(ModBlocks.ICEBLOOM_LOG))
                .add(ModBlocks.getRK(ModBlocks.ICEBLOOM_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_ICEBLOOM_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_ICEBLOOM_LOG));

        // Definē Willow koka stumbru un koksnes bloku kategoriju.
        tag(ModTags.Blocks.WILLOW_LOGS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LOG))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_WILLOW_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_WILLOW_LOG));

        // Papildina standarta koka stumbra bloku kategoriju.
        tag(BlockTags.LOGS)
                .addTag(ModTags.Blocks.ICEBLOOM_LOGS)
                .addTag(ModTags.Blocks.WILLOW_LOGS);


        // Papildina dēļu bloku kategoriju
        tag(BlockTags.PLANKS)
                .add(ModBlocks.getRK(ModBlocks.ICEBLOOM_PLANKS))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_PLANKS));

        // Papildina lapu bloku kategoriju.
        tag(BlockTags.LEAVES)
                .add(ModBlocks.getRK(ModBlocks.ICEBLOOM_LEAVES))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LEAVES));

        // Papildina puķupodu bloku kategoriju.
        tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.getRK(ModBlocks.POTTED_ICEBLOOM_SAPLING))
                .add(ModBlocks.getRK(ModBlocks.POTTED_WILLOW_SAPLING))
                .add(ModBlocks.getRK(ModBlocks.POTTED_ICEBLOOM_FLOWER))
                .add(ModBlocks.getRK(ModBlocks.POTTED_MAGIC_FLOWER))
                .add(ModBlocks.getRK(ModBlocks.POTTED_WASTELAND_FLOWER));

        // Papildina augsnes bloku kategoriju, uz kuriem var augt augi.
        tag(BlockTags.SUPPORTS_VEGETATION)
                .add(ModBlocks.getRK(ModBlocks.FROZEN_DIRT))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_GRASS));

        // Nosaka blokus, kurus rūdu ģenerēšanas laikā var aizstāt ar rūdu blokiem.
        tag(BlockTags.STONE_ORE_REPLACEABLES)
                .add(ModBlocks.getRK(ModBlocks.LIGHT_BLUE_STONE));

        // Definē paplašinājuma rūdu bloku kategoriju.
        tag(ModTags.Blocks.ORES)
                .add(ModBlocks.getRK(ModBlocks.CRYONITE_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_COAL_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_COPPER_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_DIAMOND_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_EMERALD_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_GOLD_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_IRON_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_LAPIS_ORE))
                .add(ModBlocks.getRK(ModBlocks.FROZEN_REDSTONE_ORE));

        // Papildina standarta kopējo rūdu bloku kategoriju ar paplašinājuma rūdām.
        tag(ConventionalBlockTags.ORES)
                .addTag(ModTags.Blocks.ORES);


        // Papildina bloku kategoriju, uz kuriem var parādīties dzīvnieki.
        tag(BlockTags.ANIMALS_SPAWNABLE_ON)
                .add(ModBlocks.getRK(ModBlocks.FROZEN_GRASS));
    }
}
