## 2026-03-27 - Password Security and Mass Assignment
**Vulnerability:** Plaintext passwords, role-based privilege escalation via manual JSON parsing, and password leakage in API responses.
**Learning:** Manual JSON parsing using `JSONObject` in controllers bypassed framework-level protections like `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` and allowed mass assignment of the `papel` (role) field.
**Prevention:** Use `BCryptPasswordEncoder` for hashing, ensure domain fields use `WRITE_ONLY` access to prevent exposure, and explicitly manage sensitive fields like roles in controllers rather than blindly mapping all JSON keys to entity properties.
