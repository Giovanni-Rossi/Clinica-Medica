## 2026-06-03 - Password Security Hardening
**Vulnerability:** Passwords were stored in plaintext in the database and were exposed in JSON API responses.
**Learning:** Default Spring Boot/Jackson serialization includes all fields, and initial development often overlooks password hashing.plaintext storage is a CRITICAL risk.
**Prevention:** Use `BCryptPasswordEncoder` to hash passwords before saving. Use `@JsonProperty(access = Access.WRITE_ONLY)` on password fields to prevent leakage in API responses. Increase database column length (e.g., to 60) to accommodate secure hashes.
