# Sentinel Journal

## 2025-03-24 - Plaintext Password Storage and Exposure
**Vulnerability:** Passwords for `Cliente` and `Medico` were stored as plaintext in the database and exposed in JSON responses from the `/api/clientes` and `/api/medicos` endpoints.
**Learning:** The application lacked both a password hashing strategy and response filtering for sensitive entity fields, making it easy for an attacker to obtain user credentials if they gain access to the database or intercept API traffic.
**Prevention:** Implement `BCryptPasswordEncoder` for all password storage and use Jackson annotations like `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` to ensure sensitive data is never leaked in API responses.
