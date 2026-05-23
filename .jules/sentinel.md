## 2026-05-23 - Clean Build Artifacts
**Vulnerability:** Build artifacts (target/ directory, .class files) and hardcoded credentials found in the repository.
**Learning:** Build artifacts can leak sensitive environment details and absolute paths, bloating the repository and causing security concerns. Disabling CSRF without a clear justification is also a risk.
**Prevention:** Always run `./mvnw clean` before submitting and ensure `.gitignore` is properly configured to exclude build artifacts. Re-enable CSRF or provide a strong justification for disabling it.
