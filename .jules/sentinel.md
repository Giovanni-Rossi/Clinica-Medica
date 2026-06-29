## 2026-06-08 - Password Security Hardening
**Vulnerability:** Plaintext password storage in database and leakage in API responses.
**Learning:** Initial implementation stored user passwords without hashing and included them in JSON responses, exposing credentials. Mass assignment was also possible via the 'papel' field in controllers.
**Prevention:** Implement `BCryptPasswordEncoder` for hashing, use `@JsonProperty(access = Access.WRITE_ONLY)` on password fields, and filter sensitive fields during request parsing.
