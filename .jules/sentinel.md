## 2026-05-28 - Password Security Hardening
**Vulnerability:** Passwords were stored in plaintext and exposed in API responses.
**Learning:** Default Spring Boot/Jackson serialization includes all fields, and lack of hashing in controllers led to plaintext storage.
**Prevention:** Use BCryptPasswordEncoder for hashing and @JsonProperty(access = Access.WRITE_ONLY) to prevent leakage.
