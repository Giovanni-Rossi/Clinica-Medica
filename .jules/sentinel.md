## 2026-07-03 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Plaintext password storage, password exposure in JSON responses, and potential role escalation via mass assignment in REST controllers.
**Learning:** Spring Boot applications using manual JSON parsing (e.g., `json-simple`) in controllers bypass standard Spring Data/Jackson protections if not explicitly handled. Plaintext storage and lack of `@JsonProperty(access = Access.WRITE_ONLY)` are common regressions in such setups.
**Prevention:** Always use a strong hashing algorithm like BCrypt, ensure database columns are sized correctly (e.g., length=60), use `@JsonProperty` to control serialization, and explicitly filter privileged fields (like `papel`) during manual request parsing.
