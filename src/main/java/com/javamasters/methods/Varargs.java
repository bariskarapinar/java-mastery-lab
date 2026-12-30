package com.javamasters.methods;

/**
 * Lesson 035: Variable-Arity Parameters.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/varargs
 */
public class Varargs {
    public static void main(String[] args) {
        System.out.println(sum(2, 4, 6));
        System.out.println(sum());
    }

static int sum(int... values) {
    int total = 0;
    for (int value : values) total += value;
    return total;
}
}
