## 2024-05-04 - [CRITICAL] Insecure Plaintext Password Storage
**Vulnerability:** User passwords (both for Cliente and Medico) were being stored in the database in plaintext format.
**Learning:** The application relied on manual parsing of JSON in controllers and direct saving via service layers without any security transformation. Standard Spring Security `WebSecurityConfig` was configured with `BCryptPasswordEncoder`, but it was only used for authentication, not for the creation or update of users.
**Prevention:** Always use a `PasswordEncoder` to hash passwords before persisting them to the database. Implement this logic in the service layer to ensure it's applied consistently regardless of the entry point (REST API, web forms, etc.).
