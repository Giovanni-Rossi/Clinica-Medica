## 2026-03-14 - Fix plaintext password storage and exposure
**Vulnerability:** Plaintext passwords stored in the database and exposed in API responses.
**Learning:** Legacy systems often store passwords in plaintext. When implementing hashing, a transition strategy is needed to avoid locking out existing users or re-hashing already hashed passwords during updates. Also, manual JSON parsing in controllers requires explicit checks for field presence to avoid overwriting existing data with nulls.
**Prevention:** Always use a strong, salted hashing algorithm like BCrypt. Use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` to prevent sensitive fields from being serialized. Ensure controllers handle partial updates correctly.
