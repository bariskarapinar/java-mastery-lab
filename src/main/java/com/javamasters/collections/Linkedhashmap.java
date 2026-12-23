package com.javamasters.collections;

/**
 * Lesson 087: LinkedHashMap.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/linkedhashmap
 */
public class Linkedhashmap {
    public static void main(String[] args) {
        java.util.Map<String, Integer> steps = new java.util.LinkedHashMap<>();
        steps.put("plan", 1); steps.put("build", 2); steps.put("test", 3);
        System.out.println(steps.keySet());
    }
}
