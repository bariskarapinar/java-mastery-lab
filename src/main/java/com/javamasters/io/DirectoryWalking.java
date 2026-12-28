package com.javamasters.io;

/**
 * Lesson 114: Directory Traversal and File Search.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/directory-walking
 */
public class DirectoryWalking {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path dir = java.nio.file.Files.createTempDirectory("walk-demo-");
        try {
            java.nio.file.Files.createDirectories(dir.resolve("src/main"));
            java.nio.file.Files.writeString(dir.resolve("README.md"), "guide");
            java.nio.file.Files.writeString(dir.resolve("src/main/App.java"), "class App {} ");
            try (var paths = java.nio.file.Files.walk(dir)) {
                paths.filter(java.nio.file.Files::isRegularFile)
                     .map(dir::relativize).map(Object::toString).sorted()
                     .forEach(System.out::println);
            }
        } finally {
            try (var paths = java.nio.file.Files.walk(dir)) {
                paths.sorted(java.util.Comparator.reverseOrder()).forEach(path -> {
                    try { java.nio.file.Files.deleteIfExists(path); } catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
                });
            }
        }
    }
}
