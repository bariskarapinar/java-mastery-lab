package com.javamasters.foundation;

/**
 * Lesson 005: Primitive Data Types.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/primitive-types
 */
public class PrimitiveTypes {
    public static void main(String[] args) {
        byte level = 5;
        short room = 120;
        int population = 850_000;
        long distance = 12_500_000_000L;
        float ratio = 0.75F;
        double temperature = 21.625;
        char grade = 'A';
        boolean active = true;
        System.out.printf("%d %d %d %d %.2f %.3f %c %b%n", level, room, population, distance, ratio, temperature, grade, active);
    }
}
