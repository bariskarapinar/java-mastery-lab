package com.javamasters.concurrency;

/**
 * Lesson 123: ReentrantLock and Conditions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/reentrant-lock
 */
public class ReentrantLock {
    public static void main(String[] args) {
        var lock = new java.util.concurrent.locks.ReentrantLock();
        int[] value = {0};
        lock.lock();
        try { value[0]++; }
        finally { lock.unlock(); }
        System.out.println(value[0]);
    }
}
