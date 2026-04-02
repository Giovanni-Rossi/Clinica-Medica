## 2026-04-02 - Information Leakage & Data Protection
**Vulnerability:** Application internal details leaked via `printStackTrace()` and sensitive password data exposed in JSON responses.
**Learning:** Legacy entities often lack proper Jackson annotations (`@JsonProperty`) for sensitive fields, and manual exception handling can inadvertently expose internals if not properly managed by the framework or explicit logic.
**Prevention:** Always use `WRITE_ONLY` access for password fields in domain models and ensure centralized or safe exception handling that avoids stack trace exposure.
