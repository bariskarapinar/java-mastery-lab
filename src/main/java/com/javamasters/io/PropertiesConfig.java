package com.javamasters.io;

/**
 * Lesson 115: Properties-Based Configuration.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh io/properties-config
 */
public class PropertiesConfig {
    public static void main(String[] args) {
        java.util.Properties properties = new java.util.Properties();
        properties.setProperty("app.name", "Java Mastery Lab");
        properties.setProperty("server.port", "8080");
        String name = properties.getProperty("app.name");
        int port = Integer.parseInt(properties.getProperty("server.port", "8080"));
        System.out.println(name + " on " + port);
    }
}
