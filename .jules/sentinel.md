## 2026-06-10 - Password Security Hardening
**Vulnerability:** Plaintext password storage and sensitive information leakage in API responses.
**Learning:** Using BCryptPasswordEncoder and @JsonProperty(access = Access.WRITE_ONLY) provides defense-in-depth for user credentials.
**Prevention:** Always hash passwords before storage and use JSON annotations to control field exposure.
