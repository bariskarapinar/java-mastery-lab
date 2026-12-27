package com.javamasters.exceptions;

/**
 * Lesson 072: try / catch Exception Handling.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/try-catch
 */
public class TryCatch {
    public static void main(String[] args) {
        String raw = "42x";
        try {
            int value = Integer.parseInt(raw);
            System.out.println(value);
        } catch (NumberFormatException error) {
            System.out.println("Invalid integer: " + raw);
        }
    }
}
