package com.javamasters.controlflow;

/**
 * Lesson 023: switch Expressions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/switch-expression
 */
public class SwitchExpression {
    public static void main(String[] args) {
        int month = 2;
        int days = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 28;
            default -> throw new IllegalArgumentException("Invalid month");
        };
        System.out.println(days);
    }
}
