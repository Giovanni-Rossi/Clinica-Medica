## 2026-05-30 - Password Security Hardening
**Vulnerability:** Passwords were stored in plaintext in the database and exposed in JSON API responses.
**Learning:** Default Spring Boot/Jackson serialization includes all fields, including sensitive ones like passwords. Also, the application was using `BCryptPasswordEncoder` in configuration but not actually using it to hash passwords before persistence.
**Prevention:** Use `@JsonProperty(access = Access.WRITE_ONLY)` on password fields to prevent exposure and ensure all passwords are hashed with a strong algorithm (e.g., BCrypt) before being saved to the database.

## 2026-05-30 - Repository Hygiene and Build Artifacts
**Vulnerability:** Not a direct security vulnerability, but the `clinica/target/` directory and compiled `.class` files were being tracked by Git, leading to massive and noisy PRs.
**Learning:** Build artifacts should always be excluded from version control via `.gitignore`. In this repo, they were accidentally staged/tracked, causing confusion during code reviews.
**Prevention:** Always run `./mvnw clean` before staging changes and ensure `target/` is correctly ignored. Use `git restore --staged` if artifacts are accidentally added.
