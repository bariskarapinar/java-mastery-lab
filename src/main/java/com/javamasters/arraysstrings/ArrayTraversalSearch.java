package com.javamasters.arraysstrings;

/**
 * Lesson 041: Array Traversal and Search.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/array-traversal-search
 */
public class ArrayTraversalSearch {
    public static void main(String[] args) {
        int[] values = {8, 3, 11, 6, 11};
        int target = 6, foundAt = -1;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { foundAt = i; break; }
        }
        System.out.println("Found at: " + foundAt);
    }
}
