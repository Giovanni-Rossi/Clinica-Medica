## 2026-04-11 - Secure Password Handling
**Vulnerability:** Passwords were being stored in plaintext in the database and leaked in API responses.
**Learning:** Manual JSON parsing using `JSONObject` bypassed Jackson's `@JsonProperty` protections, and saving entities without hashing led to plaintext exposure.
**Prevention:** Use `@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)` on sensitive fields, implement hashing in the service layer before saving, and ensure controllers handle optional fields to avoid overwriting with null.
