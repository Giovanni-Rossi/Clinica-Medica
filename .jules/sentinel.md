## 2026-06-24 - Password Security Hardening and Access Control Regression
**Vulnerability:** Plaintext password storage in database and password leakage in API responses. Insecure API endpoints via permitAll.
**Learning:** Security fixes can easily regress if not properly integrated or if the codebase is reset. Automated tests are crucial to prevent this.
**Prevention:** Implement BCrypt hashing in controllers, use @JsonProperty(access = Access.WRITE_ONLY) in entities, and restrict API endpoints in WebSecurityConfig.
