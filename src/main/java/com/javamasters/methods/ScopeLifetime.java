package com.javamasters.methods;

/**
 * Lesson 036: Scope and Variable Lifetime.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/scope-lifetime
 */
public class ScopeLifetime {
    public static void main(String[] args) {
        int total = 10;
        if (total > 0) {
            int bonus = 5;
            total += bonus;
            System.out.println("Inside: " + total);
        }
        System.out.println("Outside: " + total);
    }
}
