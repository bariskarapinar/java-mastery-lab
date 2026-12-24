package com.javamasters.design;

/**
 * Lesson 155: Observer Pattern and Events.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/observer-pattern
 */
public class ObserverPattern {
    public static void main(String[] args) {
        interface Listener { void onEvent(String event); }
        class Publisher {
            private final java.util.List<Listener> listeners = new java.util.ArrayList<>();
            void subscribe(Listener listener) { listeners.add(listener); }
            void publish(String event) { listeners.forEach(listener -> listener.onEvent(event)); }
        }
        var publisher = new Publisher();
        publisher.subscribe(event -> System.out.println("audit=" + event));
        publisher.publish("ORDER_CREATED");
    }
}
