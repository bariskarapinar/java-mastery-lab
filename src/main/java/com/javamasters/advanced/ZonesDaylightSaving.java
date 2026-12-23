package com.javamasters.advanced;

/**
 * Lesson 134: Time Zones and Daylight-Saving Rules.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/zones-daylight-saving
 */
public class ZonesDaylightSaving {
    public static void main(String[] args) {
        var meeting = java.time.ZonedDateTime.of(2026, 12, 21, 10, 0, 0, 0, java.time.ZoneId.of("Europe/Istanbul"));
        System.out.println(meeting);
        System.out.println(meeting.toInstant());
    }
}
