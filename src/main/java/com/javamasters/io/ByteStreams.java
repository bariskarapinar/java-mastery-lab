package com.javamasters.io;

/**
 * Lesson 112: Byte Streams and Binary Data.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/byte-streams
 */
public class ByteStreams {
    public static void main(String[] args) throws Exception {
        byte[] data = {0, 1, 2, 127, (byte) 255};
        var source = new java.io.ByteArrayInputStream(data);
        var target = new java.io.ByteArrayOutputStream();
        source.transferTo(target);
        System.out.println(java.util.Arrays.equals(data, target.toByteArray()));
        System.out.println(target.size());
    }
}
