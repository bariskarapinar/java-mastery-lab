package com.javamasters.concurrency;

/**
 * Lesson 129: Virtual Threads (Java 21).
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/virtual-threads
 */
public class VirtualThreads {
    public static void main(String[] args) throws Exception {
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            var one = executor.submit(() -> "request-A");
            var two = executor.submit(() -> "request-B");
            System.out.println(one.get());
            System.out.println(two.get());
        }
    }
}
