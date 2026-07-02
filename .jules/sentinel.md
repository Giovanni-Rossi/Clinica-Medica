## 2024-10-24 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Plaintext password storage, password exposure in JSON responses, and role escalation via mass assignment.
**Learning:** The application was storing passwords in plaintext with a column length too short for hashes (30 chars). REST controllers were manually parsing JSON into domain objects and including the 'papel' (role) field directly from the request, allowing any user to register with administrative privileges.
**Prevention:**
1. Use `BCryptPasswordEncoder` to hash passwords before persistence.
2. Set the password column length to at least 60 characters (e.g., `@Column(length = 60)`).
3. Use `@JsonProperty(access = Access.WRITE_ONLY)` on password fields to prevent them from being serialized in API responses.
4. Explicitly exclude sensitive fields like 'papel' from being parsed from client-provided JSON in controllers.
5. Set default roles and statuses programmatically in the controller's creation methods rather than accepting them from the request.
