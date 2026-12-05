package com.example.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// Realizē Ember zizļa uguns spējas un režīmu pārslēgšanu.
public class EmberStaff extends Item {
    public EmberStaff(Properties properties) {
        super(properties);
    }

    // Spēju atdzišanas laiki spēles taktīs.
    private static final int FIREBALL_COOLDOWN = 100;
    private static final int IGNITE_COOLDOWN = 0;
    private static final int FIRE_COOLDOWN = 5;

    // Saglabā katra spēlētāja aktīvo zizļa režīmu.
    private static final Map<UUID, Integer> playerModes = new HashMap<>();


    // Apstrādā zizļa izmantošanu un aktivizē izvēlēto spēju.
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);


        // Nodrošina spēju izpildi tikai servera pusē.
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }


        // Pārbauda, vai spējas atdzišanas laiks ir beidzies.
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.FAIL;
        }

        // Iegūst spēlētāja aktīvo zizļa režīmu.
        UUID playerId = player.getUUID();
        int mode = playerModes.getOrDefault(playerId, 0);


        // Pārslēdz zizļa režīmu, ja spēlētājs tur nospiestu Shift taustiņu.
        if (player.isShiftKeyDown()) {

            mode = (mode + 1) % 3;
            playerModes.put(playerId, mode);

            // Informē spēlētāju par izvēlēto režīmu.
            if (mode == 0) player.sendSystemMessage(Component.literal("Mode: Blaze attack"));
            if (mode == 1) player.sendSystemMessage(Component.literal("Mode: Fireball attack"));
            if (mode == 2) player.sendSystemMessage(Component.literal("Mode: Flint and Steel"));

            return InteractionResult.SUCCESS;
        }

        switch (mode) {

            // Uguns šāviņa izšaušana.
            case 0 -> {
                shootFire(serverLevel, player);
                level.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.BLAZE_SHOOT,
                        SoundSource.PLAYERS,
                        0.5F,
                        1.0F
                );
                player.getCooldowns().addCooldown(stack, FIRE_COOLDOWN);
            }

            // Ugunsbumbas izšaušana.
            case 1 -> {
                shootFireball(serverLevel, player);
                level.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.BLAZE_AMBIENT,
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                player.getCooldowns().addCooldown(stack, FIREBALL_COOLDOWN);
            }

            // Bloka aizdedzināšana.
            case 2 -> {

                fireBlock(serverLevel, player);
                level.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.FLINTANDSTEEL_USE,
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                player.getCooldowns().addCooldown(stack, IGNITE_COOLDOWN);
            }
        }

        return InteractionResult.SUCCESS;
    }


    // Izšauj ugunsbumbu spēlētāja skatiena virzienā.
    private static void shootFireball(ServerLevel level, Player player) {

        // Nosaka ugunsbumbas kustības virzienu un sākuma pozīciju.
        Vec3 direction = player.getLookAngle();
        Vec3 start = player.getEyePosition().add(direction.scale(1.0));

        // Izveido ugunsbumbu ar sprādziena spēku 5.
        LargeFireball fireball = new LargeFireball(
                level,
                player,
                direction,
                5
        );

        // Pievieno ugunsbumbu spēles pasaulei.
        fireball.setPos(start.x, start.y, start.z);
        level.addFreshEntity(fireball);
    }


    // Aizdedzina bloku spēlētāja skatiena virzienā.
    private static void fireBlock(ServerLevel level, Player player) {


        // Meklē mērķa bloku līdz 10 bloku attālumam.
        HitResult hit = player.pick(10.0, 0.0F, false);

        if (!(hit instanceof BlockHitResult blockHit)) {
            return;
        }

        BlockPos pos = blockHit.getBlockPos();

        // Nosaka uguns bloka pozīciju virs mērķa bloka.
        BlockPos firePos = pos.above();
        BlockState fireState = Blocks.FIRE.defaultBlockState();


        // Pārbauda, vai pozīcija ir brīva un tajā var pastāvēt uguns bloks.
        if (level.getBlockState(firePos).isAir() && fireState.canSurvive(level, firePos)) {

            level.setBlockAndUpdate(firePos, fireState);
        }
    }

    // Izšauj uguns šāviņu spēlētāja skatiena virzienā.
    private static void shootFire(ServerLevel level, Player player) {

        // Nosaka šāviņa kustības virzienu un sākuma pozīciju.
        Vec3 direction = player.getLookAngle();
        Vec3 start = player.getEyePosition().add(direction.scale(1.0));

        // Izveido uguns sāviņu.
        SmallFireball fireball = new SmallFireball(
                level,
                player,
                direction
        );

        // Pievieno uguns šāviņu spēles pasaulei.
        fireball.setPos(start.x, start.y, start.z);
        level.addFreshEntity(fireball);
    }
}
