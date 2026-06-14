## 2026-06-14 - Password Security Hardening
**Vulnerability:** Plaintext password storage in database and exposure in API JSON responses.
**Learning:** Default JPA/Jackson behavior persists and serializes all fields, including sensitive ones. Plaintext storage allows total compromise if the database is leaked.
**Prevention:** Use BCrypt hashing before persistence and `@JsonProperty(access = Access.WRITE_ONLY)` to prevent serialization of sensitive fields.
