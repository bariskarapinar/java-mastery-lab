package com.javamasters.exceptions;

/**
 * Lesson 076: throws and Exception Propagation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/throws-propagation
 */
public class ThrowsPropagation {
    public static void main(String[] args) {
        try {
            System.out.println(readFirstLine(java.nio.file.Path.of("/path/missing")));
        } catch (java.io.IOException error) {
            System.out.println("I/O failed: " + error.getClass().getSimpleName());
        }
    }

static String readFirstLine(java.nio.file.Path path) throws java.io.IOException {
    try (var reader = java.nio.file.Files.newBufferedReader(path)) { return reader.readLine(); }
}
}
