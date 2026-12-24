package com.javamasters.design;

/**
 * Lesson 166: Git Workflow and Code Review.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/git-workflow-code-review
 */
public class GitWorkflowCodeReview {
    public static void main(String[] args) {
        var checklist = java.util.List.of("problem is clear", "tests cover behavior", "errors are handled", "secrets are absent", "docs are updated");
        checklist.forEach(item -> System.out.println("[ ] " + item));
    }
}
