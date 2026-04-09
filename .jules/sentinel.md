# Sentinel Journal

## 2026-04-09 - Plaintext Password Storage and Exposure
**Vulnerability:** Passwords for clients and doctors were being stored in plaintext in the database and exposed in API responses.
**Learning:** Relying on default entity mapping without security-focused annotations (@JsonProperty) and service-layer hashing leads to sensitive data exposure and storage risks.
**Prevention:** Always use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` on sensitive fields and implement hashing (e.g., BCrypt) in the service layer before persistence.
