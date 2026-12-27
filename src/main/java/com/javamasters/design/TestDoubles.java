package com.javamasters.design;

/**
 * Lesson 163: Stubs, Fakes, Mocks, and Test Doubles.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/test-doubles
 */
public class TestDoubles {
    public static void main(String[] args) {
        interface Inventory { boolean available(String sku); }
        class InMemoryInventory implements Inventory {
            private final java.util.Set<String> stock = java.util.Set.of("BOOK-1");
            public boolean available(String sku) { return stock.contains(sku); }
        }
        Inventory inventory = new InMemoryInventory();
        System.out.println(inventory.available("BOOK-1"));
        System.out.println(inventory.available("BOOK-2"));
    }
}
