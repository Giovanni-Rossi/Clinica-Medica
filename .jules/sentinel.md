## 2026-03-20 - Secure Password Management
**Vulnerability:** Passwords were stored in plaintext and exposed in API responses.
**Learning:** Legacy systems often lack hashing. Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` is an effective way to prevent exposure without affecting deserialization during creation/updates.
**Prevention:** Always use a strong hashing algorithm like BCrypt and ensure sensitive fields are never serialized in API responses. Use a transition check (e.g., checking for the '$2a$' prefix) when introducing hashing to avoid re-hashing already secure passwords.
