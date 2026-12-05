package com.example.registries;

import com.example.block.ModBlocks;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;

// Definē paplašinājuma bloku uzliesmojamības īpašības.
public class ModFlammableBlocks {

    // Reģistrē bloku uzliesmojamības un uguns izplatīšanās parametrus.
    public static void registerFlammableBlocks() {

        // Nosaka Icebloom koka bloku uzliesmojamību.
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ICEBLOOM_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ICEBLOOM_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ICEBLOOM_PLANKS, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ICEBLOOM_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ICEBLOOM_WOOD, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ICEBLOOM_LEAVES, 30, 60);

        // Nosaka Willow koka bloku uzliesmojamību.
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_WILLOW_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_PLANKS, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_WILLOW_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_WOOD, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_LEAVES, 30, 60);


    }
}
