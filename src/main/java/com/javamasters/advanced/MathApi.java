package com.javamasters.advanced;

/**
 * Lesson 132: Math, Random, and SecureRandom.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/math-api
 */
public class MathApi {
    public static void main(String[] args) {
        var random = new java.util.Random(42);
        System.out.println(Math.max(12, 7));
        System.out.println(Math.round(3.6));
        System.out.println(random.nextInt(100));
    }
}
