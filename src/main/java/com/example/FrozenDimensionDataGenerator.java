package com.example;

import com.example.datagen.*;
import com.example.worldgen.ModConfiguredFeatures;
import com.example.worldgen.ModPlacedFeatures;
import com.example.worldgen.biome.ModBiomes;
import com.example.worldgen.dimension.ModDimensions;
import com.example.worldgen.dimension.ModNoiseSettings;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;


// Paplašinājuma datu ģenerēšanas inicializācija
public class FrozenDimensionDataGenerator implements DataGeneratorEntrypoint {

	// Paplašinājuma datu ģenerēšanas inicializācija
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModItemTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModRegistryDataProvider::new);
	}

	// Reģistrē pasaules ģenerēšanai nepieciešamos datu avotus.
	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {

		// Pasaules ģenerēšanas iezīmju reģistrēšana
		registryBuilder.add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap);
		registryBuilder.add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap);

		// Dimensijas un tās tipa reģistrēšana
		registryBuilder.add(Registries.LEVEL_STEM, ModDimensions::bootstrapStem);
		registryBuilder.add(Registries.DIMENSION_TYPE, ModDimensions::bootstrapType);

		// Biomu un trokšņa iestatījumu reģistrēšana
		registryBuilder.add(Registries.BIOME, ModBiomes::bootstrap);
		registryBuilder.add(Registries.NOISE_SETTINGS, ModNoiseSettings::bootstrap);
	}
}
