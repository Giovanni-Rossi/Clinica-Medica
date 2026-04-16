## 2026-04-16 - Prevent leaking application internals in logs
**Vulnerability:** Use of `e.printStackTrace()` in catch blocks.
**Learning:** `printStackTrace()` sends the stack trace to standard error, which can be captured in logs and expose sensitive application internals (classes, line numbers, library versions) to attackers.
**Prevention:** Use a proper logging framework (like SLF4J/Logback) to log errors securely and manage log output levels and destinations.

## 2026-04-16 - Environment Hygiene and Git Cleanliness
**Vulnerability:** Committing build artifacts (`target/` directory) and environment-specific metadata.
**Learning:** Running build tools like Maven (`./mvnw compile`) generates local artifacts that are not part of the source code. If these are not excluded by `.gitignore`, they can be accidentally committed, bloating the repository and leaking environment details (e.g., absolute file paths in `inputFiles.lst`).
**Prevention:** Always run `./mvnw clean` before staging changes or manually ensure `target/` is not staged. Ensure `.gitignore` includes standard build artifact patterns.

## 2026-04-16 - Restrictive CORS Configuration
**Vulnerability:** Overly permissive CORS configuration using `@CrossOrigin(origins = "*")`.
**Learning:** Using a wildcard for CORS origins allows any website to make cross-origin requests to the API. This can be exploited in Cross-Site Request Forgery (CSRF) or data exfiltration attacks if the browser shares sensitive information (like cookies or session headers) with the target domain.
**Prevention:** Explicitly define the allowed origins (e.g., `http://localhost:3000`) to ensure only trusted frontend applications can interact with the backend API.
