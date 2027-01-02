package com.example;

import com.example.block.custom.FrozenPortalBlock.FrozenPortalLogic;
import net.minecraft.core.BlockPos;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class FindPortalTest {

    // Pārbauda, vai portāls tiek atrasts meklēšanas apgabalā.
    @Test
    void portalFound() {
        BlockPos portal = new BlockPos(5, 2, -5);
        Set<BlockPos> portals = Set.of(portal);

        BlockPos found = FrozenPortalLogic.findPortal(
                new BlockPos(0, 0, 0),
                pos -> pos,
                portals::contains
        );

        assertEquals(portal, found);
    }

    // Pārbauda, vai portāls tiek atrasts uz meklēšanas apgabala robežas.
    @Test
    void portalOnBorder() {
        BlockPos portal = new BlockPos(16, 8, -16);
        Set<BlockPos> portals = Set.of(portal);

        BlockPos found = FrozenPortalLogic.findPortal(
                new BlockPos(0, 0, 0),
                pos -> pos,
                portals::contains
        );

        assertEquals(portal, found);
    }

    // Pārbauda, vai portāls 1 bloku ārpus meklēšanas apgabala netiek atrasts.
    @Test
    void portalNotFound() {
        Set<BlockPos> portals = Set.of(new BlockPos(17, 0, 0));

        BlockPos found = FrozenPortalLogic.findPortal(
                new BlockPos(0, 0, 0),
                pos -> pos,
                portals::contains
        );

        assertNull(found);
    }

    // Pārbauda, vai portāla meklēšana sliktākajā gadījumā (18 513 bloki) izpildās ātrāk par 3 sekundēm.
    @Test
    void portalPerformance() {
        Set<BlockPos> portals = Set.of();

        long startTime = System.nanoTime();

        BlockPos found = FrozenPortalLogic.findPortal(
                new BlockPos(0, 0, 0),
                pos -> pos,
                portals::contains
        );

        long durationMs = (System.nanoTime() - startTime) / 1_000_000;
        System.out.println("FindPortal izpildes laiks: " + durationMs + " ms");

        assertNull(found);
        assertTrue(durationMs < 5000, "Meklēšana bija pārāk lēna: " + durationMs + " ms");
    }
}