package com.javamasters.foundation;

/**
 * Lesson 007: Local Variable Type Inference with var.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh foundation/var-type-inference
 */
public class VarTypeInference {
    public static void main(String[] args) {
        var language = "Java";
        var versions = java.util.List.of(17, 21, 25);
        System.out.println(language.toUpperCase());
        System.out.println(versions.get(1));
    }
}
