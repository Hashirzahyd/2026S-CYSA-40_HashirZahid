package com.hashir.oop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MarksheetTest {

    private Marksheet sheet;

    @BeforeEach
    void setUp() {
        sheet = new Marksheet(41, new String[]{"Maths", "English", "Science", "Urdu"});
    }

    @Test
    void newMarksheetStartsAtZero() {
        assertEquals(41, sheet.getRollNum());
        assertEquals(0, sheet.getTotal());
        assertEquals(0.0, sheet.getPercentage(), 1e-9);
    }

    @Test
    void totalAndPercentageAreCalculated() {
        sheet.setMarks(0, 80);
        sheet.setMarks(1, 75);
        sheet.setMarks(2, 90);
        sheet.setMarks(3, 70);
        assertEquals(315, sheet.getTotal());
        assertEquals(78.75, sheet.getPercentage(), 1e-9);
    }

    @Test
    void displayListsEverySubject() {
        sheet.setMarks(0, 80);
        String text = sheet.display();
        assertTrue(text.contains("Roll No: 41"));
        assertTrue(text.contains("Maths: 80"));
        assertTrue(text.contains("Urdu: 0"));
    }

    @Test
    void invalidMarksOrIndexAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> sheet.setMarks(0, 101));
        assertThrows(IllegalArgumentException.class, () -> sheet.setMarks(0, -1));
        assertThrows(IllegalArgumentException.class, () -> sheet.setMarks(4, 50));
    }

    @Test
    void emptySubjectListIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Marksheet(1, new String[0]));
    }
}
