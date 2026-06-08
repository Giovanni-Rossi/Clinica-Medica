## 2026-06-08 - Password Security Hardening
**Vulnerability:** Plaintext password storage and potential password leakage in API responses.
**Learning:** Storing passwords in plaintext is a critical vulnerability. Additionally, default JSON serialization can expose sensitive fields if not explicitly restricted.
**Prevention:** Always use a strong one-way hashing algorithm like BCrypt for password storage. Mark sensitive fields in domain entities with `@JsonProperty(access = Access.WRITE_ONLY)` to prevent exposure in API responses. Ensure database columns are wide enough to store secure hashes.
