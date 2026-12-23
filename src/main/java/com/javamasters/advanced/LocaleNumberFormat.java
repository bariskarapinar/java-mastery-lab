package com.javamasters.advanced;

/**
 * Lesson 136: Locale-Aware Numbers and Currency.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/locale-number-format
 */
public class LocaleNumberFormat {
    public static void main(String[] args) {
        var formatter = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.US);
        System.out.println(formatter.format(1234.5));
    }
}
