package com.example.block.custom;

import com.example.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;


// Realizē dimensijas portāla aktivizēšanu un automātisku izveidi.
public class FrozenPortalIgnition {

    // Pārbauda portāla rāmja atbilstību nosacījumiem un aktivizē portālu.
    public static boolean tryActivate(ServerLevel level, BlockPos pos) {

        // Definē divas iespējamās portāla orientācijas.
        Direction.Axis[] axes = {Direction.Axis.X, Direction.Axis.Z};

        // Pārbauda portāla rāmi abos horizontālajos virzienos.
        for (int i = 0; i < axes.length; i++) {
            Direction.Axis axis = axes[i];
            Direction dir;

            if (axis == Direction.Axis.X) {
                dir = Direction.EAST;
            } else {
                dir = Direction.SOUTH;
            }

            // Pārbauda iespējamās portāla sākuma pozīcijas.
            for (int dx = 0; dx < 2; dx++) {
                for (int dy = 0; dy < 3; dy++) {

                    BlockPos origin = pos.relative(dir, -dx).below(dy);
                    boolean valid = true;

                    // Pārbauda portāla rāmi 4x5 bloku apgabalā.
                    for (int x = -1; x <= 2; x++) {
                        for (int y = -1; y <= 3; y++) {

                            BlockPos check = origin.relative(dir, x).above(y);
                            BlockState state = level.getBlockState(check);

                            // Nosaka, vai pārbaudāmais bloks atrodas rāmja malā vai stūrī.
                            boolean corner = false;
                            boolean border = false;

                            if (x == -1 || x == 2 || y == -1 || y == 3) {
                                border = true;
                            }

                            if (x == -1 || x == 2) {
                                if (y == -1 || y == 3) {
                                    corner = true;
                                }
                            }

                            // Portāla rāmja stūru bloki nav obligāti.
                            if (corner) {
                                continue;
                            }

                            // Pārbauda, vai rāmis sastāv no sniega blokiem un portāla iekšpusē atrodas gaiss.
                            if (border) {
                                if (!state.is(Blocks.SNOW_BLOCK)) {
                                    valid = false;
                                }
                            } else {
                                if (!state.isAir()) {
                                    valid = false;
                                }
                            }
                        }
                    }

                    // Ja rāmis neatbilst nosacījumiem, turpina nākamās pozīcijas pārbaudi.
                    if (!valid) {
                        continue;
                    }

                    // Ja visi nosacījumi ir izpildīti, aktivizē portālu.
                    fillPortal(level, origin, axis);

                    return true;
                }
            }
        }

        // Ja derīgs portāla rāmis nav atrasts, portāls netiek aktivizēts.
        return false;
    }



    // Automātiski izveido portālu norādītajā pozīcijā.
    public static BlockPos createPortal(ServerLevel level, BlockPos pos) {

        // Nosaka jaunā portāla orientāciju X ass virzienā.
        Direction.Axis axis = Direction.Axis.X;
        Direction dir = Direction.EAST;

        BlockPos origin = pos;

        // Izveido portāla rāmi 4x5 bloku apgabalā.
        for (int x = -1; x <= 2; x++) {
            for (int y = -1; y <= 3; y++) {

                BlockPos blockPos = origin.relative(dir, x).above(y);

                boolean border = false;

                if (x == -1 || x == 2 || y == -1 || y == 3) {
                    border = true;
                }

                // Portāla rāmja malās novieto sniega blokus.
                if (border) {level.setBlock(blockPos, Blocks.SNOW_BLOCK.defaultBlockState(), 3);
                }
            }
        }

        // Aizpilda portāla iekšpusi ar portāla blokiem.
        fillPortal(level, origin, axis);


        // Atgriež izveidotā portāla sākuma pozīciju.
        return origin;
    }



    // Aizpilda portāla iekšpusi ar portāla blokiem.
    private static void fillPortal(ServerLevel level, BlockPos origin, Direction.Axis axis) {

        // Nosaka bloku izvietošanas virzienu atbilstoši portāla orientācijai.
        Direction dir;

        if (axis == Direction.Axis.X) {
            dir = Direction.EAST;
        } else {
            dir = Direction.SOUTH;
        }

        // Izveido portāla bloka stāvokli ar norādīto orientāciju.
        BlockState portal = ModBlocks.FROZEN_PORTAL.defaultBlockState().setValue(FrozenPortalBlock.AXIS, axis);


        // Aizpilda portāla iekšpusi 2x3 bloku apgabalā.
        for (int x = 0; x < 2; x++) {
            for (int y = 0; y < 3; y++) {

                BlockPos blockPos = origin.relative(dir, x).above(y);

                level.setBlock(blockPos, portal, 3);
            }
        }
    }
}