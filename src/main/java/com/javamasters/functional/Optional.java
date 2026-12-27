package com.javamasters.functional;

/**
 * Lesson 106: Optional and Explicit Absence.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh functional/optional
 */
public class Optional {
    public static void main(String[] args) {
        java.util.Optional<String> nickname = findNickname("ada");
        String display = nickname.map(String::toUpperCase).orElse("NO NICKNAME");
        System.out.println(display);
    }

static java.util.Optional<String> findNickname(String user) {
    return user.equalsIgnoreCase("ada") ? java.util.Optional.of("Ada") : java.util.Optional.empty();
}
}
