package com.javamasters.design;

/**
 * Lesson 156: Decorator Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/decorator-pattern
 */
public class DecoratorPattern {
    public static void main(String[] args) {
        interface Message { String text(); }
        class PlainMessage implements Message { public String text() { return "hello"; } }
        class BracketMessage implements Message {
            private final Message inner;
            BracketMessage(Message inner) { this.inner = inner; }
            public String text() { return "[" + inner.text() + "]"; }
        }
        Message message = new BracketMessage(new PlainMessage());
        System.out.println(message.text());
    }
}
