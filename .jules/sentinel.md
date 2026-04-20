# Sentinel Journal

## 2026-04-20 - [Secure Password Management and Information Leakage Fix]
**Vulnerability:** Passwords stored in plaintext, exposed in API responses, and stack traces leaked via `e.printStackTrace()`.
**Learning:** Legacy systems often bypass framework-level protections (like `@JsonProperty`) when using manual JSON parsing (e.g., `JSONObject`). Additionally, increasing column length for BCrypt hashes (to 60) is crucial for database persistence.
**Prevention:** Always use `BCryptPasswordEncoder` in the service layer, enforce `WRITE_ONLY` access for sensitive fields, and replace `e.printStackTrace()` with proper logging or secure error handling.
