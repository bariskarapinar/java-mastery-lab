package com.javamasters.oop;

/**
 * Lesson 054: Constructors.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/constructors
 */
public class Constructors {
    public static void main(String[] args) {
        Product product = new Product("KB-100", 129.90);
        System.out.println(product.code());
        System.out.println(product.price());
    }

static class Product {
    private final String code;
    private final double price;
    Product(String code, double price) {
        if (code == null || code.isBlank() || price < 0) throw new IllegalArgumentException("Invalid product");
        this.code = code; this.price = price;
    }
    String code() { return code; }
    double price() { return price; }
}
}
