## 2026-06-06 - Password Security Hardening
**Vulnerability:** Plaintext password storage and leakage in API responses.
**Learning:** Default Jackson serialization includes all fields, including sensitive ones like passwords. Simply hashing passwords in the controller is not enough if the hashed password is still leaked in GET responses.
**Prevention:** Use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` on sensitive fields in JPA entities and implement BCrypt hashing in the controller layer before saving.
