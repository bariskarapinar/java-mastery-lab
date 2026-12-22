package com.javamasters.controlflow;

/**
 * Lesson 026: do / while Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/do-while
 */
public class DoWhile {
    public static void main(String[] args) {
        int attempt = 0;
        do {
            attempt++;
            System.out.println("Attempt " + attempt);
        } while (attempt < 3);
    }
}
