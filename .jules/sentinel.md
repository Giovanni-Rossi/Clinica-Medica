## 2026-04-04 - Password Security Remediation
**Vulnerability:** Plaintext password storage and sensitive data exposure in API responses.
**Learning:** Manual JSON parsing in Spring Boot controllers (using `JSONObject`) bypasses standard Jackson annotations if not carefully integrated, and default Spring Security configurations (like `WebSecurityConfig`) may be too permissive, requiring manual enforcement of security practices like password hashing in the service layer.
**Prevention:** Always use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` on sensitive fields in domain entities and ensure that service layers consistently apply one-way hashing (e.g., BCrypt) for all password-related operations, including updates.
