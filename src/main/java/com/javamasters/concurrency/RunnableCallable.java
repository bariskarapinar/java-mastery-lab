package com.javamasters.concurrency;

/**
 * Lesson 118: Runnable and Callable.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/runnable-callable
 */
public class RunnableCallable {
    public static void main(String[] args) throws Exception {
        java.util.concurrent.Callable<Integer> calculate = () -> 6 * 7;
        try (var executor = java.util.concurrent.Executors.newSingleThreadExecutor()) {
            var future = executor.submit(calculate);
            System.out.println(future.get());
        }
    }
}
