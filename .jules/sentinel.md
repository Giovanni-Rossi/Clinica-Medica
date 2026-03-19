## 2026-03-19 - Insecure password storage and exposure
**Vulnerability:** Passwords for 'Cliente' and 'Medico' were stored in plaintext and exposed in JSON API responses.
**Learning:** Storing passwords in plaintext is a critical security risk. Additionally, lack of proper JSON serialization controls leaked sensitive data to any client accessing the API. The existing service layer did not have any hashing logic, and controllers were allowing mass assignment including password field.
**Prevention:**
1. Use Jackson's `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` to prevent sensitive fields from being serialized in responses.
2. Implement password hashing using a strong algorithm like BCrypt at the service layer before persistence.
3. Use `encoder.encode()` only if the password is not already hashed (e.g., check for BCrypt prefix '$2') to allow updates without double-hashing.
4. Increase database column lengths to accommodate hashed strings (e.g., 60 characters for BCrypt).
