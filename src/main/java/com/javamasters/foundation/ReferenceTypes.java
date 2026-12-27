package com.javamasters.foundation;

/**
 * Lesson 006: Reference Types and Object References.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/reference-types
 */
public class ReferenceTypes {
    public static void main(String[] args) {
        StringBuilder first = new StringBuilder("Java");
        StringBuilder second = first;
        second.append(" mastery");
        System.out.println(first);
        System.out.println(first == second);
    }
}
