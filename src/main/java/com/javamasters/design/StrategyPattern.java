package com.javamasters.design;

/**
 * Lesson 152: Strategy Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/strategy-pattern
 */
public class StrategyPattern {
    public static void main(String[] args) {
        interface ShippingCost { int calculate(int distanceKm); }
        class StandardShipping implements ShippingCost { public int calculate(int km) { return km * 2; } }
        class ExpressShipping implements ShippingCost { public int calculate(int km) { return km * 4 + 10; } }
        ShippingCost strategy = new ExpressShipping();
        System.out.println(strategy.calculate(5));
    }
}
