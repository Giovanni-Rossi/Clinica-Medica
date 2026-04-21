## 2026-04-21 - [Fix Privilege Escalation and Information Leakage]
**Vulnerability:** Privilege Escalation via manual JSON parsing of user roles and Information Leakage via `e.printStackTrace()`.
**Learning:** Manual JSON parsing using `JSONObject` (json-simple) often bypasses framework-level security and validation, leading to mass assignment risks.
**Prevention:** Avoid manual parsing of sensitive fields like IDs and roles from request bodies; instead, set these programmatically or use strictly typed DTOs. Ensure `e.printStackTrace()` is replaced with proper logging or secure error handling to avoid exposing internals.
