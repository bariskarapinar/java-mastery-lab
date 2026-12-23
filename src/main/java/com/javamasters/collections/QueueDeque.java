package com.javamasters.collections;

/**
 * Lesson 089: Queue and Deque.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/queue-deque
 */
public class QueueDeque {
    public static void main(String[] args) {
        java.util.Deque<String> jobs = new java.util.ArrayDeque<>();
        jobs.offerLast("email"); jobs.offerLast("invoice");
        System.out.println(jobs.pollFirst());
        jobs.push("urgent"); System.out.println(jobs.pop());
        System.out.println(jobs);
    }
}
