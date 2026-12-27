package com.javamasters.exceptions;

/**
 * Lesson 073: Multi-Catch.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/multi-catch
 */
public class MultiCatch {
    public static void main(String[] args) {
        String value = "not-a-number";
        try {
            int parsed = Integer.parseInt(value);
            System.out.println(100 / parsed);
        } catch (NumberFormatException | ArithmeticException error) {
            System.out.println("Cannot calculate: " + error.getClass().getSimpleName());
        }
    }
}
