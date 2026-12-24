package com.javamasters.design;

/**
 * Lesson 151: SOLID Principles in Java.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/solid-principles
 */
public class SolidPrinciples {
    public static void main(String[] args) {
        interface DiscountPolicy { java.math.BigDecimal discountFor(java.math.BigDecimal amount); }
        class NoDiscount implements DiscountPolicy {
            public java.math.BigDecimal discountFor(java.math.BigDecimal amount) { return java.math.BigDecimal.ZERO; }
        }
        class Checkout {
            private final DiscountPolicy policy;
            Checkout(DiscountPolicy policy) { this.policy = policy; }
            java.math.BigDecimal total(java.math.BigDecimal amount) { return amount.subtract(policy.discountFor(amount)); }
        }
        System.out.println(new Checkout(new NoDiscount()).total(new java.math.BigDecimal("50.00")));
    }
}
