package com.javamasters.advanced;

/**
 * Lesson 149: Java Platform Module System.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/java-modules
 */
public class JavaModules {
    public static void main(String[] args) {
        // Conceptual module-info.java:
        // module com.example.catalog {
        //     requires java.logging;
        //     exports com.example.catalog.api;
        // }
        System.out.println(ModuleLayer.boot().modules().stream().anyMatch(m -> m.getName().equals("java.base")));
    }
}
