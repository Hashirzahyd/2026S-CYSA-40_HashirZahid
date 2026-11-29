package com.hashir.oop;

/**
 * An engine that can be started. Used by {@link Car} to show aggregation
 * and composition (Week 5 labs).
 */
public class Engine {

    private boolean running;

    public void start() {
        running = true;
    }

    public void stop() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }
}
