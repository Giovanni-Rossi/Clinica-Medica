## 2026-03-31 - [HIGH] Secure password storage and prevent sensitive data exposure
**Vulnerability:** Plaintext password storage and exposure of passwords in API responses.
**Learning:** Legacy systems often lack proper password hashing and can inadvertently expose sensitive fields during JSON serialization if not explicitly restricted.
**Prevention:** Always use strong hashing algorithms like BCrypt for passwords and use framework-specific annotations (like `@JsonProperty(access = Access.WRITE_ONLY)` in Jackson) to protect sensitive data from exposure.
