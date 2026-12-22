package com.javamasters.collections;

/**
 * Lesson 083: HashSet and Uniqueness.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/hashset
 */
public class Hashset {
    public static void main(String[] args) {
        java.util.Set<String> skills = new java.util.HashSet<>();
        skills.add("Java"); skills.add("SQL"); skills.add("Java");
        System.out.println(skills.size());
        System.out.println(skills.contains("SQL"));
    }
}
