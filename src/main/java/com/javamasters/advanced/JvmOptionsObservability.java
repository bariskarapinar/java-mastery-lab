package com.javamasters.advanced;

/**
 * Lesson 150: JVM Options and Runtime Observability.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/jvm-options-observability
 */
public class JvmOptionsObservability {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        System.out.println("JVM=" + System.getProperty("java.vm.name"));
        System.out.println("Java=" + System.getProperty("java.version"));
        System.out.println("Processors=" + runtime.availableProcessors());
    }
}
