package com.javamasters.design;

/**
 * Lesson 153: Factory Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/factory-pattern
 */
public class FactoryPattern {
    public static void main(String[] args) {
        Exporter selected = exporter("json");
        System.out.println(selected.export("order-1"));
    }

interface Exporter { String export(String value); }
static class CsvExporter implements Exporter { public String export(String value) { return "CSV:" + value; } }
static class JsonExporter implements Exporter { public String export(String value) { return "JSON:" + value; } }
static Exporter exporter(String type) {
    return switch (type.toLowerCase()) { case "csv" -> new CsvExporter(); case "json" -> new JsonExporter(); default -> throw new IllegalArgumentException("Unsupported: " + type); };
}
}
