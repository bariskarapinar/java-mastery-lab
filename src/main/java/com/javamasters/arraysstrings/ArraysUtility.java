package com.javamasters.arraysstrings;

/**
 * Lesson 043: Arrays Utility Class.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/arrays-utility
 */
public class ArraysUtility {
    public static void main(String[] args) {
        int[] numbers = {9, 2, 7, 4};
        java.util.Arrays.sort(numbers);
        System.out.println(java.util.Arrays.toString(numbers));
        System.out.println(java.util.Arrays.binarySearch(numbers, 7));
    }
}
