## 2026-05-24 - [Broken Access Control and Password Leakage]
**Vulnerability:** Many sensitive API endpoints (/api/clientes, /api/medicos, /api/consultas) were publicly accessible due to `permitAll()` in `WebSecurityConfig`. Additionally, passwords were being leaked in JSON responses.
**Learning:** Default security configurations often start with broad permissions for development, which can be easily forgotten. Entities need explicit serialization controls for sensitive fields.
**Prevention:** Always follow the principle of least privilege in `WebSecurityConfig`. Use `@JsonProperty(access = Access.WRITE_ONLY)` for sensitive fields like passwords to ensure they are handled securely during serialization.
