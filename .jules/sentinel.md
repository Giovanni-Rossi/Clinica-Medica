## 2026-05-09 - [Secure Password Storage and Privilege Escalation Prevention]
**Vulnerability:** Passwords were stored in plaintext, and user roles could be manipulated via JSON in REST endpoints (/api/clientes, /api/medicos).
**Learning:** Hardcoding 'permitAll()' on REST endpoints without fine-grained control over which fields can be updated allows attackers to escalate privileges and exposes sensitive data.
**Prevention:** Always use a secure password encoder (e.g., BCrypt), and explicitly control which fields are mapped from request bodies to domain entities in the controller layer.
