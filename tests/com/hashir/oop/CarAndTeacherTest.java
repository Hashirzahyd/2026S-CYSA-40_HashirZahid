package com.hashir.oop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CarAndTeacherTest {

    @Test
    void compositionCarCreatesItsOwnEngine() {
        Car car = new Car();
        assertNotNull(car.getEngine());
        assertFalse(car.getEngine().isRunning());
        assertEquals("Car's Driving", car.drive());
        assertTrue(car.getEngine().isRunning());
    }

    @Test
    void aggregationCarUsesTheEngineItWasGiven() {
        Engine engine = new Engine();
        Car car = new Car(engine);
        assertSame(engine, car.getEngine());
        car.drive();
        assertTrue(engine.isRunning());
        engine.stop();
        assertFalse(engine.isRunning());
    }

    @Test
    void nullEngineIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Car(null));
    }

    @Test
    void teacherDescribesAssociatedStudent() {
        Student student = new Student("Hashir", 19, "40");
        Teacher teacher = new Teacher(student);
        assertSame(student, teacher.getStudent());
        assertEquals(student.toString(), teacher.describeStudent());
    }

    @Test
    void teacherWithoutStudentSaysSo() {
        assertEquals("No student assigned", new Teacher(null).describeStudent());
    }
}
