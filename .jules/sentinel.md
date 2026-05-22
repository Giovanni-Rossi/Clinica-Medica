## 2026-05-22 - [Plaintext Password Storage and Leakage]
**Vulnerability:** Passwords were stored as plaintext in the database and leaked in JSON responses from the REST API.
**Learning:** Default behavior of entities and controllers often results in accidental data leakage and insecure storage if not explicitly addressed with security annotations and manual hashing.
**Prevention:** Always use BCrypt for hashing passwords in controllers/services and use @JsonProperty(access = Access.WRITE_ONLY) to prevent password leakage during serialization.
