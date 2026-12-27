package com.javamasters.functional;

/**
 * Lesson 098: Functional Interfaces.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/functional-interface
 */
public class FunctionalInterfaceLesson {
    public static void main(String[] args) {
        Greeting greeting = name -> "Hello, " + name;
        System.out.println(greeting.messageFor("Ada"));
    }

@FunctionalInterface
interface Greeting { String messageFor(String name); }
}
