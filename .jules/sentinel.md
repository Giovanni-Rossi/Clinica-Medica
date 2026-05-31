## 2026-05-31 - Plaintext Password Storage and Leakage
**Vulnerability:** Passwords for `Cliente` and `Medico` were stored in plaintext in the database and leaked via the REST API.
**Learning:** Default JPA/Jackson behavior will store and serialize all fields, including sensitive ones like passwords, unless explicitly configured otherwise.
**Prevention:** Always use a strong hashing algorithm like BCrypt for password storage and use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive fields from being serialized in API responses.
