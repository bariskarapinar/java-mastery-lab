package com.javamasters.methods;

/**
 * Lesson 031: Method Declaration and Return Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh methods/method-declaration
 */
public class MethodDeclaration {
    public static void main(String[] args) {
        int subtotal = calculateSubtotal(3, 19.99);
        System.out.printf("Subtotal: %.2f%n", subtotal / 100.0);
    }

static int calculateSubtotal(int quantity, double unitPrice) {
    return (int) Math.round(quantity * unitPrice * 100);
}
}
