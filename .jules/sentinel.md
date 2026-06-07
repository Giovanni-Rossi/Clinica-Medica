## 2026-05-26 - Password Security Hardening
**Vulnerability:** Plaintext password storage and sensitive data exposure in JSON responses.
**Learning:** The application stores passwords in plaintext and returns them in API responses. The database column length is also insufficient for secure hashes.
**Prevention:** Use BCrypt hashing for password storage, mark password fields as write-only for JSON serialization, and ensure database columns have enough space for hashes.
