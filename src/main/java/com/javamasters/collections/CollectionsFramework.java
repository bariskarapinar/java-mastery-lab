package com.javamasters.collections;

/**
 * Lesson 080: Java Collections Framework.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/collections-framework
 */
public class CollectionsFramework {
    public static void main(String[] args) {
        java.util.List<String> tasks = new java.util.ArrayList<>();
        tasks.add("design"); tasks.add("implement");
        java.util.Set<String> unique = new java.util.LinkedHashSet<>(tasks);
        java.util.Map<String, Integer> estimates = java.util.Map.of("design", 2, "implement", 5);
        System.out.println(tasks); System.out.println(unique); System.out.println(estimates.get("implement"));
    }
}
