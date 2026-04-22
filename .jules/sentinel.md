# Sentinel Journal

## 2026-04-22 - Secure Password Management
**Vulnerability:** Plaintext password storage and exposure in API responses.
**Learning:** Legacy systems often lack hashing and proper field visibility controls, leading to critical security risks if the database or API is compromised.
**Prevention:** Use BCrypt for hashing and `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` to protect sensitive fields from exposure.

## 2026-04-22 - Mass Assignment and Privilege Escalation
**Vulnerability:** Manual JSON parsing in controllers allowed users to specify their `id` and `papel` (role).
**Learning:** Trusting client-provided identifiers and roles in JSON bodies bypasses framework-level protections and logic.
**Prevention:** Assign roles programmatically and ignore sensitive fields like `id` and `papel` during manual JSON parsing.

## 2026-04-22 - Information Leakage
**Vulnerability:** Use of `e.printStackTrace()` in controllers.
**Learning:** Stack traces expose internal application structure, library versions, and potentially sensitive environment details.
**Prevention:** Remove `e.printStackTrace()` and use proper logging or generic error responses.
