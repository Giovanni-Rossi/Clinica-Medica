## 2026-05-15 - [Privilege Escalation and Plaintext Passwords]
**Vulnerability:** User passwords were stored in plaintext and roles could be injected via API requests.
**Learning:** The application was using manual JSON parsing in controllers without validating which fields should be updatable by the user, leading to a Mass Assignment vulnerability. Password hashing was completely missing.
**Prevention:** Always use a secure password encoder (like BCrypt) and explicitly define which fields can be populated from user input. Use `@JsonProperty(access = Access.WRITE_ONLY)` on sensitive fields like passwords to prevent them from being leaked in API responses.
