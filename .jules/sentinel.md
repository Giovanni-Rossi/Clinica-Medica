## 2026-05-19 - Password Hashing and Exposure Prevention
**Vulnerability:** Passwords were stored in plaintext and exposed in JSON API responses.
**Learning:** Default JPA entity serialization includes all fields unless explicitly ignored, leading to credential leakage. Plaintext storage is a critical risk if the database is compromised.
**Prevention:** Use `@JsonProperty(access = Access.WRITE_ONLY)` on sensitive fields and implement strong hashing (like BCrypt) before persistence.
