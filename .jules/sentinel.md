## 2026-05-13 - Insecure Direct Role Assignment and Plaintext Passwords
**Vulnerability:** API endpoints allowed direct assignment of user roles (e.g., ROLE_ADMIN) via JSON input, and passwords were stored in plaintext.
**Learning:** Over-reliance on generic `parse` methods that map entire JSON objects to entities can lead to mass assignment vulnerabilities. Defaulting to insecure storage (plaintext) is a critical failure in defense-in-depth.
**Prevention:** Explicitly exclude sensitive fields (like roles or passwords) from generic JSON-to-Entity mapping. Always use a strong hashing algorithm like BCrypt for credentials before they reach the persistence layer.
