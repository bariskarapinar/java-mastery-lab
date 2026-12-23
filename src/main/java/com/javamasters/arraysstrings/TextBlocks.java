package com.javamasters.arraysstrings;

/**
 * Lesson 047: Text Blocks.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/text-blocks
 */
public class TextBlocks {
    public static void main(String[] args) {
        String json = """
                {
                  "language": "Java",
                  "version": 21
                }
                """;
        System.out.println(json.strip());
    }
}
