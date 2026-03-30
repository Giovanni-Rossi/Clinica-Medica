## 2026-03-30 - Plaintext Password Storage and Sensitive Data Leakage
**Vulnerability:** Passwords were stored in plaintext and included in API responses for `Cliente` and `Medico` entities.
**Learning:** The application lacked a password hashing mechanism in its service layer despite having a `BCryptPasswordEncoder` bean configured in `WebSecurityConfig`. Additionally, default Jackson serialization was exposing sensitive fields over the REST API.
**Prevention:** Always implement password hashing in the service layer before saving to the database. Use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` to protect sensitive fields from serialization. Ensure database columns for hashed passwords have sufficient length (e.g., 60 characters for BCrypt).
