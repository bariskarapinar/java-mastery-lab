package com.javamasters.collections;

/**
 * Lesson 090: PriorityQueue.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/priority-queue
 */
public class PriorityQueue {
    public static void main(String[] args) {
        var queue = new java.util.PriorityQueue<Integer>();
        queue.addAll(java.util.List.of(8, 2, 5));
        while (!queue.isEmpty()) System.out.print(queue.poll() + " ");
    }
}
