package com.javamasters.advanced;

/**
 * Lesson 143: Weak, Soft, and Phantom References.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/weak-references
 */
public class WeakReferences {
    public static void main(String[] args) {
        var object = new Object();
        var weak = new java.lang.ref.WeakReference<>(object);
        System.out.println(weak.get() == object);
        object = null;
        System.out.println("A weak reference may be cleared after GC; do not assert its timing.");
    }
}
