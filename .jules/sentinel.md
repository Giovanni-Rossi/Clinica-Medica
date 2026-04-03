# Sentinel Journal

Critical security learnings for the Clinica application.

## 2026-04-03 - Insecure Password Storage
**Vulnerability:** Passwords for both `Cliente` and `Medico` were stored in plaintext in the database and exposed in API responses.
**Learning:** Default project templates or early-stage development often omit security best practices like hashing and selective field exposure.
**Prevention:** Always use `BCryptPasswordEncoder` for password storage and `@JsonProperty(access = Access.WRITE_ONLY)` for sensitive fields in domain entities.
