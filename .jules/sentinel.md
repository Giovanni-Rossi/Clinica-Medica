# Sentinel's Journal - Critical Learnings

## 2026-03-02 - Plaintext Password Storage and API Exposure
**Vulnerability:** Passwords for `Cliente` and `Medico` were stored in plaintext in the database and exposed in JSON responses via the REST API.
**Learning:** Default entity mapping without `@JsonIgnore` or explicit DTOs can lead to sensitive data leakage. Plaintext storage is a critical risk if the database is compromised.
**Prevention:** Always use password hashing (e.g., BCrypt) before persisting user credentials and use `@JsonIgnore` on sensitive fields in entities.
