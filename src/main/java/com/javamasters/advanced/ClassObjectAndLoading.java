package com.javamasters.advanced;

/**
 * Lesson 140: Class Objects and Class Loading.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/class-object-and-loading
 */
public class ClassObjectAndLoading {
    public static void main(String[] args) {
        System.out.println(String.class.getName());
        System.out.println(Integer.class.getSuperclass().getName());
        System.out.println(java.util.List.class.isInterface());
    }
}
