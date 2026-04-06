## 2026-04-06 - [Bypassing Jackson Protections with Manual Parsing]
**Vulnerability:** Jackson annotations like `@JsonProperty(access = Access.WRITE_ONLY)` were bypassed when controllers used manual `JSONObject` parsing to populate entities.
**Learning:** Manual mapping from JSON to Domain objects (e.g., `json.get("senha")`) ignores framework security metadata, leading to unintended field updates (like overwriting a password hash with null) or exposure if not handled with extreme care.
**Prevention:** Always check for key existence before calling setters in manual parsers, or prefer DTOs with automated mapping that respects security annotations.

## 2026-04-06 - [BCrypt Migration in Legacy Systems]
**Vulnerability:** Plaintext passwords were stored in the database.
**Learning:** Implementing hashing in a system with existing data requires a way to distinguish between plaintext and hashed passwords during the transition phase.
**Prevention:** Use a prefix check (e.g., `$2a$`, `$2b$`) in the service layer to identify already hashed passwords and only encode those that are in plaintext during save/update operations.
