package com.javamasters.io;

/**
 * Lesson 109: Path and Files API.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/path-files
 */
public class PathFiles {
    public static void main(String[] args) {
        java.nio.file.Path root = java.nio.file.Path.of("build", "reports").toAbsolutePath().normalize();
        java.nio.file.Path report = root.resolve("summary.txt");
        System.out.println(root.getFileName());
        System.out.println(report.getFileName());
        System.out.println(report.startsWith(root));
    }
}
