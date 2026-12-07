package com.example.block.custom;

import com.example.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;


// Definē sasalušo ogu krūma īpašības un ogu ievākšanas loģiku.
public class FrozenBerriesBlock extends SweetBerryBushBlock {
    public FrozenBerriesBlock(Properties properties) {
        super(properties);
    }

    // Atgriež sasalušo ogu priekšmetu, izvēloties krūmu ar bloka izvēles funkciju.
    @Override
    protected ItemStack getCloneItemStack(final LevelReader level, final BlockPos pos, final BlockState state, final boolean includeData) {
        return new ItemStack(ModItems.FROZEN_BERRIES);
    }

    // Apstrādā sasalušo ogu ievākšanu.
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {

        // Iegūst krūma pašreizējo augšanas stadiju.
        int age = state.getValue(AGE);

        // Neļauj ievākt ogas, ja krūms atrodas 0. vai 1. augšanas stadijā.
        if (age <= 1) {
            return super.useWithoutItem(state, level, pos, player, hitResult);
        }

        // Nosaka nejaušu ievācamo ogu skaitu no 1 līdz 2.
        int berries = 1 + level.getRandom().nextInt(2);

        // Pilnībā izaugušam krūmam palielina ogu skaitu par vienu.
        if (age == 3) {
            berries++;
        }

        // Izmet ievāktās ogas spēles pasaulē.
         popResource(level, pos, new ItemStack(ModItems.FROZEN_BERRIES, berries));

        // Atskaņo ogu ievākšanas skaņu.
         level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 0.8F + level.getRandom().nextFloat() * 0.4F);

        // Atjauno krūma augšanas stadiju uz 1.
         BlockState newState = state.setValue(AGE, 1);
         level.setBlock(pos, newState, 2);

        // Izsauc bloka stāvokļa maiņas notikumu.
         level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, newState));

            return InteractionResult.SUCCESS;

        }
    }
