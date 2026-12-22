package com.javamasters.arraysstrings;

/**
 * Lesson 048: String Formatting and Locale.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/formatting-locale
 */
public class FormattingLocale {
    public static void main(String[] args) {
        String us = String.format(java.util.Locale.US, "%,.2f", 12345.6);
        String de = String.format(java.util.Locale.GERMANY, "%,.2f", 12345.6);
        System.out.println(us);
        System.out.println(de);
    }
}
