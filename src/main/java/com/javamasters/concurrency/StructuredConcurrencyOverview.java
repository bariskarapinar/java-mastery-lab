package com.javamasters.concurrency;

/**
 * Lesson 130: Structured Concurrency: Design Concept.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/structured-concurrency-overview
 */
public class StructuredConcurrencyOverview {
    public static void main(String[] args) throws Exception {
        var tasks = java.util.List.of("profile", "orders", "recommendations");
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            var futures = tasks.stream().map(name -> executor.submit(() -> "loaded " + name)).toList();
            for (var future : futures) System.out.println(future.get());
        }
    }
}
