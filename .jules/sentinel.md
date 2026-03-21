## 2026-03-21 - Secure Password Hashing and Exposure Prevention
**Vulnerability:** Plaintext password storage and exposure in JSON API responses.
**Learning:** Transitioning a legacy system to secure hashing requires a non-breaking strategy. A prefix check (e.g., checking for "$2a$") in the service layer allows for incremental updates and prevents double-hashing during re-saves without requiring a massive data migration upfront.
**Prevention:** Use `BCryptPasswordEncoder` for all credential storage and leverage Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` on sensitive entity fields to ensure they are never serialized into API responses.
