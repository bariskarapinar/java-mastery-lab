package com.javamasters.functional;

/**
 * Lesson 101: Consumer and Supplier.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/consumer-supplier
 */
public class ConsumerSupplier {
    public static void main(String[] args) {
        java.util.function.Supplier<String> requestId = () -> "REQ-" + 2048;
        java.util.function.Consumer<String> audit = value -> System.out.println("AUDIT " + value);
        audit.accept(requestId.get());
    }
}
