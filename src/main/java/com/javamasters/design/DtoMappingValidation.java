package com.javamasters.design;

/**
 * Lesson 160: DTOs, Mapping, and Boundary Validation.
 *
 * This is a standalone Java 21 teaching example. Run it with:
 *   ./scripts/run-example.sh design/dto-mapping-validation
 */
public class DtoMappingValidation {
    public static void main(String[] args) {
        record CreateUserRequest(String email, String displayName) {
            CreateUserRequest {
                if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
                if (displayName == null || displayName.isBlank()) throw new IllegalArgumentException("Name required");
            }
        }
        var request = new CreateUserRequest("ada@example.com", "Ada");
        System.out.println(request.displayName());
    }
}
