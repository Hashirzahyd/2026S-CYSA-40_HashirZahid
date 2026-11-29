package com.hashir.oop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StudentTest {

    @Test
    void gettersReturnConstructorValues() {
        Student s = new Student("Hashir Zahid", 19, "2026(S)-CYS-40");
        assertEquals("Hashir Zahid", s.getName());
        assertEquals(19, s.getAge());
        assertEquals("2026(S)-CYS-40", s.getRoll());
    }

    @Test
    void settersUpdateValues() {
        Student s = new Student("Hashir", 19, "40");
        s.setName("Hashir Zahid");
        s.setAge(20);
        assertEquals("Hashir Zahid", s.getName());
        assertEquals(20, s.getAge());
    }

    @Test
    void invalidValuesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Student("", 19, "40"));
        assertThrows(IllegalArgumentException.class, () -> new Student("Hashir", 0, "40"));
        assertThrows(IllegalArgumentException.class, () -> new Student("Hashir", 19, " "));
    }

    @Test
    void toStringContainsAllFields() {
        String text = new Student("Hashir", 19, "40").toString();
        assertTrue(text.contains("Hashir") && text.contains("19") && text.contains("40"));
    }
}
