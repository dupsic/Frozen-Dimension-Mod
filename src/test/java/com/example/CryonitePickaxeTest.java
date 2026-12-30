package com.example;

import com.example.item.custom.CryonitePickaxe;
import net.minecraft.core.BlockPos;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CryonitePickaxeTest {


    // vienību tests,
    @Test
    void findsConnectedBlocksIncludingDiagonal() {
        Set<BlockPos> ores = Set.of(
                new BlockPos(0, 0, 0), // bloks, kurš tiek salauzts
                new BlockPos(1, 1, 1), // bloks, kurš ir diagonāli, no pirmā bloka
                new BlockPos(10, 0, 0) // bloks, kurš vispār nav savienots ar pārējiem
        );

        // Tiek palaists BFS algoritms
        Set<BlockPos> found = CryonitePickaxe.findConnected(new BlockPos(0, 0, 0), ores::contains);

        // Tiek testēsts vai algoritms atrod tieši 2 blokus
        assertEquals(2, found.size());
    }

    @Test
    void respectsLimitOf128Blocks() {
        Set<BlockPos> ores = new HashSet<>();
        for (int x = 0; x < 150; x++) {
            ores.add(new BlockPos(x, 0, 0));
        }

        Set<BlockPos> found = CryonitePickaxe.findConnected(new BlockPos(0, 0, 0), ores::contains);
        assertEquals(128, found.size());
    }
}