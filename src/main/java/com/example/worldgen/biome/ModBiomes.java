
package com.example.worldgen.biome;

import com.example.FrozenDimension;
import com.example.entity.ModEntities;
import com.example.worldgen.ModPlacedFeatures;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

// Definē paplašinājuma biomus un to īpašības.
public class ModBiomes {
    public static final ResourceKey<Biome> FROZEN_FOREST = ResourceKey.create(
            Registries.BIOME, Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen_forest"));

    public static final ResourceKey<Biome> FROZEN_WASTELAND = ResourceKey.create(
            Registries.BIOME, Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen_wasteland"));

    public static final ResourceKey<Biome> FROSTPEAK_MOUNTAINS = ResourceKey.create(
            Registries.BIOME, Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frostpeak_mountains"));

    public static final ResourceKey<Biome> FROZEN_MARSH = ResourceKey.create(
            Registries.BIOME, Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozen_marsh"));

    // Reģistrē paplašinājuma biomus.
    public static void bootstrap(BootstrapContext<Biome> context) {
        context.register(FROZEN_FOREST, frozenForest(context));
        context.register(FROZEN_WASTELAND, frozenWasteland(context));
        context.register(FROSTPEAK_MOUNTAINS, frostpeakMountains(context));
        context.register(FROZEN_MARSH, frozenMarsh(context));
    }

    // Definē ledus meža bioma ģenerēšanu.
    private static Biome frozenForest(BootstrapContext<Biome> context) {

        HolderGetter<PlacedFeature> features = context.lookup(Registries.PLACED_FEATURE);

        HolderGetter<ConfiguredWorldCarver<?>> carvers = context.lookup(Registries.CONFIGURED_CARVER);

        // Izveido bioma ģenerēšanas iestatījumus.
        BiomeGenerationSettings.Builder generation = new BiomeGenerationSettings.Builder(features, carvers);


        // Pievieno Icebloom koku ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.ICEBLOOM_TREE_PLACED_KEY);

        // Pievieno biomam rūdu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.CRYONITE_ORE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COAL_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_IRON_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COPPER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_GOLD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_REDSTONE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_DIAMOND_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_EMERALD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_LAPIS_PLACED_KEY);

        // Pievieno sasalušo ogu krūmu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.FROZEN_BERRIES_PLACED_KEY);


        // Pievieno biomam ziedu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.ICEBLOOM_FLOWER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.WASTELAND_FLOWER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.MAGIC_FLOWER_PLACED_KEY);


        // Definē radījumu parādīšanās iestatījumus.
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        // Nosaka ledus radījuma parādīšanās svaru un grupas lielumu.
        spawns.addSpawn(MobCategory.MONSTER, 95, new MobSpawnSettings.SpawnerData(ModEntities.FROZENZOMBIE, 4, 4));

        // Pievieno standarta Minecraft radījumu parādīšanos.
        BiomeDefaultFeatures.farmAnimals(spawns);
        BiomeDefaultFeatures.commonSpawns(spawns);
        BiomeDefaultFeatures.caveSpawns(spawns);
        BiomeDefaultFeatures.oceanSpawns(spawns, 1, 4, 10);

        // Nosaka bioma ūdens, lapu un zāles krāsas.
        BiomeSpecialEffects effects = new BiomeSpecialEffects.Builder()
                        .waterColor(0x55CBE8)
                        .foliageColorOverride(0x75D9E8)
                        .grassColorOverride(0x83DCEB)
                        .build();

        // Izveido biomu ar definētajiem klimata, vizuālajiem un ģenerēšanas iestatījumiem.
        return new Biome.BiomeBuilder()
                .temperature(-0.7F)
                .downfall(0.8F)
                .hasPrecipitation(true)
                .specialEffects(effects)
                .mobSpawnSettings(spawns.build())
                .generationSettings(generation.build())
                .build();
    }

    // Definē ledus pamestās zemes bioma ģenerēšanu.
    private static Biome frozenWasteland(BootstrapContext<Biome> context) {

        HolderGetter<PlacedFeature> features = context.lookup(Registries.PLACED_FEATURE);

        HolderGetter<ConfiguredWorldCarver<?>> carvers = context.lookup(Registries.CONFIGURED_CARVER);

        // Izveido bioma ģenerēšanas iestatījumus.
        BiomeGenerationSettings.Builder generation = new BiomeGenerationSettings.Builder(features, carvers);

        // Pievieno biomam rūdu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.CRYONITE_ORE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COAL_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_IRON_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COPPER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_GOLD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_REDSTONE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_DIAMOND_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_EMERALD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_LAPIS_PLACED_KEY);


        // Pievieno biomam ziedu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.ICEBLOOM_FLOWER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.WASTELAND_FLOWER_PLACED_KEY);

        // Pievieno zāles ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.FROZEN_GRASS_PLACED_KEY);


        // Pievieno retu Icebloom koku ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.RARE_ICEBLOOM_TREE_PLACED_KEY);


        // Definē radījumu parādīšanās iestatījumus.
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        // Nosaka ledus radījuma parādīšanās svaru un grupas lielumu.
        spawns.addSpawn(MobCategory.MONSTER, 95, new MobSpawnSettings.SpawnerData(ModEntities.FROZENZOMBIE, 4, 4));

        // Pievieno standarta Minecraft radījumu parādīšanos.
        BiomeDefaultFeatures.farmAnimals(spawns);
        BiomeDefaultFeatures.commonSpawns(spawns);
        BiomeDefaultFeatures.caveSpawns(spawns);
        BiomeDefaultFeatures.oceanSpawns(spawns, 1, 4, 10);

        // Nosaka bioma ūdens, lapu un zāles krāsas.
        BiomeSpecialEffects effects = new BiomeSpecialEffects.Builder()
                        .waterColor(0x4ABBD9)
                        .foliageColorOverride(0xA0E8F5)
                        .grassColorOverride(0xC5F4FF)
                        .build();

        // Izveido biomu ar definētajiem klimata, vizuālajiem un ģenerēšanas iestatījumiem.
        return new Biome.BiomeBuilder()
                .temperature(-0.9F)
                .downfall(0.5F)
                .hasPrecipitation(true)
                .specialEffects(effects)
                .mobSpawnSettings(spawns.build())
                .generationSettings(generation.build())
                .build();

    }

    // Definē ledus kalnu bioma ģenerēšanu.
    private static Biome frostpeakMountains(BootstrapContext<Biome> context) {

        HolderGetter<PlacedFeature> features = context.lookup(Registries.PLACED_FEATURE);

        HolderGetter<ConfiguredWorldCarver<?>> carvers = context.lookup(Registries.CONFIGURED_CARVER);

        // Izveido bioma ģenerēšanas iestatījumus.
        BiomeGenerationSettings.Builder generation = new BiomeGenerationSettings.Builder(features, carvers);

        // Pievieno biomam rūdu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.CRYONITE_ORE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COAL_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_IRON_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COPPER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_GOLD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_REDSTONE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_DIAMOND_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_EMERALD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_LAPIS_PLACED_KEY);

        // Pievieno ledus smaiļu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES,
                ModPlacedFeatures.RARE_ICE_SPIKE
        );


        // Definē radījumu parādīšanās iestatījumus.
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        // Nosaka ledus radījuma parādīšanās svaru un grupas lielumu.
        spawns.addSpawn(MobCategory.MONSTER, 95, new MobSpawnSettings.SpawnerData(ModEntities.FROZENZOMBIE, 4, 4));

        // Pievieno standarta Minecraft radījumu parādīšanos.
        BiomeDefaultFeatures.farmAnimals(spawns);
        BiomeDefaultFeatures.commonSpawns(spawns);
        BiomeDefaultFeatures.caveSpawns(spawns);
        BiomeDefaultFeatures.oceanSpawns(spawns, 1, 4, 10);


        // Nosaka bioma ūdens, lapu un zāles krāsas.
        BiomeSpecialEffects effects = new BiomeSpecialEffects.Builder()
                        .waterColor(0x4ABBD9)
                        .foliageColorOverride(0xA0E8F5)
                        .grassColorOverride(0xC5F4FF)
                        .build();

        // Izveido biomu ar definētajiem klimata, vizuālajiem un ģenerēšanas iestatījumiem.
        return new Biome.BiomeBuilder()
                .temperature(-0.9F)
                .downfall(0.5F)
                .hasPrecipitation(true)
                .specialEffects(effects)
                .mobSpawnSettings(spawns.build())
                .generationSettings(generation.build())
                .build();

    }

    // Definē ledus purva bioma ģenerēšanu.
    private static Biome frozenMarsh(BootstrapContext<Biome> context) {

        HolderGetter<PlacedFeature> features = context.lookup(Registries.PLACED_FEATURE);

        HolderGetter<ConfiguredWorldCarver<?>> carvers = context.lookup(Registries.CONFIGURED_CARVER);

        // Izveido bioma ģenerēšanas iestatījumus.
        BiomeGenerationSettings.Builder generation = new BiomeGenerationSettings.Builder(features, carvers);


        // Pievieno Willow koku ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.WILLOW_TREE_PLACED_KEY);

        // Pievieno biomam ziedu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.ICEBLOOM_FLOWER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.WASTELAND_FLOWER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                ModPlacedFeatures.MAGIC_FLOWER_PLACED_KEY);

        // Pievieno biomam rūdu ģenerēšanu.
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.CRYONITE_ORE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COAL_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_IRON_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_COPPER_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_GOLD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_REDSTONE_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_DIAMOND_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_EMERALD_PLACED_KEY);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                ModPlacedFeatures.FROZEN_LAPIS_PLACED_KEY);


        // Nosaka purva bioma miglas krāsu un redzamības attālumu.
        EnvironmentAttributeMap marshAttributes = EnvironmentAttributeMap.builder()
                .set(EnvironmentAttributes.FOG_COLOR, 0xFF9BB8C9)
                .set(EnvironmentAttributes.FOG_START_DISTANCE, 32.0F)
                .set(EnvironmentAttributes.FOG_END_DISTANCE, 128.0F)
                .build();


        // Definē radījumu parādīšanās iestatījumus.
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        // Nosaka ledus radījuma parādīšanās svaru un grupas lielumu.
        spawns.addSpawn(MobCategory.MONSTER, 95, new MobSpawnSettings.SpawnerData(ModEntities.FROZENZOMBIE, 4, 4));

        // Pievieno standarta Minecraft radījumu parādīšanos.
        BiomeDefaultFeatures.farmAnimals(spawns);
        BiomeDefaultFeatures.commonSpawns(spawns);
        BiomeDefaultFeatures.caveSpawns(spawns);
        BiomeDefaultFeatures.oceanSpawns(spawns, 1, 4, 10);


        // Nosaka bioma ūdens, lapu un zāles krāsas.
        BiomeSpecialEffects effects = new BiomeSpecialEffects.Builder()
                .waterColor(0x346D91)
                .foliageColorOverride(0xA0E8F5)
                .grassColorOverride(0xC5F4FF)
                .build();

        // Izveido biomu ar definētajiem klimata, vizuālajiem un ģenerēšanas iestatījumiem.
        return new Biome.BiomeBuilder()
                .temperature(-0.9F)
                .downfall(0.5F)
                .hasPrecipitation(true)
                .specialEffects(effects)
                .putAttributes(marshAttributes)
                .mobSpawnSettings(spawns.build())
                .generationSettings(generation.build())
                .build();


    }
}
