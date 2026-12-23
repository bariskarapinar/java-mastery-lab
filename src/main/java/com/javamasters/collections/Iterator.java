package com.javamasters.collections;

/**
 * Lesson 091: Iterator and Safe Traversal.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/iterator
 */
public class Iterator {
    public static void main(String[] args) {
        var names = new java.util.ArrayList<>(java.util.List.of("Ada", "Bob", "Grace"));
        var iterator = names.iterator();
        while (iterator.hasNext()) if (iterator.next().startsWith("B")) iterator.remove();
        System.out.println(names);
    }
}
