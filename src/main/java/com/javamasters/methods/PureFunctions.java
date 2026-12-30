package com.javamasters.methods;

/**
 * Lesson 039: Pure Functions and Side Effects.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/pure-functions
 */
public class PureFunctions {
    public static void main(String[] args) {
        int finalPrice = discountedPrice(12_500, 20);
        System.out.println(finalPrice);
    }

static int discountedPrice(int priceCents, int percent) {
    if (priceCents < 0 || percent < 0 || percent > 100) throw new IllegalArgumentException("Invalid input");
    return priceCents * (100 - percent) / 100;
}
}
