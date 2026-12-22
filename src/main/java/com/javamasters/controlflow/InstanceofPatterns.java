package com.javamasters.controlflow;

/**
 * Lesson 030: Pattern Matching for instanceof.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/instanceof-patterns
 */
public class InstanceofPatterns {
    public static void main(String[] args) {
        Object candidate = "Java 21";
        if (candidate instanceof String text && text.length() > 3) {
            System.out.println(text.toUpperCase());
        } else {
            System.out.println("Not a sufficiently long string");
        }
    }
}
