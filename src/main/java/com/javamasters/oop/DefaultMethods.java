package com.javamasters.oop;

/**
 * Lesson 064: Interface Default Methods.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh oop/default-methods
 */
public class DefaultMethods {
    public static void main(String[] args) {
        Service service = new AuditService();
        service.execute("CREATE_ORDER");
    }

interface Auditable { default void audit(String action) { System.out.println("Audit event: " + action); } }
interface Service extends Auditable { void execute(String action); }
static class AuditService implements Service {
    public void execute(String action) { System.out.println("Executing " + action); audit(action); }
}
}
