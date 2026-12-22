package com.javamasters.concurrency;

/**
 * Lesson 121: CompletableFuture Pipelines.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh concurrency/completable-future
 */
public class CompletableFuture {
    public static void main(String[] args) {
        var user = java.util.concurrent.CompletableFuture.supplyAsync(() -> "Ada");
        var greeting = user.thenApply(name -> "Hello, " + name).thenApply(String::toUpperCase);
        System.out.println(greeting.join());
    }
}
