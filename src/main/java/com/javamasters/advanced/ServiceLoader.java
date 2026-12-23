package com.javamasters.advanced;

/**
 * Lesson 148: ServiceLoader and Pluggable Implementations.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/service-loader
 */
public class ServiceLoader {
    public static void main(String[] args) {
        interface Formatter { String format(String value); }
        class UpperFormatter implements Formatter { public String format(String value) { return value.toUpperCase(); } }
        Formatter formatter = new UpperFormatter();
        System.out.println(formatter.format("service"));
    }
}
