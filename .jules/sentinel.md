# Sentinel Security Journal

## 2026-04-12 - Mass Assignment and Privilege Escalation in Controllers
**Vulnerability:** Manual JSON parsing using `JSONObject` in `ClienteController`, `MedicoController`, and `ConsultaController` allowed users to provide sensitive fields like `id` and `papel` (role) in API requests.
**Learning:** Framework-level protections like Jackson's `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` are bypassed when controllers use manual JSON parsing. This allowed unauthenticated or unauthorized users to escalate privileges by setting their own roles or manipulating entity IDs.
**Prevention:** Avoid manual JSON parsing for entity mapping where possible. If manual parsing is required, strictly whitelist allowed fields and never parse sensitive attributes like IDs or roles from user-provided JSON. Always assign security-critical attributes (like default roles) programmatically in the service or controller layer.
