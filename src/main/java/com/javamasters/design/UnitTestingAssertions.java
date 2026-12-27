package com.javamasters.design;

/**
 * Lesson 161: Unit Testing with JUnit Concepts.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/unit-testing-assertions
 */
public class UnitTestingAssertions {
    public static void main(String[] args) {
        int actual = calculateTotal(3, 1999);
        if (actual != 5997) throw new AssertionError("Expected 5997 but got " + actual);
        System.out.println("PASS: total calculation");
    }

static int calculateTotal(int quantity, int unitPriceCents) {
    if (quantity < 0 || unitPriceCents < 0) throw new IllegalArgumentException("negative input");
    return Math.multiplyExact(quantity, unitPriceCents);
}
}
