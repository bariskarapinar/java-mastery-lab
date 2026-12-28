package com.javamasters.methods;

/**
 * Lesson 038: Generic Methods.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/generic-method
 */
public class GenericMethod {
    public static void main(String[] args) {
        String name = first(new String[]{"Ada", "Grace"});
        Integer number = first(new Integer[]{7, 21});
        System.out.println(name);
        System.out.println(number);
    }

static <T> T first(T[] values) {
    if (values.length == 0) throw new IllegalArgumentException("Empty array");
    return values[0];
}
}
