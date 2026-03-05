## 2026-03-05 - Plaintext Password Storage and Exposure
**Vulnerability:** Passwords for `Cliente` and `Medico` were stored as plaintext in the database and exposed in JSON API responses.
**Learning:** The application lacked a hashing strategy in the service layer, and domain entities were directly serialized to JSON without filtering sensitive fields. Furthermore, the database column length (30) was insufficient for secure BCrypt hashes (60).
**Prevention:** Always use `BCryptPasswordEncoder` for password storage. Use `@JsonIgnore` to prevent sensitive field exposure. When using `@JsonIgnore`, ensure controllers check for field presence in requests to avoid accidental data loss (overwriting with null) during updates.
