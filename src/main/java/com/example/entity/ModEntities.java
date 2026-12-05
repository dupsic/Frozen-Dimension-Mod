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


// Definē un reģistrē paplašinājuma radījumus.
public class ModEntities {

    // Izveido ledus radījuma reģistra atslēgu.
    public static final ResourceKey<EntityType<?>> FROZENZOMBIE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozenzombie"));

    // Reģistrē ledus radījumu, nosakot tā kategoriju, izmērus un aizliedzot tā parādīšanos mierīgajā grūtības pakāpē.
    public static final EntityType<FrozenZombieEntity> FROZENZOMBIE = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, "frozenzombie"),
            EntityType.Builder.of(FrozenZombieEntity::new, MobCategory.MONSTER).sized(0.9f, 1.95f).notInPeaceful().build(FROZENZOMBIE_KEY));

    // Inicializē radījumu reģistrēšanu un izvada paziņojumu žurnālā.
    public static void registerModEntities() {
        FrozenDimension.LOGGER.info("Registering Mod Entities for " + FrozenDimension.MOD_ID);
    }
}
