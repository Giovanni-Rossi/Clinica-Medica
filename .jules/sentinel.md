## 2026-03-15 - Securing Credentials and Roles
**Vulnerability:** Plaintext password storage, password exposure in JSON responses, and privilege escalation via mass assignment on user roles.
**Learning:** Legacy systems often lack baseline security controls. Mixing manual JSON parsing with automated data binding can lead to mass assignment risks if fields like 'role' (papel) are not explicitly excluded. Also, switching to BCrypt without a migration strategy requires non-re-hashing checks in the service layer.
**Prevention:** Always use WRITE_ONLY access for password fields in DTOs/Entities. Implement hashing in the service layer with checks for existing hashes. Use strict allow-lists or DTOs to prevent mass assignment of sensitive fields like user roles.
