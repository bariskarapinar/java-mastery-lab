package com.javamasters.controlflow;

/**
 * Lesson 025: while Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/while-loop
 */
public class WhileLoop {
    public static void main(String[] args) {
        int remaining = 3;
        while (remaining > 0) {
            System.out.println("Remaining: " + remaining);
            remaining--;
        }
    }
}
