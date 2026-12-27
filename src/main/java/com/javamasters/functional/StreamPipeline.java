package com.javamasters.functional;

/**
 * Lesson 103: Stream Pipeline: Source, Intermediate, Terminal.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/stream-pipeline
 */
public class StreamPipeline {
    public static void main(String[] args) {
        var numbers = java.util.List.of(1, 2, 3, 4, 5, 6);
        int total = numbers.stream().filter(n -> n % 2 == 0).map(n -> n * n).mapToInt(Integer::intValue).sum();
        System.out.println(total);
    }
}
