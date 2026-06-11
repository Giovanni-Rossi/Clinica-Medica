## 2026-06-11 - Password Security Hardening and Mass Assignment Fix
**Vulnerability:** Plaintext password storage and mass assignment (role injection) via API endpoints.
**Learning:** Storing passwords in plaintext is a critical security risk. Additionally, allowing the `papel` (role) field to be set directly from JSON input allows any user to grant themselves administrative privileges.
**Prevention:** Always use a strong hashing algorithm like BCrypt for passwords. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent password hashes from being returned in API responses. Explicitly control which fields can be updated via API to prevent mass assignment vulnerabilities.
