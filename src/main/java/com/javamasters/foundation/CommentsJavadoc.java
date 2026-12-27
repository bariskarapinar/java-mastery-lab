package com.javamasters.foundation;

/**
 * Lesson 003: Comments and Javadoc.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/comments-javadoc
 */
public class CommentsJavadoc {
    public static void main(String[] args) {
        // A line comment explains a nearby decision.
        int retryLimit = 3;
        /* A block comment can span multiple lines. */
        System.out.println("Retry limit: " + retryLimit);
    }
}
