## 2026-06-05 - Password Security and RBAC Hardening
**Vulnerability:** Plaintext password storage and privilege escalation via JSON input.
**Learning:** Storing passwords in plaintext is a critical risk. Also, blindly parsing user roles from JSON input allows any user to elevate their privileges to ADMIN.
**Prevention:** Always hash passwords using a strong algorithm like BCrypt before storage. Mark sensitive fields as write-only in JSON serialization. Hardcode or strictly validate roles assigned during user registration/update to prevent privilege escalation.
