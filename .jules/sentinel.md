# Sentinel Security Journal

## 2026-05-12 - [Mass Assignment and Plaintext Passwords]
**Vulnerability:** User roles could be set via the API (Privilege Escalation) and passwords were stored in plaintext.
**Learning:** Controllers were using a generic `parse` method that blindly copied all fields from the JSON request to the entity, including sensitive ones like `papel` (role). Additionally, no password encoder was used before saving.
**Prevention:** Explicitly handle sensitive fields in controllers. Use a password encoder and assign default roles in the backend rather than trusting client input.
