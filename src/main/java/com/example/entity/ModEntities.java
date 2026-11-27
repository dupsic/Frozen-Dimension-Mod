package com.example.entity;

import com.example.FrozenDimension;
import com.example.entity.custom.FrozenZombieEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {

    public static final ResourceKey<EntityType<?>> FROZENZOMBIE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozenzombie"));



    public static final EntityType<FrozenZombieEntity> FROZENZOMBIE = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozenzombie"),
            EntityType.Builder.of(FrozenZombieEntity::new, MobCategory.MONSTER).sized(0.9f, 1.95f).notInPeaceful().build(FROZENZOMBIE_KEY));


    public static void registerModEntities() {
        FrozenDimension.LOGGER.info("Registering Mod Entities for " + FrozenDimension.MOD_ID);
    }
}
