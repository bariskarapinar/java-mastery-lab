package com.javamasters.advanced;

/**
 * Lesson 131: BigDecimal and Monetary Precision.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/bigdecimal-money
 */
public class BigdecimalMoney {
    public static void main(String[] args) {
        java.math.BigDecimal unit = new java.math.BigDecimal("19.99");
        java.math.BigDecimal quantity = new java.math.BigDecimal("3");
        java.math.BigDecimal total = unit.multiply(quantity).setScale(2, java.math.RoundingMode.HALF_EVEN);
        System.out.println(total.toPlainString());
    }
}
