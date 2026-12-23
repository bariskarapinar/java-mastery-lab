package com.javamasters.advanced;

/**
 * Lesson 147: UUIDs and Identifiers.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/uuid
 */
public class Uuid {
    public static void main(String[] args) {
        var id = java.util.UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println(id);
        System.out.println(id.version());
    }
}
