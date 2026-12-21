package com.javamasters.advanced;

/**
 * Lesson 145: Assertions and Defensive Validation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/assertions
 */
public class Assertions {
    public static void main(String[] args) {
        int quantity = 3;
        assert quantity > 0 : "quantity must be positive";
        System.out.println("Invariant holds");
    }
}
