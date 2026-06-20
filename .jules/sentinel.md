## 2026-06-20 - Password Security and Mass Assignment Hardening
**Vulnerability:** Plaintext password storage, password leakage in JSON responses, and mass assignment vulnerability allowing arbitrary role assignment.
**Learning:** Spring Boot's default serialization and manual JSON parsing without filtering can lead to significant security gaps if sensitive fields aren't explicitly protected.
**Prevention:** Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive data leakage. Implement `BCryptPasswordEncoder` for secure hashing. Explicitly filter privileged fields in manual parsing logic to prevent mass assignment.
