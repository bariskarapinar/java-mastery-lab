package com.javamasters.collections;

/**
 * Lesson 096: Wildcards and PECS.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/wildcards-pecs
 */
public class WildcardsPecs {
    public static void main(String[] args) {
        java.util.List<Integer> source = java.util.List.of(2, 4, 6);
        java.util.List<Number> destination = new java.util.ArrayList<>();
        copyValues(source, destination);
        System.out.println(destination);
    }

static <T> void copyValues(java.util.List<? extends T> from, java.util.List<? super T> to) {
    for (T value : from) to.add(value);
}
}
