## 2026-03-29 - [Privilege Escalation via Mass Assignment]
**Vulnerability:** Mass assignment in `ClienteController` and `MedicoController` allowed unauthenticated users to grant themselves roles (e.g., ROLE_ADMIN) by providing a `papel` field in the JSON request body.
**Learning:** Manual JSON parsing using `JSONObject` (json-simple) bypasses typical framework-level protections (like `@JsonIgnore` or `@JsonProperty(access = Access.WRITE_ONLY)`) because it maps arbitrary JSON keys directly to entity fields via manual setters.
**Prevention:** Explicitly exclude sensitive fields like `papel` and `enabled` from manual parsing methods. Assign these fields programmatically in the controller or service layer based on the application's business logic.
