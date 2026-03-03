# Sentinel Journal 🛡️

## 2026-03-03 - [Password Storage & Exposure]
**Vulnerability:** Plaintext password storage in database and exposure in API responses.
**Learning:** The application was using simple string fields for passwords in JPA entities and not excluding them from JSON serialization.
**Prevention:** Use `BCryptPasswordEncoder` for hashing before storage and `@JsonIgnore` on sensitive entity fields.
