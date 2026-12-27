package com.javamasters.functional;

/**
 * Lesson 107: Primitive Streams.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/primitive-streams
 */
public class PrimitiveStreams {
    public static void main(String[] args) {
        var average = java.util.stream.IntStream.rangeClosed(1, 5).average();
        int squares = java.util.stream.IntStream.rangeClosed(1, 4).map(n -> n * n).sum();
        System.out.println(average.orElseThrow());
        System.out.println(squares);
    }
}
