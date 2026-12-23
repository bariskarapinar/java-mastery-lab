package com.javamasters.collections;

/**
 * Lesson 082: LinkedList.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/linkedlist
 */
public class Linkedlist {
    public static void main(String[] args) {
        java.util.LinkedList<String> history = new java.util.LinkedList<>();
        history.addFirst("Home"); history.addLast("Products"); history.addLast("Details");
        System.out.println(history.getFirst()); System.out.println(history.getLast());
    }
}
