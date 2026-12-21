package com.javamasters.io;

/**
 * Lesson 111: Buffered I/O and Large Files.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/buffered-io
 */
public class BufferedIo {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path file = java.nio.file.Files.createTempFile("lines-", ".txt");
        try {
            java.nio.file.Files.write(file, java.util.List.of("alpha", "beta", "gamma"));
            try (var reader = java.nio.file.Files.newBufferedReader(file, java.nio.charset.StandardCharsets.UTF_8)) {
                String line;
                while ((line = reader.readLine()) != null) System.out.println(line.toUpperCase());
            }
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
