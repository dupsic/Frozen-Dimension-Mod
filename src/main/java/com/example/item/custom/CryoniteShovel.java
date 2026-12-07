package com.example.item.custom;

import com.example.item.ModItems;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.*;

// Realizē Cryonite lāpstas bloku rakšanas spēju 3x3 apgabalā.
public class CryoniteShovel {

    // Saglabā katra spēlētāja rakšanas bloka skaldnes virzienu.
    private static final Map<UUID, Direction> breakFaces = new HashMap<>();

    // Saglabā spēlētājus, kuriem pašlaik tiek izpildīta rakšanas spēja.
    private static final Set<UUID> diggingPlayers = new HashSet<>();


    // Reģistrē bloku rakšanas notikumu apstrādi.
    public static void register() {

        // Pirms bloka izrakšanas nosaka tā skaldnes virzienu.
        PlayerBlockBreakEvents.BEFORE.register(
                (level, player, pos, state, blockEntity) -> {


                    // Nodrošina notikuma apstrādi tikai servera pusē.
                    if (!(player instanceof ServerPlayer)) {
                        return true;
                    }

                    UUID playerId = player.getUUID();
                    // Novērš atkārtotu spējas aktivizēšanu papildu bloku rakšanas laikā.
                    if (diggingPlayers.contains(playerId)) {
                        return true;
                    }

                    // Pārbauda, vai spēlētājs izmanto Cryonite lāpstu.
                    if (!player.getMainHandItem().is(ModItems.CRYONITE_SHOVEL)) {
                        breakFaces.remove(playerId);
                        return true;
                    }

                    // Nosaka un saglabā mērķa bloka skaldnes virzienu.
                    BlockHitResult hit = (BlockHitResult) player.pick(5.0, 0.0F, false);
                    breakFaces.put(playerId, hit.getDirection());

                    return true;
                }
        );


        // Pēc sākotnējā bloka izrakšanas apstrādā 3x3 rakšanas spēju.
        PlayerBlockBreakEvents.AFTER.register(
                (level, player, pos, state, blockEntity) -> {


                    UUID playerId = player.getUUID();
                    if (diggingPlayers.contains(playerId)) {
                        return;
                    }

                    // Iegūst un noņem iepriekš saglabāto bloka skaldnes virzienu.
                    Direction face = breakFaces.remove(playerId);


                    if (!(player instanceof ServerPlayer serverPlayer)) {
                        return;
                    }

                    // Pārbauda, vai spēlētājs izmanto Cryonite lāpstu.
                    if (!player.getMainHandItem().is(ModItems.CRYONITE_SHOVEL)) {
                        return;
                    }

                    // Pārbauda bloka piederību ar lāpstu rokamo bloku kategorijai un skaldnes virziena pieejamību.
                    if (!state.is(BlockTags.MINEABLE_WITH_SHOVEL) || face == null) {
                        return;
                    }


                    // Atzīmē spēlētāju kā spējas izpildītāju.
                    diggingPlayers.add(playerId);

                    try {
                        // Aktivizē 3x3 rakšanu, ja Shift taustiņš nav nospiests.
                        if (!player.isShiftKeyDown()) {
                            breakBlocks(serverPlayer, level, pos, face);
                        }
                    }
                    finally {
                        // Noņem spēlētāju no aktīvās rakšanas saraksta.
                        diggingPlayers.remove(playerId);
                    }
                }
        );
    }

    // Izrok papildu blokus 3x3 apgabalā.
    private static void breakBlocks(ServerPlayer player, Level level, BlockPos pos, Direction face) {

        // Pārbauda visas bloku pozīcijas 3x3 apgabalā.
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {

                BlockPos target = getTargetPos(pos, face, x, y);

                // Izlaiž sākotnēji izrakto bloku.
                if (target.equals(pos)) {
                    continue;
                }

                // Pārtrauc rakšanu, ja Cryonite lāpsta vairs nav spēlētāja rokā.
                if (!player.getMainHandItem().is(ModItems.CRYONITE_SHOVEL)) {
                    return;
                }


                // Pārbauda, vai bloku var rakt ar lāpstu.
                BlockState targetState = level.getBlockState(target);
                if (!targetState.is(BlockTags.MINEABLE_WITH_SHOVEL)) {
                    continue;
                }

                // Izrok atbilstošu bloku.
                player.gameMode.destroyBlock(target);
            }
        }
    }

    // Aprēķina bloka pozīciju 3x3 apgabalā atkarībā no rakšanas virziena.
    private static BlockPos getTargetPos(BlockPos pos, Direction face, int x, int y) {

        return switch (face.getAxis()) {
            case Y -> pos.offset(x, 0, y);
            case X -> pos.offset(0, x, y);
            case Z -> pos.offset(x, y, 0);
        };
    }
}
