package com.javamasters.advanced;

/**
 * Lesson 138: Defining Custom Annotations.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh advanced/custom-annotations
 */
public class CustomAnnotations {
    public static void main(String[] args) throws Exception {
        var method = AccountService.class.getMethod("transfer");
        System.out.println(method.getAnnotation(Audited.class).value());
    }

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(java.lang.annotation.ElementType.METHOD)
@interface Audited { String value(); }
static class AccountService {
    @Audited("money-transfer")
    public void transfer() { }
}
}
