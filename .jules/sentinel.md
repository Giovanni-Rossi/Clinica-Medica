## 2026-03-07 - Secure Password Handling in Legacy Spring Boot App
**Vulnerability:** Plaintext passwords stored in database and exposed in API responses via JSON serialization.
**Learning:** Legacy apps using manual JSON parsing (like `json-simple`) in controllers require explicit checks (e.g., `json.get("senha") != null`) to avoid overwriting existing data with null during partial updates. Using Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` effectively prevents exposure but doesn't solve the manual parsing overwrite risk.
**Prevention:** Always combine secure serialization annotations with defensive update logic in controllers, and ensure the service layer handles idempotent hashing (checking if already hashed) to prevent double-hashing.
