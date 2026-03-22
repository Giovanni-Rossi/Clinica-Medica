## 2025-05-15 - Insecure Password Storage and Exposure
**Vulnerability:** Passwords for both `Cliente` and `Medico` were stored as plaintext in the database and exposed in API responses.
**Learning:** The application lacked password hashing in the service layer and appropriate JSON annotations to protect sensitive fields.
**Prevention:** Use `BCryptPasswordEncoder` to hash passwords before saving and Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` to prevent sensitive data from being serialized in responses.

## 2025-05-15 - Sensitive Information Leakage via Stack Traces
**Vulnerability:** Controllers were using `e.printStackTrace()` in catch blocks, which can leak internal application structure and dependency information in logs.
**Learning:** Standard error handling should avoid printing full stack traces to the console/logs in a way that could be exposed.
**Prevention:** Use a proper logging framework and return generic error responses to the client.
