package com.javamasters.design;

/**
 * Lesson 162: Parameterized and Edge-Case Testing.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/parameterized-testing
 */
public class ParameterizedTesting {
    public static void main(String[] args) {
        var cases = java.util.Map.of(0, "zero", 1, "one", 2, "many", 10, "many");
        for (var entry : cases.entrySet()) {
            String actual = entry.getKey() == 0 ? "zero" : entry.getKey() == 1 ? "one" : "many";
            if (!actual.equals(entry.getValue())) throw new AssertionError(entry);
        }
        System.out.println("4 cases passed");
    }
}
