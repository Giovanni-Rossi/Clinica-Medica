## 2024-04-17 - Secure Password Management and Info Leakage Prevention
**Vulnerability:** Plaintext password storage and exposure of password hashes in API responses, combined with internal information leakage via stack traces in logs.
**Learning:** Framework-level protections like Jackson's `@JsonProperty` are bypassed when using manual JSON parsing (e.g., `JSONObject`). Additionally, in legacy systems, transitioning to hashed passwords requires a strategy to avoid locking out existing users (e.g., checking for BCrypt prefixes).
**Prevention:** Always use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` for sensitive fields, implement server-side hashing before persistence, and replace `e.printStackTrace()` with structured logging (SLF4J) to avoid leaking application internals.
