## 2026-06-04 - Password Security Hardening
**Vulnerability:** Plaintext password storage and potential leakage via JSON responses.
**Learning:** Storing passwords in plaintext is a critical security risk. Additionally, default JSON serialization can expose sensitive fields if not explicitly restricted.
**Prevention:** Always hash passwords using a strong algorithm like BCrypt before storage. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive fields from being serialized in responses.

## 2026-06-04 - API Access Control
**Vulnerability:** Overly permissive access to sensitive API endpoints.
**Learning:** Allowing public access to endpoints that list or modify user data can lead to data breaches and unauthorized actions.
**Prevention:** Implement strict Role-Based Access Control (RBAC) and follow the principle of least privilege. Restrict sensitive endpoints to specific roles (e.g., `ROLE_ADMIN`).
