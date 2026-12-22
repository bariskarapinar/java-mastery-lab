package com.javamasters.arraysstrings;

/**
 * Lesson 052: Enums as a Closed Set of Values.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh arraysstrings/enums
 */
public class Enums {
    public static void main(String[] args) {
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status + " -> " + status.label());
        }
    }

enum OrderStatus {
    NEW("New"), PAID("Paid"), SHIPPED("Shipped"), CANCELLED("Cancelled");
    private final String label;
    OrderStatus(String label) { this.label = label; }
    String label() { return label; }
}
}
