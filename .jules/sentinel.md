## 2026-05-27 - Password Security Hardening
**Vulnerability:** Plaintext password storage and leakage in API responses.
**Learning:** Spring Boot entities by default serialize all fields to JSON, including sensitive ones like 'senha'. Additionally, controllers were saving raw strings without hashing.
**Prevention:** Use `@JsonProperty(access = Access.WRITE_ONLY)` on sensitive entity fields and implement `BCryptPasswordEncoder` hashing in the service or controller layer before persistence. Ensure database column lengths (e.g., 60 chars) support secure hashes.
