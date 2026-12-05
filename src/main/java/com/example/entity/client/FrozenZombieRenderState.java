package com.example.entity.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

// Saglabā ledus radījuma attēlošanai nepieciešamo animācijas stāvokli.
public class FrozenZombieRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
}
