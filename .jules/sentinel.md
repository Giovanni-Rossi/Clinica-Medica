## 2026-03-24 - Secure Password Management Implementation
**Vulnerability:** Plaintext password storage and exposure in API responses.
**Learning:** Legacy systems often perform manual JSON parsing (e.g., using `JSONObject` and `parse` methods) which can bypass standard framework protections like `@JsonProperty(access = Access.WRITE_ONLY)`. Furthermore, manual setters in these `parse` methods can inadvertently overwrite existing password hashes with `null` if the update request doesn't include the password field.
**Prevention:**
1. Use `@JsonProperty(access = Access.WRITE_ONLY)` to prevent field exposure in serialization.
2. Ensure manual JSON parsing logic checks for key presence (`json.get("senha") != null`) before calling setters to avoid accidental `null` overwrites.
3. Centralize hashing logic in the service layer's `salvar` method and always check for existing BCrypt prefixes to avoid double-hashing.
4. Replace internal stack traces (`e.printStackTrace()`) with generic error responses to prevent information leakage.
