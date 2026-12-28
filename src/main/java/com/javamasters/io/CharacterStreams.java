package com.javamasters.io;

/**
 * Lesson 113: Character Streams and Encodings.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/character-streams
 */
public class CharacterStreams {
    public static void main(String[] args) {
        String text = "İstanbul — Java ☕";
        byte[] encoded = text.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        String decoded = new String(encoded, java.nio.charset.StandardCharsets.UTF_8);
        System.out.println(decoded.equals(text));
        System.out.println("characters=" + text.length() + ", bytes=" + encoded.length);
    }
}
