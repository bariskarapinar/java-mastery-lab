package com.javamasters.methods;

/**
 * Lesson 034: Recursion and Base Cases.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/recursion
 */
public class Recursion {
    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(sumTo(4));
    }

static long factorial(int n) {
    if (n < 0) throw new IllegalArgumentException("Negative input");
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}
static int sumTo(int n) { return n <= 0 ? 0 : n + sumTo(n - 1); }
}
