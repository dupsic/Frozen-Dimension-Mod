package com.example.item.custom;

import com.example.item.ModItems;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.*;

// Realizē Cryonite cirvja koka stumbra ieguves spēju.
public class CryoniteAxe {

    // Saglabā spēlētājus, kuriem pašlaik tiek izpildīta koka ieguves spēja.
    private static final Set<UUID> choppingPlayers = new HashSet<>();

    // Maksimālais iegūstamo koka stumbra bloku skaits vienā spējas izpildē.
    private static final int MAX_LOGS = 128;


    // Reģistrē koka stumbra ieguves notikuma apstrādi.
    public static void register() {

        // Pēc sākotnējā bloka ieguves pārbauda spējas aktivizēšanas nosacījumus.
        PlayerBlockBreakEvents.AFTER.register(
                (level, player, pos, state, blockEntity) -> {

                    // Nodrošina spējas izpildi tikai servera pusē.
                    if (!(player instanceof ServerPlayer serverPlayer)) {
                        return;
                    }

                    UUID playerId = player.getUUID();

                    // Novērš atkārtotu spējas aktivizēšanu koka stumbra ieguves laikā.
                    if (choppingPlayers.contains(playerId)) {
                        return;
                    }

                    // Pārbauda, vai spēlētājs izmanto Cryonite cirvi.
                    if (!player.getMainHandItem().is(ModItems.CRYONITE_AXE)) {
                        return;
                    }

                    // Neaktivizē spēju, ja spēlētājs tur nospiestu Shift taustiņu.
                    if (player.isShiftKeyDown()) {
                        return;
                    }

                    // Pārbauda bloka piederību koka stumbra bloku kategorijai.
                    if (!state.is(BlockTags.LOGS)) {
                        return;
                    }

                    // Atrod savstarpēji savienotos koka stumbra blokus.
                    Set<BlockPos> logs = findLogs(level, pos);

                    // Pārbauda, vai atrasto koka stumbra bloku tuvumā atrodas lapas.
                    if (!hasLeaves(level, logs)) {
                        return;
                    }

                    // Atzīmē spēlētāju kā spējas izpildītāju.
                    choppingPlayers.add(playerId);

                    try {
                        breakLogs(serverPlayer, level, pos, logs);
                    } finally {
                        // Noņem spēlētāju no aktīvās koka ieguves saraksta.
                        choppingPlayers.remove(playerId);
                    }
                }
        );
    }

    // Atrod savienotos koka stumbra blokus,izmantojot BFS.
    public static Set<BlockPos> findLogs(
            Level level,
            BlockPos startPos

    ) {

        // Izveido pārbaudāmo bloku rindu un atrasto bloku kopu.
        Queue<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();

        // Pievieno sākotnējā bloka pozīciju meklēšanas sākšanai.
        queue.add(startPos);
        visited.add(startPos);

        // Turpina meklēšanu, līdz rinda ir tukša vai sasniegts bloku skaita ierobežojums.
        while (!queue.isEmpty() && visited.size() < MAX_LOGS) {

            BlockPos current = queue.poll();

            // Pārbauda 26 blakus esošās bloku pozīcijas, ieskaitot diagonāles.
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++) {


                        if (x == 0 && y == 0 && z == 0) {
                            continue;
                        }


                        BlockPos neighbor = current.offset(x, y, z);

                        // Izlaiž iepriekš atrastos koka stumbra blokus.
                        if (visited.contains(neighbor)) {
                            continue;
                        }

                        // Pārbauda bloka piederību koka stumbra bloku kategorijai un pievieno to meklēšanai.
                        BlockState neighborState = level.getBlockState(neighbor);

                        if (neighborState.is(BlockTags.LOGS)
                                && visited.size() < MAX_LOGS
                                && visited.add(neighbor)) {

                            queue.add(neighbor);
                        }
                    }
                }
            }
        }

        return visited;
    }

    // Pārbauda lapas atrasto koka stumbra bloku tuvumā.
    private static boolean hasLeaves(Level level, Set<BlockPos> logs) {
        return hasLeavesNearby(logs, pos -> level.getBlockState(pos).is(BlockTags.LEAVES));
    }

    // Izolēta lapu pārbaudes loģika 5x5x5 apgabalā vienību testēšanai.
    public static boolean hasLeavesNearby(Set<BlockPos> logs, java.util.function.Predicate<BlockPos> isLeaf) {
        for (BlockPos logPos : logs) {

            // Pārbauda 5x5x5 bloku apgabalu ap katru koka stumbra bloku.
            for (int x = -2; x <= 2; x++) {
                for (int y = -2; y <= 2; y++) {
                    for (int z = -2; z <= 2; z++) {


                        if (isLeaf.test(logPos.offset(x, y, z))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }



    // Iegūst atrastos koka stumbra blokus.
    private static void breakLogs(ServerPlayer player, Level level, BlockPos originalPos, Set<BlockPos> logs) {

        for (BlockPos logPos : logs) {

            // Pārtrauc koka ieguvi, ja Cryonite cirvis vairs nav spēlētāja rokā.
            if (!player.getMainHandItem().is(ModItems.CRYONITE_AXE)) {
                break;
            }

            // Izlaiž sākotnēji iegūto koka stumbra bloku.
            if (logPos.equals(originalPos)) {
                continue;
            }

            // Atkārtoti pārbauda bloka piederību koka stumbra bloku kategorijai.
            BlockState blockState = level.getBlockState(logPos);

            if (!blockState.is(BlockTags.LOGS)) {
                continue;
            }

            // Iegūst bloku un veiksmīgas ieguves gadījumā attēlo tā iznīcināšanas efektu.
            if (player.gameMode.destroyBlock(logPos)) {
                level.levelEvent(2001, logPos, Block.getId(blockState));
            }
        }
    }
}
