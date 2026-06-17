## 2026-06-17 - Password Security Hardening
**Vulnerability:** Plaintext password storage in database and hash leakage in API responses.
**Learning:** Default JPA/Jackson behavior serializes all fields, including sensitive ones. BCrypt requires a minimum column length (typically 60) which exceeded the original 30-character limit.
**Prevention:** Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent field serialization and ensure column lengths are sufficient for secure hashing algorithms.
