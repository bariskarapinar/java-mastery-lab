package com.javamasters.concurrency;

/**
 * Lesson 122: synchronized and Intrinsic Locks.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/synchronization
 */
public class Synchronization {
    public static void main(String[] args) throws Exception {
        class Counter {
            private int value;
            synchronized void increment() { value++; }
            synchronized int value() { return value; }
        }
        var counter = new Counter();
        try (var pool = java.util.concurrent.Executors.newFixedThreadPool(4)) {
            for (int i = 0; i < 1_000; i++) pool.submit(counter::increment);
            pool.shutdown();
            if (!pool.awaitTermination(5, java.util.concurrent.TimeUnit.SECONDS)) throw new IllegalStateException("Timed out");
        }
        System.out.println(counter.value());
    }
}
