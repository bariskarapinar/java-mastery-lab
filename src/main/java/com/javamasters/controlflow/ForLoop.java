package com.javamasters.controlflow;

/**
 * Lesson 024: for Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/for-loop
 */
public class ForLoop {
    public static void main(String[] args) {
        int sum = 0;
        for (int number = 1; number <= 5; number++) sum += number;
        System.out.println("Sum: " + sum);
    }
}
