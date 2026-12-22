package com.javamasters.collections;

/**
 * Lesson 094: Generic Classes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/generic-classes
 */
public class GenericClasses {
    public static void main(String[] args) {
        Box<String> message = new Box<>("Type-safe Java");
        Box<Integer> answer = new Box<>(42);
        System.out.println(message.get());
        System.out.println(answer.get());
    }

static class Box<T> {
    private final T value;
    Box(T value) { this.value = value; }
    T get() { return value; }
}
}
