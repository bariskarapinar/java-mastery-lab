package com.javamasters.foundation;

/**
 * Lesson 004: Variables and Assignment.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/variables-assignment
 */
public class VariablesAssignment {
    public static void main(String[] args) {
        int itemCount = 4;
        itemCount = itemCount + 3;
        String category = "Books";
        System.out.println(category + ": " + itemCount);
    }
}
