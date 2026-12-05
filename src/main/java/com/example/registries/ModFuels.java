package com.example.registries;

import com.example.item.ModItems;
import net.fabricmc.fabric.api.registry.FuelValueEvents;

// Reģistrē paplašinājuma kurināmos priekšmetus.
public class ModFuels {

    // Nosaka Frozen Coal degšanas ilgumu – 2000 taktis (100 sekundes).
    public static void registerFuels() {
        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(ModItems.FROZEN_COAL, 200  * 10);
        });
    }
}