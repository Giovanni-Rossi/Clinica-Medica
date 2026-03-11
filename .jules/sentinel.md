## 2025-01-24 - Plaintext password storage and exposure in entities
**Vulnerability:** Passwords for `Medico` and `Cliente` entities were stored in plaintext and exposed in API responses.
**Learning:** JPA entities in this codebase lacked `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` annotations on sensitive fields, and the service layer performed no hashing before saving to the database.
**Prevention:** Secure sensitive fields with Jackson annotations to prevent exposure and always hash passwords using a strong algorithm like BCrypt in the service layer before saving.
