## 2026-03-16 - Insecure Password Storage and Mass Assignment
**Vulnerability:** Passwords were stored in plaintext and exposed in API responses. Users could also escalate privileges by providing a 'papel' (role) field in JSON requests.
**Learning:** The application lacked password hashing and didn't use Jackson annotations to prevent sensitive data exposure. Controllers were also vulnerable to mass assignment because they parsed all JSON fields into domain entities.
**Prevention:** Use `BCryptPasswordEncoder` for hashing, `@JsonProperty(access = Access.WRITE_ONLY)` to protect sensitive fields, and explicitly exclude sensitive fields from manual JSON parsing in controllers.
