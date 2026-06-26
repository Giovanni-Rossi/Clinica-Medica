## 2026-06-26 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Plaintext password storage, password leakage in API responses, and mass assignment in the `papel` (role) field.
**Learning:** Storing passwords in plaintext is a critical security risk. Exposing them in JSON responses, even if hashed, increases the attack surface. Allowing the `papel` field to be set via API allows users to escalate their own privileges.
**Prevention:** Use BCrypt for hashing passwords before persistence. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent password leakage in JSON. Filter out sensitive/privileged fields like `papel` in the controller layer to prevent mass assignment.
