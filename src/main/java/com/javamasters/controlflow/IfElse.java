package com.javamasters.controlflow;

/**
 * Lesson 021: if / else Decision Making.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/if-else
 */
public class IfElse {
    public static void main(String[] args) {
        int score = 86;
        if (score >= 90) System.out.println("A");
        else if (score >= 80) System.out.println("B");
        else if (score >= 70) System.out.println("C");
        else System.out.println("Needs improvement");
    }
}
