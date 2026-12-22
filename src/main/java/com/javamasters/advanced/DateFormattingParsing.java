package com.javamasters.advanced;

/**
 * Lesson 135: Date Formatting and Parsing.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/date-formatting-parsing
 */
public class DateFormattingParsing {
    public static void main(String[] args) {
        var formatter = java.time.format.DateTimeFormatter.ofPattern("dd.MM.uuuu");
        var date = java.time.LocalDate.parse("21.12.2026", formatter);
        System.out.println(date.format(java.time.format.DateTimeFormatter.ISO_LOCAL_DATE));
    }
}
