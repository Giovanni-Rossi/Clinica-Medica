## 2026-06-23 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Plaintext password storage and mass assignment in user controllers.
**Learning:** Storing passwords in plaintext exposes users to significant risk if the database is compromised. Additionally, allowing clients to set their own roles (mass assignment) can lead to privilege escalation.
**Prevention:** Always hash passwords using a strong, salted algorithm like BCrypt before persistence. Prevent mass assignment by explicitly filtering or excluding privileged fields (like 'papel') from user-controlled input during entity parsing. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive data leakage in JSON responses.
