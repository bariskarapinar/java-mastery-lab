package com.javamasters.functional;

/**
 * Lesson 102: Method References.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/method-reference
 */
public class MethodReference {
    public static void main(String[] args) {
        java.util.List<String> names = java.util.List.of("Ada", "Grace", "Alan");
        names.stream().map(String::toUpperCase).forEach(System.out::println);
    }
}
