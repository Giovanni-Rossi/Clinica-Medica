## 2024-10-24 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Plaintext password storage and mass assignment vulnerability in user registration/update.
**Learning:** Storing passwords in plaintext is a critical security risk. Allowing users to specify their own roles (papel) in the request body can lead to privilege escalation.
**Prevention:** Use BCrypt for password hashing. Use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` to prevent password leakage in API responses. Remove sensitive fields like 'papel' from JSON parsing logic in controllers to prevent mass assignment.
