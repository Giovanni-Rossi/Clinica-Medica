## 2026-03-12 - Secure Password Storage and Exposure Prevention
**Vulnerability:** Plaintext password storage and leakage in API responses for `Cliente` and `Medico` entities.
**Learning:** Legacy systems often lack baseline security measures like password hashing. Using Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` is an effective way to prevent sensitive fields from being serialized in JSON responses while still allowing them to be deserialized from requests.
**Prevention:** Always use `BCryptPasswordEncoder` (or equivalent) for password storage and ensure sensitive fields are explicitly excluded from API responses through DTOs or Jackson annotations.
