## 2026-05-02 - [Secure Password Storage]
**Vulnerability:** Insecure Password Storage.
**Learning:** The application was storing user and doctor passwords in plaintext in the database. While a `BCryptPasswordEncoder` bean was configured, it was not being used in the service layer when saving entities.
**Prevention:** Always use a strong, salted hashing algorithm like BCrypt for password storage. Ensure that the hashing occurs in the service layer before the entity is persisted to the database.
