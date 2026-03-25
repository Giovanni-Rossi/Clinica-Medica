## 2026-03-25 - Secure Password Storage and Exposure Prevention
**Vulnerability:** Plaintext password storage and exposure in API responses.
**Learning:** Manual JSON parsing in controllers bypassed Jackson's `@JsonProperty(Access.WRITE_ONLY)` protection if not explicitly handled. Also, implementing BCrypt requires increasing database column lengths (e.g., to 60).
**Prevention:** Use `WRITE_ONLY` for sensitive fields and ensure service-layer hashing. Always check for field presence in manual parsers to avoid nullifying existing data.
