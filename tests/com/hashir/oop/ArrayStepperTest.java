package com.hashir.oop;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ArrayStepperTest {

    private final int[] data = {2, 4, 5, 3, 6, 32, 78, 6, 54, 9, 8, 12};

    @Test
    void everySecondElementIncludingStop() {
        assertArrayEquals(new int[]{4, 3, 32, 6, 9}, ArrayStepper.sliceInclusive(data, 1, 9, 2));
    }

    @Test
    void stepOneReturnsWholeRange() {
        assertArrayEquals(new int[]{5, 3, 6}, ArrayStepper.sliceInclusive(data, 2, 4, 1));
    }

    @Test
    void sumOfSelectedValues() {
        assertEquals(54, ArrayStepper.sum(data, 1, 9, 2));
    }

    @Test
    void invalidArgumentsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> ArrayStepper.sliceInclusive(data, 0, 5, 0));
        assertThrows(IllegalArgumentException.class, () -> ArrayStepper.sliceInclusive(data, 5, 2, 1));
        assertThrows(IllegalArgumentException.class, () -> ArrayStepper.sliceInclusive(data, 0, 12, 1));
        assertThrows(IllegalArgumentException.class, () -> ArrayStepper.sliceInclusive(data, -1, 3, 1));
    }
}
