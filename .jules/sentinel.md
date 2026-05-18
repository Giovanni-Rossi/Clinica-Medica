## 2026-05-18 - [Password Hashing and Information Leakage]
**Vulnerability:** Passwords were stored in plaintext, returned in JSON responses, and many sensitive API endpoints were public.
**Learning:** Initial application configurations often have overly permissive access and lack password security. Double-hashing on update can occur if not handled carefully in the controller layer.
**Prevention:** Always use BCrypt for passwords, use @JsonProperty(access = Access.WRITE_ONLY) on sensitive entity fields, and follow the principle of least privilege for API endpoints.
