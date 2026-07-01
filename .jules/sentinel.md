## 2024-10-24 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Passwords were stored in plaintext in the database and exposed in JSON responses. Additionally, controllers allowed mass assignment of the 'papel' (role) field from JSON input.
**Learning:** Manual JSON parsing in controllers without filtering sensitive fields allows users to escalate privileges or bypass security controls.
**Prevention:** Implement BCrypt hashing for passwords, use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` for sensitive fields, and explicitly filter or exclude privileged fields during manual JSON-to-entity mapping.
