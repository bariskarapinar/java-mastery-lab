package com.javamasters.foundation;

/**
 * Lesson 009: Console Input with Scanner.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/scanner-input
 */
public class ScannerInput {
    public static void main(String[] args) {
        try (var scanner = new java.util.Scanner(System.in)) {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();
            System.out.println("Next year: " + (age + 1));
        }
    }
}
