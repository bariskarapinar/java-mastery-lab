package com.javamasters.arraysstrings;

/**
 * Lesson 051: Unicode, UTF-16, and Code Points.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/unicode-codepoints
 */
public class UnicodeCodepoints {
    public static void main(String[] args) {
        String text = "A😀B";
        System.out.println("UTF-16 units: " + text.length());
        System.out.println("Code points: " + text.codePointCount(0, text.length()));
        text.codePoints().forEach(cp -> System.out.printf("U+%X ", cp));
    }
}
