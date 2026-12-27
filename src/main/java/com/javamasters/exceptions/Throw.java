package com.javamasters.exceptions;

/**
 * Lesson 075: throw and Exception Objects.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/throw
 */
public class Throw {
    public static void main(String[] args) {
        try { validateAge(15); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
    }

static void validateAge(int age) {
    if (age < 18) throw new IllegalArgumentException("Age must be at least 18");
}
}
