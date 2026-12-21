package com.javamasters.concurrency;

/**
 * Lesson 125: Atomic Variables and Compare-and-Set.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/atomic-variables
 */
public class AtomicVariables {
    public static void main(String[] args) {
        var counter = new java.util.concurrent.atomic.AtomicInteger(10);
        int before = counter.getAndAdd(5);
        boolean changed = counter.compareAndSet(15, 20);
        System.out.println(before);
        System.out.println(changed + ":" + counter.get());
    }
}
