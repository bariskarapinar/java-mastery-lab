package com.javamasters.foundation;

/**
 * Lesson 008: final and Constants.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/final-constants
 */
public class FinalConstants {
    public static void main(String[] args) {
        final int MAX_ATTEMPTS = 4;
        final StringBuilder label = new StringBuilder("Order");
        label.append(" #42");
        System.out.println(MAX_ATTEMPTS);
        System.out.println(label);
    }
}
