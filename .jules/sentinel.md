## 2026-05-01 - [Multiple Security Flaws]
**Vulnerability:** Insecure password storage (plaintext), sensitive data exposure (passwords in API responses), and information leakage (stack traces in production).
**Learning:** The application lacked basic security hygiene in its persistence and API layers. `BCryptPasswordEncoder` was already configured but not utilized for registration/updates. `Jackson` annotations were missing on sensitive fields, leading to full object serialization including passwords.
**Prevention:**
1. Always hash passwords at the service layer before saving.
2. Use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` for sensitive fields in DTOs/Entities.
3. Replace `e.printStackTrace()` with structured logging or generic error responses in controllers.
4. Ensure database column lengths are sufficient for password hashes (e.g., 60-120 characters).
