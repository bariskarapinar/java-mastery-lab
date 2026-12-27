package com.javamasters.functional;

/**
 * Lesson 097: Lambda Expressions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/lambda
 */
public class Lambda {
    public static void main(String[] args) {
        java.util.List<String> names = java.util.List.of("ada", "grace", "alan");
        names.forEach(name -> System.out.println(name.toUpperCase()));
    }
}
