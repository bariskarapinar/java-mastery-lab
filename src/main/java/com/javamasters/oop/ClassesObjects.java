package com.javamasters.oop;

/**
 * Lesson 053: Classes and Objects.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/classes-objects
 */
public class ClassesObjects {
    public static void main(String[] args) {
        Book book = new Book("Effective Java", "Joshua Bloch");
        System.out.println(book.title());
        System.out.println(book.author());
    }

static class Book {
    private final String title, author;
    Book(String title, String author) { this.title = title; this.author = author; }
    String title() { return title; }
    String author() { return author; }
}
}
