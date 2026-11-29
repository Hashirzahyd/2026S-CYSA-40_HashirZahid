package com.hashir.oop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TimeConverterTest {

    @Test
    void splitsMinutesIntoHoursAndMinutes() {
        assertEquals(2, TimeConverter.totalHours(135));
        assertEquals(15, TimeConverter.remainingMinutes(135));
    }

    @Test
    void zeroMinutesGivesZero() {
        assertEquals(0, TimeConverter.totalHours(0));
        assertEquals(0, TimeConverter.remainingMinutes(0));
    }

    @Test
    void decimalHours() {
        assertEquals(1.5, TimeConverter.decimalHours(90), 1e-9);
    }

    @Test
    void hourOfDayWrapsAfter24Hours() {
        assertEquals(1, TimeConverter.hourOfDay(25 * 60));
    }

    @Test
    void negativeMinutesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> TimeConverter.totalHours(-1));
    }
}
