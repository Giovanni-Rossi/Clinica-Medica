## 2026-06-18 - Password Security Hardening
**Vulnerability:** Plaintext password storage and leakage via API, plus mass assignment of user roles.
**Learning:** Default JPA/Spring Boot setups often store passwords as plaintext if not explicitly hashed. Jackson will also serialize all fields by default, including sensitive ones like passwords.
**Prevention:** Always use BCrypt for password hashing. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive fields from being serialized to JSON. Explicitly control which fields can be updated from JSON to prevent mass assignment of roles or other sensitive attributes.
