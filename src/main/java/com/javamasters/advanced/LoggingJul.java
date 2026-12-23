package com.javamasters.advanced;

/**
 * Lesson 144: Logging with java.util.logging.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/logging-jul
 */
public class LoggingJul {
    public static void main(String[] args) {
        var logger = java.util.logging.Logger.getLogger("com.example.checkout");
        logger.info(() -> "Checkout accepted: orderId=ORD-42");
        System.out.println("Logging call completed");
    }
}
