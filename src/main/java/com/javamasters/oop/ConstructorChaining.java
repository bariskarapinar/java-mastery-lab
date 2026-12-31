package com.javamasters.oop;

/**
 * Lesson 055: Constructor Chaining with this().
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/constructor-chaining
 */
public class ConstructorChaining {
    public static void main(String[] args) {
        User basic = new User("ada@example.com");
        User detailed = new User("grace@example.com", "Grace Hopper");
        System.out.println(basic.displayName());
        System.out.println(detailed.displayName());
    }

static class User {
    private final String displayName;
    User(String email) { this(email, email); }
    User(String email, String displayName) { this.displayName = displayName; }
    String displayName() { return displayName; }
}
}
