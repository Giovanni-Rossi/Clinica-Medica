## 2026-03-06 - Sensitive Data Exposure via API
**Vulnerability:** Passwords of `Cliente` and `Medico` entities are exposed in plaintext in all API responses.
**Learning:** The application lacks proper DTOs or Jackson annotations to prevent sensitive fields from being serialized. Manual parsing in controllers also lacks checks for partial updates, which could lead to data loss when combined with `@JsonIgnore`.
**Prevention:** Always use `@JsonIgnore` on sensitive entity fields and implement robust DTO patterns or conditional update logic in controllers to handle partial data securely.
