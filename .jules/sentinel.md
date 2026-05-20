## 2024-05-20 - Plaintext Password Storage and Exposure
**Vulnerability:** Passwords were stored in plaintext in the database and exposed in JSON responses through the API.
**Learning:** The application lacked a password hashing strategy and used default Jackson serialization, which includes all fields by default, including sensitive credentials.
**Prevention:** Always use a strong hashing algorithm like BCrypt for password storage. Use `@JsonProperty(access = Access.WRITE_ONLY)` on sensitive fields in domain entities to prevent them from being serialized in API responses.
