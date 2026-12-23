package com.javamasters.concurrency;

/**
 * Lesson 117: Threads and Thread Lifecycle.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/thread-basics
 */
public class ThreadBasics {
    public static void main(String[] args) throws Exception {
        Thread worker = new Thread(() -> System.out.println("Task on " + Thread.currentThread().getName()), "lesson-worker");
        worker.start();
        worker.join();
        System.out.println(worker.getState());
    }
}
