## 2025-03-13 - Secure Password Storage & Prevention of Exposure
**Vulnerability:** Plaintext password storage and sensitive data exposure.
**Learning:** Legacy systems often store passwords in plaintext and expose them in API responses. Using Jackson's `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` is a clean way to prevent exposure while allowing input. Password hashing must be idempotent in the service layer to avoid double-hashing during updates.
**Prevention:** Always use BCrypt for passwords and ensure sensitive fields are excluded from serialization.
