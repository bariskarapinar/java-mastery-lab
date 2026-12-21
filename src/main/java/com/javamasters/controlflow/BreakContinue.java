package com.javamasters.controlflow;

/**
 * Lesson 028: break and continue.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/break-continue
 */
public class BreakContinue {
    public static void main(String[] args) {
        for (int number = 1; number <= 8; number++) {
            if (number == 3) continue;
            if (number == 7) break;
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
