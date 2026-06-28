## 2026-06-28 - Password Security Hardening
**Vulnerability:** Passwords were stored in plaintext in the database and leaked in API responses.
**Learning:** Domain entities were using standard serialization which included the password field. The controllers were also saving passwords without hashing.
**Prevention:** Use `BCryptPasswordEncoder` for hashing passwords in controllers and `@JsonProperty(access = Access.WRITE_ONLY)` on password fields in domain entities to prevent leakage during serialization. Increased column length to 60 to accommodate BCrypt hashes.
