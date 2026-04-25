## 2026-04-25 - [Secrets and Information Leakage]
**Vulnerability:** Hardcoded database password in `application.properties` and stack trace exposure via `e.printStackTrace()` in controllers.
**Learning:** Legacy configurations often contain hardcoded credentials that should be parameterized for environment-based overrides. Default exception handling often leaks internal details through stack traces.
**Prevention:** Use Spring property placeholders `${VARIABLE:default}` for secrets and implement proper logging or high-level error responses instead of printing stack traces to standard output.
