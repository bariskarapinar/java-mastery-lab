package com.javamasters.arraysstrings;

/**
 * Lesson 042: Multidimensional and Jagged Arrays.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/multidimensional-arrays
 */
public class MultidimensionalArrays {
    public static void main(String[] args) {
        int[][] grid = {{1, 2, 3}, {4, 5}, {6, 7, 8, 9}};
        for (int[] row : grid) System.out.println(java.util.Arrays.toString(row));
    }
}
