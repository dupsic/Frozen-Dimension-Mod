package com.example;

import com.example.item.custom.CryonitePickaxe;
import net.minecraft.core.BlockPos;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BFSTest {


    // Pārbauda, vai BFS algoritms atrod bloku, kurš ir savienots ar salauzto bloku.
    @Test
    void connectedBlocks() {
        Set<BlockPos> ores = Set.of(
                new BlockPos(0, 0, 0), // bloks, kurš tiek salauzts
                new BlockPos(1, 1, 1) // bloks, kurš ir diagonāli no pirmā bloka
        );

        // Tiek palaists BFS algoritms
        Set<BlockPos> found = CryonitePickaxe.findConnected(new BlockPos(0, 0, 0), ores::contains);

        // Pārbauda, vai tiek atrasti tieši 2 savienotie bloki
        assertEquals(2, found.size());
    }


    // Pārbauda, vai BFS algoritms neatrod bloku, kurš nav savienots ar salauzto bloku.
    @Test
    void blockOutside() {
        Set<BlockPos> ores = Set.of(
                new BlockPos(0, 0, 0), // bloks, kurš tiek salauzts
                new BlockPos(10, 0, 0) // bloks, kurš vispār nav savienots ar pārējiem
        );

        // Tiek palaists BFS algoritms
        Set<BlockPos> found = CryonitePickaxe.findConnected(new BlockPos(0, 0, 0), ores::contains);

        // Pārbauda, vai tiek atrasts tieši 1 bloks.
        assertEquals(1, found.size());
    }


    // Pārbauda, vai BFS algoritms ievēro maksimālo 128 bloku ierobežojumu.
    @Test
    void limitOfBlocks() {

        // Izveido 150 savienotu bloku ķēdi
        Set<BlockPos> ores = new HashSet<>();
        for (int x = 0; x < 150; x++) {
            ores.add(new BlockPos(x, 0, 0));
        }

        // Tiek palaists BFS algoritms
        Set<BlockPos> found = CryonitePickaxe.findConnected(new BlockPos(0, 0, 0), ores::contains);

        // Pārbauda, vai atrasto bloku skaits nepārsniedz 128
        assertEquals(128, found.size());
    }

}