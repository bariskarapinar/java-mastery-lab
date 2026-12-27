package com.javamasters.exceptions;

/**
 * Lesson 078: try-with-resources.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/try-with-resources
 */
public class TryWithResources {
    public static void main(String[] args) throws Exception {
        var file = java.nio.file.Files.createTempFile("lesson-", ".txt");
        try (var writer = java.nio.file.Files.newBufferedWriter(file)) { writer.write("Resource safely closed"); }
        try (var reader = java.nio.file.Files.newBufferedReader(file)) { System.out.println(reader.readLine()); }
        java.nio.file.Files.deleteIfExists(file);
    }
}
