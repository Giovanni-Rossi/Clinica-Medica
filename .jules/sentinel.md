## 2026-03-18 - Hashing Passwords in Legacy Systems
**Vulnerability:** Passwords were stored in plaintext and exposed in API responses.
**Learning:** When adding password hashing to an existing system, you must check for existing hashes (e.g., checking for the '$2' prefix in BCrypt) to avoid re-hashing them during updates. Using Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` is an effective way to prevent sensitive fields from being serialized in API responses without breaking deserialization for creation/updates.
**Prevention:** Always use a strong hashing algorithm like BCrypt for password storage. Configure domain entities to exclude sensitive fields from JSON serialization by default.
