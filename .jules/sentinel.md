## 2026-06-08 - Password Security Hardening
**Vulnerability:** Passwords were being stored in plaintext in the database, leaked in JSON API responses, and sensitive API endpoints were publicly accessible without authentication.
**Learning:** Default configurations often prioritize ease of development over security. Missing `@JsonProperty(access = Access.WRITE_ONLY)` on entity password fields and `.permitAll()` on API endpoints are common gaps.
**Prevention:** Always use BCrypt for password hashing, ensure sensitive entity fields are marked as write-only for JSON serialization, and strictly define role-based access control for all API endpoints.
