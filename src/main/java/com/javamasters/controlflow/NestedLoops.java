package com.javamasters.controlflow;

/**
 * Lesson 029: Nested Loops.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/nested-loops
 */
public class NestedLoops {
    public static void main(String[] args) {
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 3; column++) System.out.print(row * column + " ");
            System.out.println();
        }
    }
}
