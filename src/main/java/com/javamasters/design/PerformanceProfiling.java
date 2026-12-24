package com.javamasters.design;

/**
 * Lesson 164: Performance Measurement and Profiling.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/performance-profiling
 */
public class PerformanceProfiling {
    public static void main(String[] args) {
        long start = System.nanoTime();
        long checksum = 0;
        for (int i = 0; i < 1_000_000; i++) checksum += i;
        long elapsed = System.nanoTime() - start;
        System.out.println("checksum=" + checksum);
        System.out.println("elapsedNanos=" + (elapsed >= 0));
    }
}
