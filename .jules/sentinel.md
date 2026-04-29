## 2026-04-29 - Preventing Information Leakage via Stack Traces
**Vulnerability:** Application stack traces were being exposed to stdout/stderr using `e.printStackTrace()` in controllers.
**Learning:** `e.printStackTrace()` can leak sensitive information about the application's internal structure, library versions, and database schema, which can be used by attackers to craft more targeted exploits.
**Prevention:** Always use proper logging frameworks and ensure that error responses to the client are generic and do not contain internal details. Avoid `e.printStackTrace()` in production code.
