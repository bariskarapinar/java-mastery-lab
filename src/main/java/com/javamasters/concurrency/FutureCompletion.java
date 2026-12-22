package com.javamasters.concurrency;

/**
 * Lesson 120: Future, Cancellation, and Timeouts.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/future-completion
 */
public class FutureCompletion {
    public static void main(String[] args) throws Exception {
        try (var pool = java.util.concurrent.Executors.newSingleThreadExecutor()) {
            var future = pool.submit(() -> 21 * 2);
            System.out.println(future.get(2, java.util.concurrent.TimeUnit.SECONDS));
            System.out.println(future.isDone());
        }
    }
}
