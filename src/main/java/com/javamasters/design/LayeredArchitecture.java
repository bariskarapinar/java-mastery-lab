package com.javamasters.design;

/**
 * Lesson 159: Layered Architecture and Dependency Direction.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/layered-architecture
 */
public class LayeredArchitecture {
    public static void main(String[] args) {
        // Illustrative dependency direction:
        // Web Controller -> Application Service -> Domain Model
        //                                      -> Repository Port <- Database Adapter
        record Transfer(String from, String to, int cents) {
            Transfer { if (cents <= 0) throw new IllegalArgumentException("cents must be positive"); }
        }
        System.out.println(new Transfer("A", "B", 500));
    }
}
