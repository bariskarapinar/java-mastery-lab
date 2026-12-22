package com.javamasters.arraysstrings;

/**
 * Lesson 044: String Immutability.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/string-immutability
 */
public class StringImmutability {
    public static void main(String[] args) {
        String original = "java";
        String upper = original.toUpperCase();
        String replaced = original.replace("a", "o");
        System.out.println(original + " / " + upper + " / " + replaced);
    }
}
