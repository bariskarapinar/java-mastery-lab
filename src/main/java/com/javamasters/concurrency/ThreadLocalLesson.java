package com.javamasters.concurrency;

/**
 * Lesson 128: ThreadLocal and Scoped State.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/thread-local
 */
public class ThreadLocalLesson {
    public static void main(String[] args) {
        ThreadLocal<String> traceId = new ThreadLocal<>();
        try {
            traceId.set("trace-abc");
            System.out.println(traceId.get());
        } finally {
            traceId.remove();
        }
    }
}
