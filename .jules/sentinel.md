## 2026-05-06 - Password Storage and Schema Limits
**Vulnerability:** Passwords for `Cliente` and `Medico` were stored in plaintext, and the database schema for the `senha` field was restricted to 30 characters.
**Learning:** Even when `BCryptPasswordEncoder` is configured in Spring Security, it must be explicitly invoked in the service layer before persistence. Furthermore, database columns must be wide enough (at least 60 characters for BCrypt) to accommodate secure hashes; otherwise, persistence will fail.
**Prevention:** Always implement hashing in the service layer and ensure entity `@Column` lengths for sensitive fields are future-proofed (e.g., 255 characters). Add automated unit tests to verify hashing before persistence.
