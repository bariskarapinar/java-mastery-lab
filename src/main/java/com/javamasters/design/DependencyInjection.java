package com.javamasters.design;

/**
 * Lesson 158: Dependency Injection by Constructor.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/dependency-injection
 */
public class DependencyInjection {
    public static void main(String[] args) {
        interface Clock { String now(); }
        class FixedClock implements Clock { public String now() { return "2026-12-21"; } }
        class GreetingService {
            private final Clock clock;
            GreetingService(Clock clock) { this.clock = java.util.Objects.requireNonNull(clock); }
            String greeting() { return "Hello at " + clock.now(); }
        }
        System.out.println(new GreetingService(new FixedClock()).greeting());
    }
}
