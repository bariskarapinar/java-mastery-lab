package com.javamasters.collections;

/**
 * Lesson 093: Comparator and Custom Ordering.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/comparator
 */
public class Comparator {
    public static void main(String[] args) {
        var names = new java.util.ArrayList<>(java.util.List.of("Grace", "Ada", "Alan"));
        names.sort(java.util.Comparator.comparingInt(String::length).thenComparing(java.util.Comparator.naturalOrder()));
        System.out.println(names);
    }
}
