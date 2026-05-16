## 2026-05-16 - Plaintext Password Storage and Role Escalation
**Vulnerability:** Passwords were being stored in plaintext in the database, and the user's role could be manipulated through the API during creation or update.
**Learning:** Default configurations often prioritize functionality over security. Hardcoded admin credentials and lack of password hashing are common "bootstrap" shortcuts that must be secured before production.
**Prevention:** Always use a secure password encoder like BCrypt for any user entity. Ensure that roles and other sensitive metadata are not directly modifiable via user-controlled JSON payloads by separating the parsing logic from the entity state management.
