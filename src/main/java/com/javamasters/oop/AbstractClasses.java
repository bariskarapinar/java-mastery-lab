package com.javamasters.oop;

/**
 * Lesson 062: Abstract Classes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/abstract-classes
 */
public class AbstractClasses {
    public static void main(String[] args) {
        Report report = new SalesReport(120, 15);
        report.print();
    }

static abstract class Report {
    abstract int total();
    abstract int tax();
    void print() { System.out.println("Report total: " + total()); System.out.println("Report tax: " + tax()); }
}
static class SalesReport extends Report {
    private final int total, tax;
    SalesReport(int total, int tax) { this.total = total; this.tax = tax; }
    int total() { return total; }
    int tax() { return tax; }
}
}
