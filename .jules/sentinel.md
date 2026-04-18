## 2024-04-18 - Brittle double-hashing prevention
**Vulnerability:** Risk of re-hashing already hashed passwords during updates.
**Learning:** Checking for common BCrypt prefixes ($2a$, $2b$, $2y$) is a necessary but brittle way to distinguish plaintext from hashes in legacy systems without clear state markers.
**Prevention:** In the future, prefer a dedicated field or a migration flag to track hashing status, or use a hashing library's built-in `upgradeEncoding` checks if supported.

## 2024-04-18 - Framework Bypass with Manual Parsing
**Vulnerability:** Jackson annotations like `@JsonProperty(access = WRITE_ONLY)` can be bypassed if the controller uses manual JSON parsing (e.g., `JSONObject`).
**Learning:** Security annotations only work when the framework handles the serialization/deserialization. Manual parsing requires manual enforcement of the same security rules.
**Prevention:** Ensure all manual parsing logic explicitly checks and handles sensitive fields according to the same policies as the framework annotations.
