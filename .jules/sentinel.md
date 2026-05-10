## 2026-05-10 - Secure Password Storage and Privilege Escalation Mitigation
**Vulnerability:** Passwords were stored in plaintext, and user roles could be modified or set via public API endpoints (JSON `papel` field).
**Learning:** Storing passwords in plaintext is a critical risk. Allowing clients to specify their own roles in API requests is a classic privilege escalation vulnerability. Default roles should be enforced server-side.
**Prevention:** Use `BCryptPasswordEncoder` for all password storage. Remove sensitive fields like `papel` from JSON parsing logic in controllers and set them explicitly in the service/controller layer.
