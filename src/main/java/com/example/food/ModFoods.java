package com.example.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

// Definē paplašinājuma pārtikas priekšmetu īpašības.
public class ModFoods {

    // Nosaka sasalušo ogu uzturvērtību un piesātinājuma koeficientu.
    public static final FoodProperties FROZEN_BERRIES = new FoodProperties.Builder().nutrition(1).saturationModifier(0.25f).build();

    // Nosaka ogu ēšanas ilgumu un iespēju iegūt veselības palielināšanas efektu.
    public static final Consumable FROZEN_BERRIES_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 200), 0.15F)).build();
}