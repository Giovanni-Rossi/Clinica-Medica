## 2026-05-03 - Implementation of Password Hashing and Remediation of Information Leakage
**Vulnerability:** Passwords were being stored as plaintext in the database, and `e.printStackTrace()` was being used in controllers, which can leak sensitive system information in error responses.
**Learning:** The application was missing a layer of security in the service layer to ensure data is securely transformed before persistence. Also, default error handling was too verbose for a production-like environment.
**Prevention:** Always use `BCryptPasswordEncoder` (or similar secure hashing) in the service layer before saving user credentials. Replace direct stack trace printing with structured logging or generic error responses in REST controllers.
