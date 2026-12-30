package com.javamasters.methods;

/**
 * Lesson 032: Method Overloading.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/overloading
 */
public class Overloading {
    public static void main(String[] args) {
        System.out.println(formatLabel("Java"));
        System.out.println(formatLabel("Java", 21));
    }

static String formatLabel(String name) { return name; }
static String formatLabel(String name, int version) { return name + " (" + version + ")"; }
}
