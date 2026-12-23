package com.javamasters.advanced;

/**
 * Lesson 142: Garbage Collection and Object Reachability.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/garbage-collection
 */
public class GarbageCollection {
    public static void main(String[] args) {
        var values = new java.util.ArrayList<byte[]>();
        values.add(new byte[1024]);
        System.out.println(values.size());
        values.clear();
        System.out.println(values.size());
    }
}
