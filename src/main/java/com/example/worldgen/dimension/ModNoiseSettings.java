
package com.example.worldgen.dimension;

import com.example.FrozenDimension;
import com.example.block.ModBlocks;
import com.example.worldgen.surface.ModSurfaceRules;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.*;

// Definē dimensijas reljefa ģenerēšanas iestatījumus.
public class ModNoiseSettings {

    public static final ResourceKey<NoiseGeneratorSettings> FROZEN_NOISE =
            ResourceKey.create(Registries.NOISE_SETTINGS, Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen_noise"));

    // Izveido un reģistrē dimensijas trokšņa iestatījumus.
    public static void bootstrap(BootstrapContext<NoiseGeneratorSettings> context) {

        // Iegūst reljefa ģenerēšanai nepieciešamās blīvuma funkcijas un trokšņa datus.
        var densityFunctions = context.lookup(Registries.DENSITY_FUNCTION);
        var noises = context.lookup(Registries.NOISE);

        // Izmanto standarta Minecraft virszemes reljefa ģenerēšanas konfigurāciju.
        var noiseRouter = NoiseRouterData.overworld(densityFunctions, noises, true, false);
        var biomes = context.lookup(Registries.BIOME);

        // Nosaka reljefa augstuma parametrus, pamata bloku, šķidrumu, virsmas seguma noteikumus un jūras līmeni.
        NoiseGeneratorSettings settings =
                new NoiseGeneratorSettings(
                        NoiseSettings.create(-64, 384, 1, 2),
                        ModBlocks.LIGHT_BLUE_STONE.defaultBlockState(),
                        Blocks.WATER.defaultBlockState(),
                        noiseRouter,
                        ModSurfaceRules.createRules(biomes),
                        java.util.List.of(),
                        63,
                        false,
                        true,
                        true,
                        false
                );

        // Reģistrē izveidotos trokšņa iestatījumus.
        context.register(FROZEN_NOISE, settings);
    }
}
