## 2026-05-14 - Insecure Password Storage and Information Leakage
**Vulnerability:** Passwords were stored in plain text in the database and leaked via API responses as the entity objects were returned directly.
**Learning:** JPA entities with sensitive fields should use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent serialization in responses. Controller logic must ensure passwords are hashed before persistence.
**Prevention:** Always use a secure password encoder (like BCrypt) and never return sensitive fields in API responses. Use DTOs or Jackson annotations to control visibility.
