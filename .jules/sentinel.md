## 2026-06-27 - Password Security Hardening and Mass Assignment Mitigation
**Vulnerability:** Plaintext password storage and leakage in API responses, plus potential role escalation via mass assignment.
**Learning:** Entities were storing passwords in plaintext and exposing them in JSON responses. Also, controllers allowed arbitrary field binding, which could lead to role escalation.
**Prevention:** Implement BCrypt hashing in controllers, use @JsonProperty(access = Access.WRITE_ONLY) on password fields, and explicitly filter or hardcode roles during entity creation/update in controllers.
