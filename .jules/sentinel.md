## 2026-04-07 - Secure password hashing with double-hashing protection
**Vulnerability:** Passwords were stored in plaintext and leaked in JSON responses.
**Learning:** Manual JSON parsing using `JSONObject` (json-simple) bypasses framework-level security annotations like `@JsonProperty(access = Access.WRITE_ONLY)` unless the response is properly serialized using Jackson or similar. Furthermore, service-layer hashing without a check for existing hashes leads to double-hashing and user lockout during updates.
**Prevention:** Always use `@JsonProperty(access = Access.WRITE_ONLY)` on sensitive fields and implement a prefix check (e.g., checking for `$2a$`) before hashing in the service layer to ensure idempotency.
