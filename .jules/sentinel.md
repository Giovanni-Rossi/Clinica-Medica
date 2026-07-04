## 2024-10-24 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** User passwords were stored in plaintext, leaked in API responses, and the 'papel' (role) field was susceptible to mass assignment in REST controllers.
**Learning:** Default JPA/Jackson behavior and manual JSON parsing without filtering can lead to significant security gaps like info leakage and privilege escalation.
**Prevention:** Use BCrypt for password hashing, `@JsonProperty(access = Access.WRITE_ONLY)` to prevent leakage, and explicitly filter sensitive fields during manual JSON parsing in controllers.
