## 2026-03-01 - [Secure Password Storage]
**Vulnerability:** Passwords were stored in plaintext in the database and exposed in API responses.
**Learning:** Even if a BCryptPasswordEncoder bean is configured in Spring Security, it must be explicitly used in the service layer before saving entities. Additionally, @JsonIgnore is necessary to prevent sensitive fields from being serialized in JSON responses.
**Prevention:** Always use @JsonIgnore on password fields and ensure a hashing mechanism is integrated into the persistence flow.
