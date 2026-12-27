package com.javamasters.functional;

/**
 * Lesson 100: Function: Transforming Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/function
 */
public class Function {
    public static void main(String[] args) {
        java.util.function.Function<String, Integer> length = String::length;
        java.util.function.Function<Integer, Integer> twice = n -> n * 2;
        var pipeline = length.andThen(twice);
        System.out.println(pipeline.apply("Java"));
    }
}
