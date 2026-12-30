package com.javamasters.methods;

/**
 * Lesson 037: static Fields and Methods.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/static-members
 */
public class StaticMembers {
    public static void main(String[] args) {
        new Counter();
        new Counter();
        System.out.println(Counter.getCreatedCount());
    }

static class Counter {
    private static int createdCount;
    Counter() { createdCount++; }
    static int getCreatedCount() { return createdCount; }
}
}
