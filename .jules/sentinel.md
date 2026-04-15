# Sentinel Journal 🛡️

## 2026-04-15 - [Secure Password Management]
**Vulnerability:** Plaintext password storage and exposure in API responses.
**Learning:** Domain entities (Cliente, Medico) lacked protection for the `senha` field, leading to potential exposure in JSON responses and insecure storage in the database.
**Prevention:** Use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` and implement BCrypt hashing in the service layer.

## 2026-04-15 - [Information Leakage]
**Vulnerability:** Internal stack traces exposed via `e.printStackTrace()`.
**Learning:** Several controllers were using `e.printStackTrace()`, which can leak sensitive application internals to logs or potentially to end-users depending on environment configuration.
**Prevention:** Use generic error responses and proper logging (e.g., SLF4J) instead of printing stack traces directly.
