package com.javamasters.collections;

/**
 * Lesson 092: Comparable and Natural Ordering.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh collections/comparable
 */
public class ComparableLesson {
    public static void main(String[] args) {
        var versions = new java.util.ArrayList<>(java.util.List.of(new Version(2, 0), new Version(1, 9), new Version(1, 10)));
        java.util.Collections.sort(versions);
        System.out.println(versions);
    }

static class Version implements Comparable<Version> {
    private final int major, minor;
    Version(int major, int minor) { this.major = major; this.minor = minor; }
    public int compareTo(Version other) {
        int result = Integer.compare(major, other.major);
        return result != 0 ? result : Integer.compare(minor, other.minor);
    }
    public String toString() { return major + "." + minor; }
}
}
