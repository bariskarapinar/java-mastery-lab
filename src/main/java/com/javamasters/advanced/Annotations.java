package com.javamasters.advanced;

/**
 * Lesson 137: Annotations and Metadata.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/annotations
 */
public class Annotations {
    public static void main(String[] args) {
        System.out.println(Mapper.class.isAnnotationPresent(FunctionalInterface.class));
    }

@Deprecated(since = "2.0", forRemoval = false)
static void oldApi() { }
@FunctionalInterface
interface Mapper<T, R> { R map(T value); }
}
