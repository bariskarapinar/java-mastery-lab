package com.javamasters.collections;

/**
 * Lesson 085: TreeSet and Sorted Sets.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/treeset
 */
public class Treeset {
    public static void main(String[] args) {
        java.util.NavigableSet<Integer> levels = new java.util.TreeSet<>();
        levels.addAll(java.util.List.of(30, 10, 20, 40));
        System.out.println(levels);
        System.out.println(levels.floor(25) + " / " + levels.higher(25));
    }
}
