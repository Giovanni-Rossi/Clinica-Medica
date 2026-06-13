## 2026-06-13 - Password Security Hardening
**Vulnerability:** Plaintext password storage and sensitive information leakage in API responses.
**Learning:** Storing passwords in plaintext is a critical security risk. Additionally, exposing password hashes (even if hashed) in API responses can facilitate offline brute-force attacks if the hashes are leaked.
**Prevention:** Always use a strong, salted hashing algorithm like BCrypt for password storage. Use Jackson annotations like `@JsonProperty(access = Access.WRITE_ONLY)` to ensure sensitive fields are never serialized into JSON responses. Restrict API access using Role-Based Access Control (RBAC) to ensure only authorized users can access sensitive endpoints.
