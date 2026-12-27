package com.javamasters.functional;

/**
 * Lesson 099: Predicate: Boolean Conditions as Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/predicate
 */
public class Predicate {
    public static void main(String[] args) {
        var adult = (java.util.function.Predicate<Integer>) age -> age >= 18;
        var valid = adult.and(age -> age <= 120);
        System.out.println(valid.test(29));
        System.out.println(valid.test(150));
    }
}
