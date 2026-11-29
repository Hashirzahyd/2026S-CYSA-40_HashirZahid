package com.hashir.oop;

import java.util.Arrays;

/**
 * Marksheet for one student roll number across several subjects.
 * Based on the Week 4 Task 3 lab (Marksheet menu program).
 */
public class Marksheet {

    private static final int MAX_MARKS_PER_SUBJECT = 100;

    private final int rollNum;
    private final String[] subjects;
    private final int[] marks;

    public Marksheet(int rollNum, String[] subjects) {
        if (subjects == null || subjects.length == 0) {
            throw new IllegalArgumentException("At least one subject is required");
        }
        this.rollNum = rollNum;
        this.subjects = subjects.clone();
        this.marks = new int[subjects.length];
    }

    public int getRollNum() {
        return rollNum;
    }

    /** Sets the marks (0-100) for the subject at the given position. */
    public void setMarks(int subjectIndex, int value) {
        if (subjectIndex < 0 || subjectIndex >= subjects.length) {
            throw new IllegalArgumentException("No subject at index " + subjectIndex);
        }
        if (value < 0 || value > MAX_MARKS_PER_SUBJECT) {
            throw new IllegalArgumentException("Marks must be between 0 and 100: " + value);
        }
        marks[subjectIndex] = value;
    }

    public int getMarks(int subjectIndex) {
        return marks[subjectIndex];
    }

    public int getTotal() {
        return Arrays.stream(marks).sum();
    }

    public double getPercentage() {
        return getTotal() * 100.0 / (subjects.length * MAX_MARKS_PER_SUBJECT);
    }

    /** Text version of the marksheet, one subject per line. */
    public String display() {
        StringBuilder sb = new StringBuilder("Roll No: " + rollNum + " Marksheet\n");
        for (int i = 0; i < subjects.length; i++) {
            sb.append(subjects[i]).append(": ").append(marks[i]).append('\n');
        }
        return sb.toString();
    }
}
