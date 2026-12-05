package com.example.worldgen.dimension;

import com.example.FrozenDimension;
import com.example.worldgen.biome.ModBiomes;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TimelineTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.attribute.*;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;

import java.util.List;
import java.util.Optional;

// Definē paplašinājuma dimensiju un tās ģenerēšanas iestatījumus.
public class ModDimensions {
    public static final ResourceKey<LevelStem> FROZEN_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen"));
     public static final ResourceKey<Level> FROZEN_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen"));
     public static final ResourceKey<DimensionType> FROZEN_DIM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen_type"));

    // Definē un reģistrē dimensijas tipa īpašības.
     public static void bootstrapType (BootstrapContext<DimensionType> context) {
         var timelines = context.lookup(Registries.TIMELINE);
         var clocks = context.lookup(Registries.WORLD_CLOCK);
         var blocks = context.lookup(Registries.BLOCK);

         context.register(FROZEN_DIM_TYPE, new DimensionType(
                 false, // Fiksēts laiks
                 true, // Debesu apgaismojums
                 false, // Dimensijas griesti
                 false, // Ender Dragon cīņa
                 1.0, // Koordinātu mērogs
                 -64, // Minimālais augstums
                 384, // Maksimālais augstums
                 384, // Loģiskais augstums
                 blocks.getOrThrow(BlockTags.INFINIBURN_END), // bezgalīgas degšanas bloku kategorija
                 0.0f, // Apkārtējā apgaismojuma līmenis
                 new DimensionType.MonsterSettings(UniformInt.of(0, 7), 0),
                 DimensionType.Skybox.OVERWORLD,
                 CardinalLighting.Type.DEFAULT,

                 // Definē dimensijas vizuālās, skaņas un vides īpašības.
                 EnvironmentAttributeMap.builder()
                         .set(EnvironmentAttributes.FOG_COLOR, 0xFF8FAFC5)
                         .set(EnvironmentAttributes.SKY_COLOR, 0xFF76B4DF)
                         .set(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, 0xFFB0C9DB)
                         .set(EnvironmentAttributes.CLOUD_COLOR, 0xFFD5E6F0)
                         .set(EnvironmentAttributes.CLOUD_HEIGHT, 192F)
                         .set(EnvironmentAttributes.BACKGROUND_MUSIC, BackgroundMusic.OVERWORLD)
                         .set(EnvironmentAttributes.BED_RULE, BedRule.CAN_SLEEP_WHEN_DARK)
                         .set(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, false)
                         .set(EnvironmentAttributes.NETHER_PORTAL_SPAWNS_PIGLINS, false)
                         .set(EnvironmentAttributes.AMBIENT_SOUNDS, AmbientSounds.LEGACY_CAVE_SETTINGS)
                         .build(),

                 // Izmanto standarta Minecraft virszemes laika ciklu.
                 timelines.getOrThrow(TimelineTags.IN_OVERWORLD),
                 Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))));

     }


    // Definē un reģistrē dimensijas pasaules ģenerēšanas konfigurāciju.
    public static void bootstrapStem(BootstrapContext<LevelStem> context) {

        // Iegūst biomu, dimensiju tipu un trokšņa iestatījumu reģistrus.
        HolderGetter<Biome> biomeRegistry = context.lookup(Registries.BIOME);
        HolderGetter<DimensionType> dimTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<NoiseGeneratorSettings> noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS);

        // Nosaka biomu izvietojumu dimensijā atbilstoši klimata parametriem.
        MultiNoiseBiomeSource biomeSource = MultiNoiseBiomeSource.createFromList(
                new Climate.ParameterList<>(List.of(

                        // Ledus meža bioms
                        Pair.of(
                                Climate.parameters(
                                        Climate.Parameter.span(-1.0F, 0.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        Climate.Parameter.span(0.1F, 0.6F),
                                        Climate.Parameter.span(-0.3F, 0.5F),
                                        Climate.Parameter.point(0.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        0.0F
                                ),
                                biomeRegistry.getOrThrow(ModBiomes.FROZEN_FOREST)
                        ),

                        // Ledus pamestās zemes bioms
                        Pair.of(
                                Climate.parameters(
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        Climate.Parameter.span(0.2F, 0.6F),
                                        Climate.Parameter.span(0.5F, 1.0F),
                                        Climate.Parameter.point(0.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        0.0F
                                ),
                                biomeRegistry.getOrThrow(ModBiomes.FROZEN_WASTELAND)
                        ),

                        // Ledus kalnu bioms
                        Pair.of(
                                Climate.parameters(
                                        Climate.Parameter.span(-1.0F, 0.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        Climate.Parameter.span(0.3F, 1.0F),
                                        Climate.Parameter.span(-1.0F, -0.4F),
                                        Climate.Parameter.point(0.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        0.0F
                                ),
                                biomeRegistry.getOrThrow(ModBiomes.FROSTPEAK_MOUNTAINS)
                        ),

                        // Ledus purva bioms
                        Pair.of(
                                Climate.parameters(
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        Climate.Parameter.span(-1.0F, 0.1F),
                                        Climate.Parameter.span(-0.2F, 1.0F),
                                        Climate.Parameter.point(0.0F),
                                        Climate.Parameter.span(-1.0F, 1.0F),
                                        0.0F
                                ),
                                biomeRegistry.getOrThrow(ModBiomes.FROZEN_MARSH)
                        )
                ))
        );


        // Izveido pasaules apgabalu ģeneratoru, izmantojot biomu un trokšņa iestatījumus.
        NoiseBasedChunkGenerator chunkGenerator = new NoiseBasedChunkGenerator(biomeSource, noiseGenSettings.getOrThrow(ModNoiseSettings.FROZEN_NOISE));

        // Apvieno dimensijas tipu un pasaules ģeneratoru.
        LevelStem stem = new LevelStem(dimTypes.getOrThrow(ModDimensions.FROZEN_DIM_TYPE), chunkGenerator);

        // Reģistrē paplašinājuma dimensiju.
        context.register(FROZEN_KEY, stem);
    }
}
