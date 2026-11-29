package com.hashir.oop;

/**
 * Converts a number of minutes into hours and minutes.
 * Based on the Week 2 lab tasks (Task3 and Task4).
 */
public final class TimeConverter {

    private static final int MINUTES_PER_HOUR = 60;
    private static final int HOURS_PER_DAY = 24;

    private TimeConverter() {
        // utility class - not meant to be instantiated
    }

    /** Whole hours contained in the given minutes (e.g. 135 -> 2). */
    public static int totalHours(int minutes) {
        requireNonNegative(minutes);
        return minutes / MINUTES_PER_HOUR;
    }

    /** Minutes left over after removing whole hours (e.g. 135 -> 15). */
    public static int remainingMinutes(int minutes) {
        requireNonNegative(minutes);
        return minutes % MINUTES_PER_HOUR;
    }

    /** Hours as a decimal number (e.g. 90 -> 1.5). */
    public static double decimalHours(int minutes) {
        requireNonNegative(minutes);
        return minutes / (double) MINUTES_PER_HOUR;
    }

    /** Hour part on a 24-hour clock (e.g. 1500 minutes -> 1). */
    public static int hourOfDay(int minutes) {
        return totalHours(minutes) % HOURS_PER_DAY;
    }

    private static void requireNonNegative(int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Minutes cannot be negative: " + minutes);
        }
    }
}
