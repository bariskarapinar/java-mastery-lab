package com.javamasters.concurrency;

/**
 * Lesson 124: volatile and Visibility.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/volatile-visibility
 */
public class VolatileVisibility {
    public static void main(String[] args) {
        class Switch {
            private volatile boolean running = true;
            void stop() { running = false; }
            boolean isRunning() { return running; }
        }
        var switcher = new Switch();
        switcher.stop();
        System.out.println(switcher.isRunning());
    }
}
