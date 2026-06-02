## 2026-06-02 - Password Security Hardening
**Vulnerability:** Plaintext password storage and sensitive data leakage in JSON responses.
**Learning:** The application was storing passwords as plaintext and exposing them in API responses. The API endpoints were also largely unprotected.
**Prevention:** Implement BCrypt hashing in the controller layer, use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent password leakage, and restrict sensitive API endpoints to users with appropriate roles (e.g., `ROLE_ADMIN`). Always use an H2 in-memory database with a dedicated test profile for unit testing to avoid external database dependencies.
