package com.javamasters.concurrency;

/**
 * Lesson 127: BlockingQueue and Producer–Consumer.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/blocking-queue
 */
public class BlockingQueue {
    public static void main(String[] args) throws Exception {
        var queue = new java.util.concurrent.ArrayBlockingQueue<String>(2);
        queue.put("job-1");
        queue.put("job-2");
        System.out.println(queue.take());
        System.out.println(queue.take());
    }
}
