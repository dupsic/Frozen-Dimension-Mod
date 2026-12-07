package com.example.item.custom;

import com.example.item.ModItems;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

// Realizē Cryonite kapļa augsnes kaplēšanas spēju 3x3 apgabalā.
public class CryoniteHoe {


    // Reģistrē bloka izmantošanas notikuma apstrādi.
    public static void register() {

        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {

            // Pārbauda, vai spēlētājs izmanto Cryonite kapli
            if (!player.getItemInHand(hand).is(ModItems.CRYONITE_HOE)) {
                return InteractionResult.PASS;
            }

            // Neaktivizē spēju, ja spēlētājs tur nospiestu Shift taustiņu.
            if (player.isShiftKeyDown()) {
                return InteractionResult.PASS;
            }

            // Iegūst spēlētāja izvēlētā bloka pozīciju.
            BlockPos pos = hitResult.getBlockPos();

            // Pārbauda, vai izvēlēto bloku iespējams kaplēt.
            if (!canTill(level, pos)) {
                return InteractionResult.PASS;
            }

            // Nodrošina augsnes kaplēšanas izpildi tikai servera pusē.
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            if (!(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResult.PASS;
            }

            // Aktivizē augsnes kaplēšanas spēju 3x3 apgabalā.
            tillBlocks(serverPlayer, level, pos, hand);
            return InteractionResult.SUCCESS;
        });
    }

    // Pārbauda, vai bloks nav aramzame augsne, pieder augsnes bloku kategorijai un virs tā atrodas gaisa bloks
    static boolean canTill(Level level, BlockPos pos) {
        return !level.getBlockState(pos).is(Blocks.FARMLAND) && level.getBlockState(pos).is(BlockTags.SUPPORTS_VEGETATION) && level.getBlockState(pos.above()).isAir();
    }

    // Kaplē augsnes blokus horizontālā 3x3 apgabalā.
    private static void tillBlocks(ServerPlayer player, Level level, BlockPos pos, InteractionHand hand) {

        // Pārbauda visas bloku pozīcijas 3x3 apgabalā.
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {

                BlockPos target = pos.offset(x, 0, z);

                // Pārtrauc kaplēšanu, ja Cryonite kaplis vairs nav spēlētāja rokā.
                if (!player.getItemInHand(hand).is(ModItems.CRYONITE_HOE)) {
                    return;
                }

                // Izlaiž blokus, kuri neatbilst kaplēšanas nosacījumiem.
                if (!canTill(level, target)) {
                    continue;
                }

                // Pārveido augsnes bloku par aramzemes bloku.
                level.setBlockAndUpdate(target, Blocks.FARMLAND.defaultBlockState());

                // Atskaņo augsnes kaplēšanas skaņu.
                level.playSound(null, target, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0F, 1.0F);

                // Samazina kapļa izturību par vienu punktu.
                player.getItemInHand(hand).hurtAndBreak(1, player, hand);
            }
        }
    }

}
