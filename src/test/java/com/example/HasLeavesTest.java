package com.example;

import com.example.item.custom.CryoniteAxe;
import net.minecraft.core.BlockPos;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HasLeavesTest {

    // Pārbauda, vai lapas tiek atrastas 5x5x5 apgabalā.
    @Test
    void leavesFound() {
        Set<BlockPos> logs = Set.of(new BlockPos(0, 0, 0)); // koka bloks
        Set<BlockPos> leaves = Set.of(new BlockPos(1, 1, -1)); // lapu bloks, kurš ir diagonāli no koka bloka

        assertTrue(CryoniteAxe.hasLeavesNearby(logs, leaves::contains));
    }


    // Pārbauda, vai lapas ārpus 5x5x5 apgabala netiek atrastas.
    @Test
    void leavesNotFound() {
        Set<BlockPos> logs = Set.of(new BlockPos(0, 0, 0)); // koka bloks
        Set<BlockPos> leaves = Set.of(new BlockPos(3, 0, 0)); // lapu bloks ārpus 5x5x5 apgabala

        assertFalse(CryoniteAxe.hasLeavesNearby(logs, leaves::contains));
    }

    // Pārbauda, vai lapas tiek atrastas 5x5x5 apgabala robežās.
    @Test
    void cornerLeavesFound() {
        Set<BlockPos> logs = Set.of(new BlockPos(0, 0, 0)); // koka bloks
        Set<BlockPos> leaves = Set.of(new BlockPos(2, 2, -2)); // lapu bloks, kas atrodas uz 5x5x5 apgabala robežas

        assertTrue(CryoniteAxe.hasLeavesNearby(logs, leaves::contains));
    }

}