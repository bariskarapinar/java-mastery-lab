package com.javamasters.oop;

/**
 * Lesson 071: Covariant Return Types.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/covariant-returns
 */
public class CovariantReturns {
    public static void main(String[] args) {
        Dog dog = new Dog();
        System.out.println(dog.create().getClass().getSimpleName());
    }

static class Animal { Animal create() { return new Animal(); } }
static class Dog extends Animal { @Override Dog create() { return new Dog(); } }
}
