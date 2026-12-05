package com.example;

import com.example.entity.ModEntities;
import com.example.entity.client.FrozenZombieModel;
import com.example.entity.client.FrozenZombieRenderer;
import com.example.entity.client.ModModelLayerLocation;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class FrozenDimensionClient implements ClientModInitializer {

    // Inicializē paplašinājuma klienta puses komponentus
    @Override
    public void onInitializeClient() {

        // Reģistrē ledus radījuma modeļa slāni
        ModelLayerRegistry.registerModelLayer(ModModelLayerLocation.FROZENZOMBIE, FrozenZombieModel::createBodyLayer);

        // Reģistrē ledus radījuma attēlošanas klasi
        EntityRenderers.register(ModEntities.FROZENZOMBIE, FrozenZombieRenderer::new);

    }
}
