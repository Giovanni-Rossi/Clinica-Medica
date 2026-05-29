## 2026-05-29 - Password Security Hardening
**Vulnerability:** Passwords for clients and doctors were stored in plaintext and leaked in API responses.
**Learning:** Storing passwords in plaintext is a critical security risk. Furthermore, Spring Boot's default Jackson serialization includes all entity fields in JSON responses unless explicitly marked as write-only.
**Prevention:** Always hash passwords using a strong encoder like `BCryptPasswordEncoder` before persistence. Use the `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` annotation on sensitive fields in domain entities to prevent accidental exposure in API responses. Ensure the database schema accommodates the hash length (e.g., 60 characters for BCrypt).
