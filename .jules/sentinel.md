## 2026-06-28 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Plaintext password storage and mass assignment in user controllers.
**Learning:** Storing passwords in plaintext and allowing users to set their own roles (mass assignment) via API endpoints poses significant security risks, including unauthorized access and privilege escalation.
**Prevention:** Implement BCrypt hashing for all passwords, secure sensitive fields using @JsonProperty(access = Access.WRITE_ONLY), and explicitly filter privileged fields like 'papel' in controllers during request parsing.
