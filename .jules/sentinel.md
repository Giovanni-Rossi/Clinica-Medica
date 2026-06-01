## 2026-06-01 - Insecure Password Handling and Data Exposure
**Vulnerability:** Passwords are stored in plaintext and exposed in API responses. Additionally, sensitive API endpoints are publicly accessible.
**Learning:** Storing passwords in plaintext is a critical security risk. Exposing them in API responses further increases the risk of credential theft. Lack of access control on sensitive endpoints allows unauthorized users to view and modify patient and doctor data.
**Prevention:** Always hash passwords using a strong algorithm like BCrypt. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive fields from being serialized in API responses. Implement proper authentication and authorization for all sensitive endpoints.
