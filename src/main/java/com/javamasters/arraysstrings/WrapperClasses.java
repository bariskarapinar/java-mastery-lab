package com.javamasters.arraysstrings;

/**
 * Lesson 050: Wrapper Classes and Autoboxing.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/wrapper-classes
 */
public class WrapperClasses {
    public static void main(String[] args) {
        Integer boxed = 42;
        int primitive = boxed;
        Integer missing = null;
        System.out.println(primitive);
        try { int unsafe = missing; }
        catch (NullPointerException error) { System.out.println("Cannot unbox null"); }
    }
}
