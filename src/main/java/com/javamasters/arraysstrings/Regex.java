package com.javamasters.arraysstrings;

/**
 * Lesson 049: Regular Expressions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/regex
 */
public class Regex {
    public static void main(String[] args) {
        var pattern = java.util.regex.Pattern.compile("[A-Z]{2}-\\d{4}");
        var matcher = pattern.matcher("Order AB-2048 is ready");
        while (matcher.find()) System.out.println(matcher.group());
    }
}
