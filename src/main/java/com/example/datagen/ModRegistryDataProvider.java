package com.example.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;


// Nodrošina paplašinājuma reģistra datu ģenerēšanu.
public class ModRegistryDataProvider extends FabricDynamicRegistryProvider {
    public ModRegistryDataProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    // Norāda reģistrus, kuru dati tiek ģenerēti JSON failos.
    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {

        // Pievieno pasaules objektu ģenerēšanas reģistrus.
        entries.addAll(registries.lookupOrThrow(Registries.PLACED_FEATURE));
        entries.addAll(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE));

        // Pievieno dimensijas tipa un dimensijas reģistrus.
        entries.addAll(registries.lookupOrThrow(Registries.DIMENSION_TYPE));
        entries.addAll(registries.lookupOrThrow(Registries.LEVEL_STEM));

        // Pievieno biomu un reljefa ģenerēšanas iestatījumu reģistrus.
        entries.addAll(registries.lookupOrThrow(Registries.BIOME));
        entries.addAll(registries.lookupOrThrow(Registries.NOISE_SETTINGS));

    }

    // Atgriež datu ģenerētāja nosaukumu.
    @Override
    public String getName() {
        return "Frozen Dimension Mod Data Provider";
    }
}
