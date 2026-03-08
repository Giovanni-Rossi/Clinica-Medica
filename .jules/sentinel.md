## 2026-03-08 - Plaintext Password Storage and Exposure
**Vulnerability:** User passwords for both `Cliente` and `Medico` entities were being stored as plaintext in the database and exposed in JSON responses through the REST API.
**Learning:** Storing passwords in plaintext is a critical security risk. Additionally, Spring Boot's default behavior of serializing all entity fields to JSON can leak sensitive fields like passwords.
**Prevention:**
1. Always use a strong one-way hashing algorithm like BCrypt for password storage.
2. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive fields from being serialized in API responses.
3. Ensure service-layer logic handles hashing before persistence and avoids re-hashing already hashed strings.
4. Increase database column lengths to accommodate hash strings (60 characters for BCrypt).
