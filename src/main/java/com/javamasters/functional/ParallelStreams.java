package com.javamasters.functional;

/**
 * Lesson 108: Parallel Streams.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/parallel-streams
 */
public class ParallelStreams {
    public static void main(String[] args) {
        long sum = java.util.stream.LongStream.rangeClosed(1, 1_000_000).parallel().sum();
        System.out.println(sum);
    }
}
