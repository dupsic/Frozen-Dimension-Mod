package com.example.creativemodetab;

import com.example.FrozenDimension;
import com.example.block.ModBlocks;
import com.example.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;


// Definē un reģistrē paplašinājuma radošā režīma cilni.
public class ModCreativeModeTab {

    // Izveido radošā režīma cilni, nosakot tās identifikatoru, ikonu un nosaukumu.
    public static final CreativeModeTab FROZEN_DIMENSION_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen_dimension"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.RAW_CRYONITE))
                    .title(Component.translatable("creativemodetab.frozen_dimension.frozen_dimension"))

                    // Pievieno paplašinājuma blokus un priekšmetus radošā režīma cilnei.
                    .displayItems((parameters, output) -> {

                        // Pievieno dimensijas virsmas un akmens blokus.
                        output.accept(ModBlocks.FROZEN_GRASS);
                        output.accept(ModBlocks.FROZEN_DIRT);
                        output.accept(ModBlocks.DARK_BLUE_STONE);
                        output.accept(ModBlocks.LIGHT_BLUE_STONE);

                        // Pievieno rūdu un resursu blokus.
                        output.accept(ModBlocks.CRYONITE_ORE);
                        output.accept(ModBlocks.RAW_CRYONITE_BLOCK);
                        output.accept(ModBlocks.FROZEN_COAL_ORE);
                        output.accept(ModBlocks.FROZEN_IRON_ORE);
                        output.accept(ModBlocks.FROZEN_COPPER_ORE);
                        output.accept(ModBlocks.FROZEN_GOLD_ORE);
                        output.accept(ModBlocks.FROZEN_REDSTONE_ORE);
                        output.accept(ModBlocks.FROZEN_LAPIS_ORE);
                        output.accept(ModBlocks.FROZEN_DIAMOND_ORE);
                        output.accept(ModBlocks.FROZEN_EMERALD_ORE);

                        output.accept(ModBlocks.CRYONITE_BLOCK);


                        // Pievieno Icebloom koka blokus, lapas un stādus.
                        output.accept(ModBlocks.ICEBLOOM_LOG);
                        output.accept(ModBlocks.ICEBLOOM_WOOD);
                        output.accept(ModBlocks.STRIPPED_ICEBLOOM_LOG);
                        output.accept(ModBlocks.STRIPPED_ICEBLOOM_WOOD);
                        output.accept(ModBlocks.ICEBLOOM_PLANKS);
                        output.accept(ModBlocks.ICEBLOOM_LEAVES);
                        output.accept(ModBlocks.ICEBLOOM_SAPLING);
                        // Pievieno Willow koka blokus, lapas un stādus.
                        output.accept(ModBlocks.WILLOW_LOG);
                        output.accept(ModBlocks.WILLOW_WOOD);
                        output.accept(ModBlocks.STRIPPED_WILLOW_LOG);
                        output.accept(ModBlocks.STRIPPED_WILLOW_WOOD);
                        output.accept(ModBlocks.WILLOW_PLANKS);
                        output.accept(ModBlocks.WILLOW_LEAVES);
                        output.accept(ModBlocks.WILLOW_SAPLING);

                        // Pievieno paplašinājuma ziedus.
                        output.accept(ModBlocks.ICEBLOOM_FLOWER);
                        output.accept(ModBlocks.MAGIC_FLOWER);
                        output.accept(ModBlocks.WASTELAND_FLOWER);


                        // Pievieno paplašinājuma resursu priekšmetus.
                        output.accept(ModItems.RAW_CRYONITE);
                        output.accept(ModItems.CRYONITE_INGOT);
                        output.accept(ModItems.FROZEN_COAL);

                        // Pievieno pārtikas priekšmetus.
                        output.accept(ModItems.FROZEN_BERRIES);

                        // Pievieno Cryonite rīkus un zižļus.
                        output.accept(ModItems.CRYONITE_SWORD);
                        output.accept(ModItems.CRYONITE_PICKAXE);
                        output.accept(ModItems.CRYONITE_AXE);
                        output.accept(ModItems.CRYONITE_SHOVEL);
                        output.accept(ModItems.CRYONITE_HOE);
                        output.accept(ModItems.CRYONITE_BOW);
                        output.accept(ModItems.CRYONITE_STAFF);
                        output.accept(ModItems.EMBER_STAFF);
                        output.accept(ModItems.RIFT_STAFF);


                        // Pievieno ledus radījuma izsaukšanas olu.
                        output.accept(ModItems.FROZEN_ZOMBIE_SPAWN_EGG);
                    })
                    .build());

    // Inicializē radošā režīma cilnes reģistrēšanu un izvada paziņojumu.
    public static void registerModCreativeModeTabs() {
        FrozenDimension.LOGGER.info("Registering Creative Mode Tabs for " + FrozenDimension.MOD_ID);
    }
}
