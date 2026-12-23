package com.javamasters.collections;

/**
 * Lesson 084: LinkedHashSet.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/linkedhashset
 */
public class Linkedhashset {
    public static void main(String[] args) {
        java.util.Set<String> regions = new java.util.LinkedHashSet<>();
        regions.add("EU"); regions.add("US"); regions.add("EU"); regions.add("APAC");
        System.out.println(regions);
    }
}
