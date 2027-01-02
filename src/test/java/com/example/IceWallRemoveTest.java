package com.example;

import com.example.item.custom.CryoniteStaff;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IceWallRemoveTest {
    // Pārbauda, vai ledus bloks noņemts pirms 100 tiku beigām.
    @Test
    void beforeTimer() {
        assertFalse(CryoniteStaff.CryoniteStaffLogic.shouldRemoveIce(99, 100));
    }

    // Pārbauda, vai ledus bloks tiek noņemts tieši uz 100 tikiem.
    @Test
    void atTimer() {
        assertTrue(CryoniteStaff.CryoniteStaffLogic.shouldRemoveIce(100, 100));
    }

    // Pārbauda, vai ledus bloks tiek noņemts pēc 100 tiku beigām.
    @Test
    void afterTimer() {
        assertTrue(CryoniteStaff.CryoniteStaffLogic.shouldRemoveIce(105, 100));
    }
}