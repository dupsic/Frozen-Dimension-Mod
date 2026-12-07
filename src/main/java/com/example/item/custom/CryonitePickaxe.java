package com.example.item.custom;

import com.example.item.ModItems;
import com.example.tags.ModTags;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.*;

// Realizē Cryonite cērtes rūdas dzīslas ieguves spēju.
public class CryonitePickaxe {

    // Saglabā spēlētājus, kuriem pašlaik tiek izpildīta rūdas ieguves spēja.
    private static final Set<UUID> miningPlayers = new HashSet<>();

    // Maksimālais iegūstamo rūdas bloku skaits vienā spējas izpildē.
    private static final int MAX_ORES = 128;


    // Reģistrē rūdas dzīslas ieguves notikuma apstrādi.
    public static void register() {

        // Pēc sākotnējā bloka ieguves pārbauda spējas aktivizēšanas nosacījumus.
        PlayerBlockBreakEvents.AFTER.register(
                (level, player, pos, state, blockEntity) -> {


                    // Nodrošina spējas izpildi tikai servera pusē
                    if (!(player instanceof ServerPlayer serverPlayer)) {
                        return;
                    }

                    UUID playerId = player.getUUID();

                    // Novērš atkārtotu spējas aktivizēšanu rūdas dzīslas ieguves laikā
                    if (miningPlayers.contains(playerId)) {
                        return;
                    }

                    // Pārbauda, vai spēlētājs izmanto Cryonite cērti.
                    if (!player.getMainHandItem().is(ModItems.CRYONITE_PICKAXE)) {
                        return;
                    }

                    // Neaktivizē spēju, ja spēlētājs tur nospiestu Shift taustiņu.
                    if (player.isShiftKeyDown()) {
                        return;
                    }

                    // Pārbauda bloka piederību rūdas ieguvei paredzēto bloku kategorijai.
                    if (!isValidOre(state)) {
                        return;
                    }

                    // Atrod savstarpēji savienotos viena veida rūdas blokus.
                    Set<BlockPos> ores = findOres(level, pos, state);

                    // Atzīmē spēlētāju kā spējas izpildītāju.
                    miningPlayers.add(playerId);


                    try {

                        breakOres(serverPlayer, level, pos, state, ores);

                    } finally {
                        // Noņem spēlētāju no aktīvās rūdas ieguves saraksta.
                        miningPlayers.remove(playerId);
                    }
                }
        );
    }


    // Pārbauda bloka piederību rūdu vai Cryonite ieguvei paredzēto bloku kategorijai.
    private static boolean isValidOre(BlockState state) {

        return state.is(ConventionalBlockTags.ORES)
                || state.is(ModTags.Blocks.CRYONITE_MINEABLE);
    }


    // Atrod savienotos viena veida rūdas blokus, izmantojot BFS
    public static Set<BlockPos> findOres(Level level, BlockPos startPos, BlockState originalState) {

        // Izveido pārbaudāmo bloku rindu un atrasto bloku kopu.
        Queue<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();


        // Pievieno sākotnējā bloka pozīciju meklēšanas sākšanai.
        queue.add(startPos);
        visited.add(startPos);

        // Turpina meklēšanu, līdz rinda ir tukša vai sasniegts bloku skaita ierobežojums.
        while (!queue.isEmpty() && visited.size() < MAX_ORES) {

            BlockPos current = queue.poll();

            // Pārbauda 26 blakus esošās bloku pozīcijas, ieskaitot diagonāles.
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++) {

                        if (x == 0 && y == 0 && z == 0) {
                            continue;
                        }

                        BlockPos neighbor = current.offset(x, y, z);

                        // Izlaiž iepriekš atrastos rūdas blokus.
                        if (visited.contains(neighbor)) {
                            continue;
                        }

                        BlockState neighborState = level.getBlockState(neighbor);

                        // Pārbauda, vai blakus esošais bloks ir tāda paša veida kā sākotnējais bloks.
                        if (!neighborState.is(originalState.getBlock())) {
                            continue;
                        }

                        // Nodrošina, ka atrasto bloku skaits nepārsniedz noteikto ierobežojumu.
                        if (visited.size() >= MAX_ORES) {
                            continue;
                        }

                        // Pievieno atrasto rūdas bloku kopai un meklēšanas rindai.
                        if (visited.add(neighbor)) {
                            queue.add(neighbor);
                        }
                    }
                }
            }
        }
        return visited;
    }


    // Iegūst atrastos rūdas dzīslas blokus.
    private static void breakOres(ServerPlayer player, Level level, BlockPos originalPos, BlockState originalState, Set<BlockPos> ores) {


        for (BlockPos orePos : ores) {

            // Izlaiž sākotnēji iegūto rūdas bloku.
            if (orePos.equals(originalPos)) {
                continue;
            }

            // Pārtrauc rūdas ieguvi, ja Cryonite cērte vairs nav spēlētāja rokā.
            if (!player.getMainHandItem().is(ModItems.CRYONITE_PICKAXE)) {
                break;
            }

            // Atkārtoti pārbauda rūdas bloka veidu pirms tā ieguves.
            BlockState targetState = level.getBlockState(orePos);

            if (!targetState.is(originalState.getBlock())) {
                continue;
            }

            // Iegūst atbilstošo rūdas bloku.
            player.gameMode.destroyBlock(orePos);
        }
    }



}