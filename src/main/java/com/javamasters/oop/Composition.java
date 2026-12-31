package com.javamasters.oop;

/**
 * Lesson 065: Composition over Inheritance.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/composition
 */
public class Composition {
    public static void main(String[] args) {
        Car car = new Car(new Engine("Electric"));
        car.start();
    }

static class Engine {
    private final String type;
    Engine(String type) { this.type = type; }
    void start() { System.out.println(type + " engine started"); }
}
static class Car {
    private final Engine engine;
    Car(Engine engine) { this.engine = engine; }
    void start() { engine.start(); }
}
}
