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
import net.minecraft.world.level.block.state.BlockState;

public class CryoniteHoe {


//    private static final Set<UUID> hoeingPlayers = new HashSet<>();

    public static void register() {

        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {

            if (!player.getItemInHand(hand).is(ModItems.CRYONITE_HOE)) {
                return InteractionResult.PASS;
            }

            if (player.isShiftKeyDown()) {
                return InteractionResult.PASS;
            }

            BlockPos pos = hitResult.getBlockPos();

            if (!canTill(level, pos)) {
                return InteractionResult.PASS;
            }

            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            if (!(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResult.PASS;
            }

            tillBlocks(serverPlayer, level, pos, hand);
            return InteractionResult.SUCCESS;
        });
    }

    static boolean canTill(Level level, BlockPos pos) {
        return !level.getBlockState(pos).is(Blocks.FARMLAND) && level.getBlockState(pos).is(BlockTags.SUPPORTS_VEGETATION) && level.getBlockState(pos.above()).isAir();
    }
    private static void tillBlocks(ServerPlayer player, Level level, BlockPos pos, InteractionHand hand) {

        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {

                BlockPos target = pos.offset(x, 0, z);

                if (!player.getItemInHand(hand).is(ModItems.CRYONITE_HOE)) {
                    return;
                }

                if (!canTill(level, target)) {
                    continue;
                }

                level.setBlockAndUpdate(target, Blocks.FARMLAND.defaultBlockState());

                level.playSound(null, target, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0F, 1.0F);

                player.getItemInHand(hand).hurtAndBreak(1, player, hand);
            }
        }
    }

}
