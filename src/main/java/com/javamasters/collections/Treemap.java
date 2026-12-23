package com.javamasters.collections;

/**
 * Lesson 088: TreeMap.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/treemap
 */
public class Treemap {
    public static void main(String[] args) {
        java.util.NavigableMap<Integer, String> grades = new java.util.TreeMap<>();
        grades.put(90, "A"); grades.put(70, "C"); grades.put(80, "B");
        System.out.println(grades);
        System.out.println(grades.floorEntry(85));
    }
}
