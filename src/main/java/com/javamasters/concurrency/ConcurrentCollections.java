package com.javamasters.concurrency;

/**
 * Lesson 126: Concurrent Collections.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/concurrent-collections
 */
public class ConcurrentCollections {
    public static void main(String[] args) {
        var counts = new java.util.concurrent.ConcurrentHashMap<String, java.util.concurrent.atomic.LongAdder>();
        counts.computeIfAbsent("java", key -> new java.util.concurrent.atomic.LongAdder()).increment();
        counts.computeIfAbsent("java", key -> new java.util.concurrent.atomic.LongAdder()).increment();
        System.out.println(counts.get("java").sum());
    }
}
