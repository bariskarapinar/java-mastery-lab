package com.javamasters.functional;

/**
 * Lesson 104: Collectors and Reduction.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/collectors-reduction
 */
public class CollectorsReduction {
    public static void main(String[] args) {
        var names = java.util.List.of("Ada", "Grace", "Alan");
        String joined = names.stream().collect(java.util.stream.Collectors.joining(", "));
        var lengths = names.stream().map(String::length).collect(java.util.stream.Collectors.toList());
        System.out.println(joined);
        System.out.println(lengths);
    }
}
