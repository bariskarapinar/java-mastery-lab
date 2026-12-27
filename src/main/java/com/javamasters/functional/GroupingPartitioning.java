package com.javamasters.functional;

/**
 * Lesson 105: Grouping and Partitioning.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/grouping-partitioning
 */
public class GroupingPartitioning {
    public static void main(String[] args) {
        var names = java.util.List.of("Ada", "Alan", "Grace", "Guido");
        var byLength = names.stream().collect(java.util.stream.Collectors.groupingBy(String::length));
        var shortNames = names.stream().collect(java.util.stream.Collectors.partitioningBy(n -> n.length() <= 4));
        System.out.println(byLength);
        System.out.println(shortNames);
    }
}
