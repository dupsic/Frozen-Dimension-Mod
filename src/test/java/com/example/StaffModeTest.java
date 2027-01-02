package com.example;

import com.example.item.custom.CryoniteStaff.CryoniteStaffLogic;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StaffModeTest {

    // Pārbauda Cryonite zizļa režīmu pārslēgšanu.
    @Test
    void cryoniteStaffCyclesModes() {
        assertEquals(1, CryoniteStaffLogic.nextMode(0, 2));
        assertEquals(0, CryoniteStaffLogic.nextMode(1, 2));
    }

    // Pārbauda Ember zizļa režīmu pārslēgšanu.
    @Test
    void emberStaffCyclesModes() {
        assertEquals(1, CryoniteStaffLogic.nextMode(0, 3));
        assertEquals(2, CryoniteStaffLogic.nextMode(1, 3));
        assertEquals(0, CryoniteStaffLogic.nextMode(2, 3));
    }

    // Pārbauda, vai režīma pārslēgšana izpildās ātrāk par 500 ms.
    @Test
    void modeSwitchPerformance() {
        long startTime = System.nanoTime();

        int next = CryoniteStaffLogic.nextMode(0, 2);

        long durationMs = (System.nanoTime() - startTime) / 1_000_000;
        System.out.println("Režīma pārslēgšanas laiks: " + durationMs + " ms");

        assertEquals(1, next);
        assertTrue(durationMs < 500, "Pārslēgšana bija pārāk lēna: " + durationMs + " ms");
    }
}