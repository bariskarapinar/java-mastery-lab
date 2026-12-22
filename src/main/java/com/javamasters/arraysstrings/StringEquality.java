package com.javamasters.arraysstrings;

/**
 * Lesson 045: String Equality: == vs equals.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/string-equality
 */
public class StringEquality {
    public static void main(String[] args) {
        String first = new String("Java");
        String second = new String("Java");
        System.out.println(first == second);
        System.out.println(first.equals(second));
        System.out.println(first.equalsIgnoreCase("JAVA"));
    }
}
