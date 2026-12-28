package com.javamasters.io;

/**
 * Lesson 110: Reading and Writing Text Files.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/text-file-write-read
 */
public class TextFileWriteRead {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path file = java.nio.file.Files.createTempFile("java-lab-", ".txt");
        try {
            java.nio.file.Files.writeString(file, "Merhaba, Java!\n", java.nio.charset.StandardCharsets.UTF_8);
            String content = java.nio.file.Files.readString(file, java.nio.charset.StandardCharsets.UTF_8);
            System.out.print(content);
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
