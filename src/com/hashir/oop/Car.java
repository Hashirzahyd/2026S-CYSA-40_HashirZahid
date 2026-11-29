package com.hashir.oop;

/**
 * A car that has an {@link Engine}.
 *
 * <ul>
 *   <li>{@link #Car()} - <b>composition</b>: the car creates and owns its engine.</li>
 *   <li>{@link #Car(Engine)} - <b>aggregation</b>: an existing engine is passed in
 *       and can exist independently of the car.</li>
 * </ul>
 * Based on the Week 5 Task 2 and Task 3 labs.
 */
public class Car {

    private final Engine engine;

    /** Composition: the Car builds its own Engine. */
    public Car() {
        this.engine = new Engine();
    }

    /** Aggregation: the Engine is supplied from outside. */
    public Car(Engine engine) {
        if (engine == null) {
            throw new IllegalArgumentException("Engine cannot be null");
        }
        this.engine = engine;
    }

    /** Starts the engine and returns a message describing what happened. */
    public String drive() {
        engine.start();
        return "Car's Driving";
    }

    public Engine getEngine() {
        return engine;
    }
}
