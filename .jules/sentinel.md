## 2026-03-10 - Secure Password Storage and Exposure Prevention
**Vulnerability:** The application was storing user and doctor passwords in plaintext in the database. Furthermore, these passwords (even if hashed later) would be exposed in API responses because they were part of the serialized entity.
**Learning:** Legacy systems often lack modern security defaults. Simply adding a hashing mechanism is not enough; one must also ensure the database schema can accommodate the hash (BCrypt requires ~60 characters) and that the API layer does not leak the secret. Additionally, manual JSON parsing in controllers requires careful null checks to avoid accidentally overwriting existing sensitive data with nulls during partial updates.
**Prevention:**
1. Always use a strong, salted hashing algorithm like BCrypt for password storage.
2. Use Jackson annotations like `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` on sensitive entity fields to prevent them from being serialized in responses.
3. In the service layer, implement a check to avoid re-hashing already hashed passwords.
4. When performing partial updates from JSON, ensure that sensitive fields are only updated if they are explicitly provided in the request body.
