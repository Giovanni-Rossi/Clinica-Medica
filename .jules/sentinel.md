# Sentinel Journal - Critical Security Learnings

## 2026-04-23 - [Insecure Defaults and Manual Parsing Risks]
**Vulnerability:** Manual JSON parsing using `JSONObject` in controllers bypasses Spring's automatic validation and Jackson's `@JsonProperty` protections, leading to mass assignment risks (e.g., setting `id` or `papel` via API).
**Learning:** Framework-level security annotations are ineffective if the controller manually maps raw JSON keys to entity fields without explicit checks.
**Prevention:** Use standard Spring Data Binding with DTOs or carefully whitelist fields during manual parsing; prioritize framework-level protections.

## 2026-04-23 - [Information Leakage via Stack Traces]
**Vulnerability:** Use of `e.printStackTrace()` in catch blocks exposes internal application structure and dependency information to potential attackers.
**Learning:** Stack traces can reveal database schemas, library versions, and file paths.
**Prevention:** Replace `printStackTrace()` with secure logging or generic error responses.
