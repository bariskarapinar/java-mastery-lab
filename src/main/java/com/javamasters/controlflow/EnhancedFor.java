package com.javamasters.controlflow;

/**
 * Lesson 027: Enhanced for Loop.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh controlflow/enhanced-for
 */
public class EnhancedFor {
    public static void main(String[] args) {
        String[] frameworks = {"Spring", "Jakarta EE", "Micronaut"};
        for (String framework : frameworks) {
            System.out.println(framework.toUpperCase());
        }
    }
}
