## 2026-06-08 - Password Security Hardening
**Vulnerability:** Plaintext password storage and leakage in JSON responses.
**Learning:** JPA entities with short column lengths (e.g., 30) for passwords will fail when switching to BCrypt (which requires 60). Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` is an effective way to prevent field leakage without complex DTO mapping.
**Prevention:** Always use secure hashing (BCrypt/Argon2) for passwords and explicitly mark sensitive fields as write-only in entities or use DTOs to avoid accidental exposure.
