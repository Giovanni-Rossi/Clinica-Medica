## 2026-04-26 - Enforcing account status in UserDetails

**Vulnerability:** Deactivated accounts (where `enabled` is false) could still authenticate because `isEnabled()` in `ClienteDetails` and `MedicoDetails` was hardcoded to return `true`.

**Learning:** When implementing `UserDetails` for Spring Security, it is crucial to delegate all status-related methods (like `isEnabled()`, `isAccountNonLocked()`, etc.) to the actual domain model instead of hardcoding them to `true`, unless specifically intended. Hardcoding these to `true` bypasses any account management logic implemented in the database.

**Prevention:** Always verify that `UserDetails` implementations reflect the actual state of the underlying user entity. Add unit tests that specifically check authentication behavior for disabled or locked accounts.
