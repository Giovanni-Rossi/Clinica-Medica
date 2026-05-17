## 2026-05-17 - Mass Assignment in Manual JSON Parsing
**Vulnerability:** Manual population of JPA entities from JSON objects in controllers included internal fields like `papel` (role), enabling privilege escalation.
**Learning:** Even when not using automated frameworks like Jackson for request-to-entity mapping, manual 'parse' methods can be just as vulnerable to mass assignment if they don't explicitly filter sensitive fields.
**Prevention:** Strictly define which fields are allowed to be updated from user input. Always assign sensitive defaults (like roles) programmatically in the service or controller layer, rather than accepting them from the client.

## 2026-05-17 - Sensitive Data Leakage in API Responses
**Vulnerability:** The password field in domain entities was serialized by default, exposing credentials (even if hashed) in all GET requests.
**Learning:** Jackson's default behavior is to include all fields. Without explicit exclusion or access control annotations, internal security-sensitive state is leaked to anyone with read access to the resource.
**Prevention:** Use `@JsonProperty(access = Access.WRITE_ONLY)` on sensitive fields like passwords to ensure they are accepted during input but never leaked during output.
