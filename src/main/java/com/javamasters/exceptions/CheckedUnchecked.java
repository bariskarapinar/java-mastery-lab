package com.javamasters.exceptions;

/**
 * Lesson 079: Checked and Unchecked Exceptions.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh exceptions/checked-unchecked
 */
public class CheckedUnchecked {
    public static void main(String[] args) {
        System.out.println("Checked: IOException extends Exception");
        System.out.println("Unchecked: IllegalArgumentException extends RuntimeException");
        System.out.println("RuntimeException is unchecked");
    }
}
