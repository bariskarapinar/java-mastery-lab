package com.javamasters.foundation;

/**
 * Lesson 010: Console Output and Formatting.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/console-formatting
 */
public class ConsoleFormatting {
    public static void main(String[] args) {
        String product = "Keyboard";
        int quantity = 3;
        double unitPrice = 49.9;
        System.out.printf("%-12s | %2d | %8.2f%n", product, quantity, unitPrice);
        System.out.printf("Total: %.2f%n", quantity * unitPrice);
    }
}
