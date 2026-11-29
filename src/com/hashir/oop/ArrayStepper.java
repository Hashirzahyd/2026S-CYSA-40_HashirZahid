package com.hashir.oop;

import java.util.Arrays;

/**
 * Reads values from an array between a start and stop index using a step size.
 * Based on the Week 2 array lab tasks (Array_task and Task5).
 */
public final class ArrayStepper {

    private ArrayStepper() {
        // utility class - not meant to be instantiated
    }

    /**
     * Returns the elements from {@code start} up to and including {@code stop},
     * moving {@code step} positions each time.
     *
     * @throws IllegalArgumentException if step is not positive, start is after
     *                                  stop, or an index is outside the array
     */
    public static int[] sliceInclusive(int[] data, int start, int stop, int step) {
        if (step <= 0) {
            throw new IllegalArgumentException("Step must be positive: " + step);
        }
        if (start < 0 || stop >= data.length) {
            throw new IllegalArgumentException(
                    "Indexes must be within 0.." + (data.length - 1));
        }
        if (start > stop) {
            throw new IllegalArgumentException("Start index cannot be after stop index");
        }
        int count = (stop - start) / step + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = data[start + i * step];
        }
        return result;
    }

    /** Sum of the values selected by {@link #sliceInclusive(int[], int, int, int)}. */
    public static int sum(int[] data, int start, int stop, int step) {
        return Arrays.stream(sliceInclusive(data, start, stop, step)).sum();
    }
}
