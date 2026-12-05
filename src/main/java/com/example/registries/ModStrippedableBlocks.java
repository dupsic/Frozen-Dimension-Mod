package com.example.registries;

import com.example.block.ModBlocks;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;

// Definē paplašinājuma koka bloku mizošanas īpašības.
public class ModStrippedableBlocks {

    // Reģistrē mizojamos blokus.
    public static void registerStrippableBlocks() {

        // Reģistrē Icebloom koka bloku mizošanu.
        StrippableBlockRegistry.register(ModBlocks.ICEBLOOM_LOG, ModBlocks.STRIPPED_ICEBLOOM_LOG);
        StrippableBlockRegistry.register(ModBlocks.ICEBLOOM_WOOD, ModBlocks.STRIPPED_ICEBLOOM_WOOD);

        // Reģistrē Willow koka bloku mizošanu.
        StrippableBlockRegistry.register(ModBlocks.WILLOW_LOG, ModBlocks.STRIPPED_WILLOW_LOG);
        StrippableBlockRegistry.register(ModBlocks.WILLOW_WOOD, ModBlocks.STRIPPED_WILLOW_WOOD);


    }
}
