package com.javamasters.advanced;

/**
 * Lesson 133: Date and Time API.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/date-time-api
 */
public class DateTimeApi {
    public static void main(String[] args) {
        var date = java.time.LocalDate.of(2026, 12, 21);
        var nextWeek = date.plusWeeks(1);
        var instant = java.time.Instant.parse("2026-12-21T12:00:00Z");
        System.out.println(nextWeek);
        System.out.println(instant);
    }
}
