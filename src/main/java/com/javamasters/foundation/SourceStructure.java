package com.javamasters.foundation;

/**
 * Lesson 002: Source Files, Packages, and Classes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/source-structure
 */
public class SourceStructure {
    public static void main(String[] args) {
        System.out.println("Class: " + SourceStructure.class.getSimpleName());
        System.out.println("Package: " + SourceStructure.class.getPackageName());
    }
}
