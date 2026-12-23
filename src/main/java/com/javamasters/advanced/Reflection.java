package com.javamasters.advanced;

/**
 * Lesson 139: Reflection and Runtime Introspection.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/reflection
 */
public class Reflection {
    public static void main(String[] args) {
        Class<?> type = java.util.ArrayList.class;
        System.out.println(type.getSimpleName());
        System.out.println(type.isAssignableFrom(java.util.ArrayList.class));
        System.out.println(java.util.Arrays.stream(type.getDeclaredMethods()).anyMatch(m -> m.getName().equals("add")));
    }
}
