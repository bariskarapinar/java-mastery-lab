package com.javamasters.methods;

/**
 * Lesson 033: Java Is Always Pass-by-Value.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/pass-by-value
 */
public class PassByValue {
    public static void main(String[] args) {
        StringBuilder message = new StringBuilder("Hello");
        appendSuffix(message);
        replaceLocalReference(message);
        System.out.println(message);
    }

static void appendSuffix(StringBuilder value) { value.append(", Java"); }
static void replaceLocalReference(StringBuilder value) { value = new StringBuilder("Other"); }
}
