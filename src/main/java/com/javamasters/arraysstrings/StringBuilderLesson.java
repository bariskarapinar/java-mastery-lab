package com.javamasters.arraysstrings;

/**
 * Lesson 046: StringBuilder for Mutable Text.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/string-builder
 */
public class StringBuilderLesson {
    public static void main(String[] args) {
        StringBuilder report = new StringBuilder();
        for (int n = 1; n <= 3; n++) report.append("Lesson ").append(n).append('\n');
        System.out.print(report);
    }
}
