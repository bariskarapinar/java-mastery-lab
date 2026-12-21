package com.javamasters.exceptions;

/**
 * Lesson 077: Custom Exceptions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/custom-exceptions
 */
public class CustomExceptions {
    public static void main(String[] args) {
        try { reserveSeats(0); }
        catch (InvalidReservationException error) { System.out.println(error.getMessage()); }
    }

static class InvalidReservationException extends RuntimeException {
    InvalidReservationException(String message) { super(message); }
}
static void reserveSeats(int count) {
    if (count <= 0) throw new InvalidReservationException("Seat count must be positive");
}
}
