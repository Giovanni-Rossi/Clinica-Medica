## 2026-05-26 - Password Security Hardening
**Vulnerability:** Passwords were stored in plaintext and exposed in API JSON responses.
**Learning:** Default Spring Boot entity serialization includes all fields. Hashing must be done before persistence, and sensitive fields should be marked as write-only to prevent leakage.
**Prevention:** Use BCryptPasswordEncoder for all password storage and @JsonProperty(access = Access.WRITE_ONLY) on password fields in domain entities.
