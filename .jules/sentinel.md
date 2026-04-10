## 2026-04-10 - Secure Password Handling
**Vulnerability:** Passwords were stored in plaintext and exposed in API responses.
**Learning:** Legacy systems often lack modern security practices like password hashing. Implementing `BCryptPasswordEncoder` in the service layer provides a centralized way to secure credentials. Additionally, using Jackson's `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` is an effective way to prevent sensitive field exposure without changing the domain model significantly.
**Prevention:** Always use a strong one-way hashing algorithm (like BCrypt) for credentials. Use framework-level annotations to control sensitive data serialization.

## 2026-04-10 - Information Leakage via Stack Traces
**Vulnerability:** Controllers used `e.printStackTrace()`, which could expose internal application details.
**Learning:** Default exception handling that prints to standard error is dangerous in production.
**Prevention:** Implement proper logging and return generic error messages to the client.
