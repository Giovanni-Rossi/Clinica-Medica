## 2026-04-30 - [Information Leakage via Stack Traces]
**Vulnerability:** Use of `e.printStackTrace()` in REST controllers.
**Learning:** `e.printStackTrace()` prints the exception and its backtrace to the standard error stream, which in many production environments is captured in logs that might be accessible to unauthorized persons, or even worse, could be accidentally exposed in API responses if not handled correctly. It exposes internal class names, line numbers, and library versions.
**Prevention:** Use a proper logging framework (like SLF4J with Logback) and log only necessary information. Avoid exposing raw stack traces to the end user or in unencrypted logs.
