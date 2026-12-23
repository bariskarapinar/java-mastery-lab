package com.javamasters.advanced;

/**
 * Lesson 146: ProcessBuilder and External Processes.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/process-api
 */
public class ProcessApi {
    public static void main(String[] args) throws Exception {
        var process = new ProcessBuilder("java", "-version").redirectErrorStream(true).start();
        try (var reader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream()))) {
            System.out.println(reader.readLine());
        }
        int exit = process.waitFor();
        System.out.println("exit=" + exit);
    }
}
