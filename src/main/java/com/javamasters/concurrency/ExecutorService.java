package com.javamasters.concurrency;

/**
 * Lesson 119: ExecutorService and Thread Pools.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/executor-service
 */
public class ExecutorService {
    public static void main(String[] args) throws Exception {
        try (var pool = java.util.concurrent.Executors.newFixedThreadPool(2)) {
            var tasks = java.util.List.of(
                pool.submit(() -> "catalog"),
                pool.submit(() -> "pricing"),
                pool.submit(() -> "inventory"));
            for (var task : tasks) System.out.println(task.get());
        }
    }
}
