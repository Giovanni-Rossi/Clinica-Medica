## 2026-05-25 - [Data Leakage and Weak Authentication]
**Vulnerability:** Passwords were stored in plaintext, returned in JSON API responses, and sensitive endpoints were unprotected (permitAll).
**Learning:** Default Spring Security configurations or lack thereof can lead to serious data exposure. Jackson's `@JsonProperty(access = Access.WRITE_ONLY)` is a critical tool for preventing sensitive field leakage.
**Prevention:** Always use `BCryptPasswordEncoder` for password storage. Annotate sensitive entity fields to prevent serialization. Harden `WebSecurityConfig` with `hasRole` instead of `permitAll` for administrative data.
