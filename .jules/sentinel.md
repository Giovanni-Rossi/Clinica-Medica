## 2026-02-28 - BCrypt Password Hashing and JSON Exposure Prevention
**Vulnerability:** Passwords were stored in plaintext and exposed in API responses via JSON serialization.
**Learning:** Even with Spring Security configured, entities may still expose sensitive fields if not explicitly ignored. BCrypt hashes require more than 30 characters (usually 60).
**Prevention:** Use `@JsonIgnore` on sensitive entity fields and implement hashing in the service layer with a check for existing hashes to allow idempotent saves.
