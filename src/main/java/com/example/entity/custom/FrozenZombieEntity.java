package com.example.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.turtle.Turtle;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;


// Definē ledus radījuma uzvedību, īpašības, animācijas un skaņas.
public class FrozenZombieEntity extends Monster {

    // Definē radījuma dīkstāves animācijas stāvoklis un laika skaitītājs.
    public final AnimationState idleAnimationState = new AnimationState();
    public int idleAnimationTimeout = 0;


    public FrozenZombieEntity(EntityType<? extends FrozenZombieEntity> type, Level level) {
        super(type, level);
    }


    @Override
    protected void registerGoals() {

        // Reģistrē radījuma pārvietošanās, uzbrukšanas un apkārtnes novērošanas darbības.
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        // Nodrošina bruņurupuču olu iznīcināšanu.
        this.goalSelector.addGoal(4, new RemoveBlockGoal(Blocks.TURTLE_EGG, this, 1.0D, 3));

        // Nosaka radījuma uzbrukuma mērķus un to prioritātes.
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, Turtle.class, 10, true, false, Turtle.BABY_ON_LAND_SELECTOR)
        );
    }

    // Atjauno radījuma dīkstāves animāciju ik pēc 40 spēles taktīm.
    private void setupAnimationStates() {
        if(this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.tickCount);
        }
        else {
            --this.idleAnimationTimeout;
        }
    }

    // Atjaunina radījuma stāvokli katrā spēles taktī.
    @Override
    public void tick() {
        super.tick();

        // Atjaunina animācijas stāvokli tikai klienta pusē.
        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }


    // Definē radījuma mērķa izsekošanas attālumu, pārvietošanās ātrumu, uzbrukuma spēku un bruņu vērtību.
    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createLivingAttributes()
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23F)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.ARMOR, 2.0);
    }

    // Definē radījuma skaņas efektus, izmantojot standarta Minecraft skaņas.
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIE_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(final DamageSource source) {
        return SoundEvents.ZOMBIE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIE_DEATH;
    }

    protected SoundEvent getStepSound() {
        return SoundEvents.ZOMBIE_STEP;
    }

    // Atskaņo radījuma soļu skaņu pārvietošanās laikā.
    @Override
    protected void playStepSound(final BlockPos pos, final BlockState blockState) {
        this.playSound(this.getStepSound(), 0.15F, 1.0F);
    }

}
