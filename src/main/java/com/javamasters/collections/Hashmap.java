package com.javamasters.collections;

/**
 * Lesson 086: HashMap.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/hashmap
 */
public class Hashmap {
    public static void main(String[] args) {
        java.util.Map<String, Integer> inventory = new java.util.HashMap<>();
        inventory.put("BOOK", 12); inventory.put("PEN", 40);
        inventory.merge("BOOK", 3, Integer::sum);
        System.out.println(inventory.get("BOOK"));
        System.out.println(inventory.getOrDefault("BAG", 0));
    }
}
