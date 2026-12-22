package com.javamasters.exceptions;

/**
 * Lesson 074: finally Block.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/finally
 */
public class Finally {
    public static void main(String[] args) {
        try {
            System.out.println("Work started");
            throw new IllegalStateException("simulated failure");
        } catch (IllegalStateException error) {
            System.out.println("Handled");
        } finally {
            System.out.println("Cleanup path");
        }
    }
}
