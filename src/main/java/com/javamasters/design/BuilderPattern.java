package com.javamasters.design;

/**
 * Lesson 154: Builder Pattern.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/builder-pattern
 */
public class BuilderPattern {
    public static void main(String[] args) {
        record ReportRequest(String title, int pageSize, boolean includeArchived) {
            static class Builder {
                private String title = "Untitled";
                private int pageSize = 20;
                private boolean includeArchived;
                Builder title(String value) { title = value; return this; }
                Builder pageSize(int value) { pageSize = value; return this; }
                Builder includeArchived(boolean value) { includeArchived = value; return this; }
                ReportRequest build() {
                    if (pageSize < 1 || pageSize > 500) throw new IllegalArgumentException("pageSize out of range");
                    return new ReportRequest(title, pageSize, includeArchived);
                }
            }
        }
        var request = new ReportRequest.Builder().title("Sales").pageSize(50).build();
        System.out.println(request);
    }
}
