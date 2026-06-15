## 2026-06-15 - [CRITICAL] Insecure Password Handling and Broken Access Control

**Vulnerability:** Plaintext password storage and leakage through JSON API, combined with unprotected administrative endpoints.

**Learning:** The application stores user passwords in plaintext and exposes them in REST API responses. Furthermore, the `WebSecurityConfig` uses `.permitAll()` for sensitive CRUD operations on users and doctors, effectively bypassing any authentication for these actions. Initial demo data also uses plaintext passwords.

**Prevention:**
1. Use `BCryptPasswordEncoder` to hash passwords before persistence.
2. Use `@JsonProperty(access = Access.WRITE_ONLY)` on password fields in entity classes to prevent them from being serialized in JSON responses.
3. Configure `WebSecurityConfig` to require `ROLE_ADMIN` for sensitive administrative API endpoints.
4. Ensure all password-related columns in the database have sufficient length (e.g., 60 chars) to store BCrypt hashes.
