package com.javamasters.advanced;

/**
 * Lesson 141: JVM Runtime Memory Areas.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/jvm-memory-model
 */
public class JvmMemoryModel {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        long used = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Processors: " + runtime.availableProcessors());
        System.out.println("Max memory configured: " + (runtime.maxMemory() > 0));
        System.out.println("Used heap sample available: " + (used >= 0));
    }
}
