package com.javamasters.collections;

/**
 * Lesson 081: ArrayList.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/arraylist
 */
public class Arraylist {
    public static void main(String[] args) {
        java.util.List<String> languages = new java.util.ArrayList<>();
        languages.add("Java"); languages.add("Kotlin"); languages.add(1, "Scala");
        languages.remove("Scala");
        System.out.println(languages.get(0)); System.out.println(languages);
    }
}
