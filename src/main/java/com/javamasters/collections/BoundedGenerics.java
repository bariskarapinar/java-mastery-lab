package com.javamasters.collections;

/**
 * Lesson 095: Bounded Type Parameters.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/bounded-generics
 */
public class BoundedGenerics {
    public static void main(String[] args) {
        System.out.println(sumNumbers(java.util.List.of(1, 2, 3)));
        System.out.println(sumNumbers(java.util.List.of(1.5, 2.5)));
    }

static <T extends Number> double sumNumbers(java.util.List<T> values) {
    double total = 0;
    for (T value : values) total += value.doubleValue();
    return total;
}
}
