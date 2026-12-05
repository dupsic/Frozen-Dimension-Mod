
package com.example.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.Set;

// Realizē Rift zizļa teleportēšanas spēju.
public class RiftStaff extends Item {

    // Maksimālais teleportēšanās attālums blokos.
    private static final double RANGE = 200.0;

    // Spējas atdzišanas laiks – 60 taktis (3 sekundes).
    private static final int COOLDOWN = 60;

    public RiftStaff(Properties properties) {
        super(properties);
    }


    // Apstrādā zizļa izmantošanu un aktivizē teleportēšanas spēju.
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        // Nodrošina spējas izpildi tikai servera pusē.
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        // Pārbauda, vai spējas atdzišanas laiks ir beidzies.
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.FAIL;
        }


        // Nosaka mērķa bloka pozīciju spēlētāja skatiena virzienā.
        BlockPos pos = getBlock(player, RANGE);


        // Pārbauda, vai mērķa bloks nav gaisa bloks.
        if (level.getBlockState(pos).isAir()) {
            return InteractionResult.FAIL;
        }


        // Teleportē spēlētāju uz noteikto pozīciju.
        if (player instanceof ServerPlayer serverPlayer) {
            teleportPlayer(serverPlayer, pos);
        }


        // Atskaņo teleportēšanās skaņas efektu.
        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.ENDERMAN_TELEPORT,
                SoundSource.PLAYERS,
                1.0F,
                1.0F
        );

        // Attēlo teleportēšanās daļiņu efektus spēlētāja un mērķa pozīcijā.
        serverLevel.sendParticles(
                ParticleTypes.PORTAL,
                player.getX(),
                player.getY(),
                player.getZ(),
                50,
                0.4,
                0.8,
                0.4,
                0.2
        );

        serverLevel.sendParticles(
                ParticleTypes.PORTAL,
                pos.getX(),
                pos.getY(),
                pos.getZ(),
                50,
                0.4,
                0.8,
                0.4,
                0.2
        );


        // Aktivizē spējas atdzišanas laiku pēc veiksmīgas teleportēšanās.
        player.getCooldowns().addCooldown(stack, COOLDOWN);

        return InteractionResult.SUCCESS;
    }

    // Nosaka bloka pozīciju spēlētāja skatiena virzienā norādītajā attālumā.
    private static BlockPos getBlock(Player player, double range) {

        HitResult hit = player.pick(range, 0.0F, false);

        if (hit instanceof BlockHitResult blockHit) {
            return blockHit.getBlockPos();
        }

        player.sendSystemMessage(Component.literal("Out of range"));

        return null;
    }

    // Teleportē spēlētāju virs mērķa bloka, saglabājot skatiena virzienu.
    private static void teleportPlayer(ServerPlayer player, BlockPos pos) {

        player.teleportTo(player.level(),
                pos.getX() + 0.5,
                pos.getY() + 1,
                pos.getZ() + 0.5,
                Set.of(),
                player.getYRot(),
                player.getXRot(),
                false
        );
    }
}

